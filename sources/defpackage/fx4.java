package defpackage;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
public final class fx4 implements Runnable {
    public static final ThreadLocal e = new ThreadLocal();
    public static final ey6 f = new ey6((byte) 7);
    public ArrayList a;
    public long b;
    public long c;
    public ArrayList d;

    public static rc9 c(RecyclerView recyclerView, int i, long j) {
        int N = recyclerView.e.N();
        for (int i2 = 0; i2 < N; i2++) {
            rc9 X = RecyclerView.X(recyclerView.e.M(i2));
            if (X.c == i && !X.h()) {
                return null;
            }
        }
        xh2 xh2Var = recyclerView.b;
        try {
            recyclerView.m0();
            rc9 k = xh2Var.k(i, j);
            if (k != null) {
                if (k.g() && !k.h()) {
                    xh2Var.h(k.a);
                } else {
                    xh2Var.a(k, false);
                }
            }
            return k;
        } catch (Exception e2) {
            qe4.g(e2, true);
            pm.h3(new lj4(recyclerView, (byte) 19));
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
        ep epVar = recyclerView.x0;
        epVar.c = i;
        epVar.d = i2;
    }

    public final void b(long j) {
        ex4 ex4Var;
        RecyclerView recyclerView;
        long j2;
        RecyclerView recyclerView2;
        ex4 ex4Var2;
        boolean z;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i2);
            int windowVisibility = recyclerView3.getWindowVisibility();
            ep epVar = recyclerView3.x0;
            if (windowVisibility == 0) {
                epVar.c(recyclerView3, false);
                i += epVar.e;
            }
        }
        arrayList.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                ep epVar2 = recyclerView4.x0;
                int abs = Math.abs(epVar2.d) + Math.abs(epVar2.c);
                for (int i5 = 0; i5 < (epVar2.e << 1); i5 += 2) {
                    if (i3 >= arrayList.size()) {
                        Object obj = new Object();
                        arrayList.add(obj);
                        ex4Var2 = obj;
                    } else {
                        ex4Var2 = (ex4) arrayList.get(i3);
                    }
                    int[] iArr = epVar2.b;
                    int i6 = iArr[i5 + 1];
                    if (i6 <= abs) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ex4Var2.a = z;
                    ex4Var2.b = abs;
                    ex4Var2.c = i6;
                    ex4Var2.d = recyclerView4;
                    ex4Var2.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList, f);
        for (int i7 = 0; i7 < arrayList.size() && (recyclerView = (ex4Var = (ex4) arrayList.get(i7)).d) != null; i7++) {
            if (ex4Var.a) {
                j2 = Long.MAX_VALUE;
            } else {
                j2 = j;
            }
            rc9 c = c(recyclerView, ex4Var.e, j2);
            if (c != null && c.b != null && c.g() && !c.h() && (recyclerView2 = (RecyclerView) c.b.get()) != null) {
                if (recyclerView2.U && recyclerView2.e.N() != 0) {
                    recyclerView2.u0();
                }
                ep epVar3 = recyclerView2.x0;
                epVar3.c(recyclerView2, true);
                if (epVar3.e != 0) {
                    try {
                        int i8 = b8f.a;
                        Trace.beginSection("RV Nested Prefetch");
                        oc9 oc9Var = recyclerView2.y0;
                        vb9 vb9Var = recyclerView2.x;
                        oc9Var.d = (byte) 1;
                        oc9Var.e = vb9Var.b();
                        oc9Var.g = false;
                        oc9Var.h = false;
                        oc9Var.i = false;
                        for (int i9 = 0; i9 < (epVar3.e << 1); i9 += 2) {
                            c(recyclerView2, epVar3.b[i9], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i10 = b8f.a;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    continue;
                }
            }
            ex4Var.a = false;
            ex4Var.b = 0;
            ex4Var.c = 0;
            ex4Var.d = null;
            ex4Var.e = 0;
        }
    }

    @Override
    public final void run() {
        ArrayList arrayList = this.a;
        try {
            int i = b8f.a;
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
            int i3 = b8f.a;
            Trace.endSection();
            throw th;
        }
    }
}
