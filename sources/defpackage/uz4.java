package defpackage;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
public final class uz4 implements Runnable {
    public static final ThreadLocal e = new ThreadLocal();
    public static final u07 f = new u07((byte) 7);
    public ArrayList a;
    public long b;
    public long c;
    public ArrayList d;

    public static kg9 c(RecyclerView recyclerView, int i, long j) {
        int P = recyclerView.e.P();
        for (int i2 = 0; i2 < P; i2++) {
            kg9 X = RecyclerView.X(recyclerView.e.O(i2));
            if (X.c == i && !X.h()) {
                return null;
            }
        }
        ij2 ij2Var = recyclerView.b;
        try {
            recyclerView.m0();
            kg9 k = ij2Var.k(i, j);
            if (k != null) {
                if (k.g() && !k.h()) {
                    ij2Var.h(k.a);
                } else {
                    ij2Var.a(k, false);
                }
            }
            return k;
        } catch (Exception e2) {
            tg4.g(e2, true);
            nm.h3(new zk4(recyclerView, (byte) 22));
            return null;
        } finally {
            recyclerView.n0(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.K && this.b == 0) {
            this.b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        cp cpVar = recyclerView.x0;
        cpVar.c = i;
        cpVar.d = i2;
    }

    public final void b(long j) {
        tz4 tz4Var;
        RecyclerView recyclerView;
        long j2;
        RecyclerView recyclerView2;
        tz4 tz4Var2;
        boolean z;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i2);
            int windowVisibility = recyclerView3.getWindowVisibility();
            cp cpVar = recyclerView3.x0;
            if (windowVisibility == 0) {
                cpVar.c(recyclerView3, false);
                i += cpVar.e;
            }
        }
        arrayList.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                cp cpVar2 = recyclerView4.x0;
                int abs = Math.abs(cpVar2.d) + Math.abs(cpVar2.c);
                for (int i5 = 0; i5 < (cpVar2.e << 1); i5 += 2) {
                    if (i3 >= arrayList.size()) {
                        Object obj = new Object();
                        arrayList.add(obj);
                        tz4Var2 = obj;
                    } else {
                        tz4Var2 = (tz4) arrayList.get(i3);
                    }
                    int[] iArr = cpVar2.b;
                    int i6 = iArr[i5 + 1];
                    if (i6 <= abs) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tz4Var2.a = z;
                    tz4Var2.b = abs;
                    tz4Var2.c = i6;
                    tz4Var2.d = recyclerView4;
                    tz4Var2.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList, f);
        for (int i7 = 0; i7 < arrayList.size() && (recyclerView = (tz4Var = (tz4) arrayList.get(i7)).d) != null; i7++) {
            if (tz4Var.a) {
                j2 = Long.MAX_VALUE;
            } else {
                j2 = j;
            }
            kg9 c = c(recyclerView, tz4Var.e, j2);
            if (c != null && c.b != null && c.g() && !c.h() && (recyclerView2 = (RecyclerView) c.b.get()) != null) {
                if (recyclerView2.U && recyclerView2.e.P() != 0) {
                    recyclerView2.u0();
                }
                cp cpVar3 = recyclerView2.x0;
                cpVar3.c(recyclerView2, true);
                if (cpVar3.e != 0) {
                    try {
                        int i8 = pwe.a;
                        Trace.beginSection("RV Nested Prefetch");
                        hg9 hg9Var = recyclerView2.y0;
                        of9 of9Var = recyclerView2.x;
                        hg9Var.d = (byte) 1;
                        hg9Var.e = of9Var.b();
                        hg9Var.g = false;
                        hg9Var.h = false;
                        hg9Var.i = false;
                        for (int i9 = 0; i9 < (cpVar3.e << 1); i9 += 2) {
                            c(recyclerView2, cpVar3.b[i9], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i10 = pwe.a;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    continue;
                }
            }
            tz4Var.a = false;
            tz4Var.b = 0;
            tz4Var.c = 0;
            tz4Var.d = null;
            tz4Var.e = 0;
        }
    }

    @Override
    public final void run() {
        ArrayList arrayList = this.a;
        try {
            int i = pwe.a;
            Trace.beginSection("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long j = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i2);
                    if (recyclerView.getWindowVisibility() == 0) {
                        j = Math.max(recyclerView.getDrawingTime(), j);
                    }
                }
                if (j != 0) {
                    b(TimeUnit.MILLISECONDS.toNanos(j) + this.c);
                }
            }
            this.b = 0L;
            Trace.endSection();
        } catch (Throwable th) {
            this.b = 0L;
            int i3 = pwe.a;
            Trace.endSection();
            throw th;
        }
    }
}
