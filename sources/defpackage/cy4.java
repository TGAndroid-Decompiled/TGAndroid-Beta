package defpackage;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
public final class cy4 implements Runnable {
    public static final ThreadLocal e = new ThreadLocal();
    public static final uz6 f = new uz6((byte) 7);
    public ArrayList a;
    public long b;
    public long c;
    public ArrayList d;

    public static zf9 c(RecyclerView recyclerView, int i, long j) {
        int T = recyclerView.e.T();
        for (int i2 = 0; i2 < T; i2++) {
            zf9 V = RecyclerView.V(recyclerView.e.S(i2));
            if (V.c == i && !V.h()) {
                return null;
            }
        }
        mj2 mj2Var = recyclerView.b;
        try {
            recyclerView.k0();
            zf9 k = mj2Var.k(i, j);
            if (k != null) {
                if (k.g() && !k.h()) {
                    mj2Var.h(k.a);
                } else {
                    mj2Var.a(k, false);
                }
            }
            return k;
        } catch (Exception e2) {
            lf4.g(e2, true);
            am.f3(new wk4(recyclerView, (byte) 15));
            return null;
        } finally {
            recyclerView.l0(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.H && this.b == 0) {
            this.b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        po poVar = recyclerView.u0;
        poVar.c = i;
        poVar.d = i2;
    }

    public final void b(long j) {
        by4 by4Var;
        RecyclerView recyclerView;
        long j2;
        RecyclerView recyclerView2;
        by4 by4Var2;
        boolean z;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i2);
            int windowVisibility = recyclerView3.getWindowVisibility();
            po poVar = recyclerView3.u0;
            if (windowVisibility == 0) {
                poVar.c(recyclerView3, false);
                i += poVar.e;
            }
        }
        arrayList.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                po poVar2 = recyclerView4.u0;
                int abs = Math.abs(poVar2.d) + Math.abs(poVar2.c);
                for (int i5 = 0; i5 < (poVar2.e << 1); i5 += 2) {
                    if (i3 >= arrayList.size()) {
                        Object obj = new Object();
                        arrayList.add(obj);
                        by4Var2 = obj;
                    } else {
                        by4Var2 = (by4) arrayList.get(i3);
                    }
                    int[] iArr = poVar2.b;
                    int i6 = iArr[i5 + 1];
                    if (i6 <= abs) {
                        z = true;
                    } else {
                        z = false;
                    }
                    by4Var2.a = z;
                    by4Var2.b = abs;
                    by4Var2.c = i6;
                    by4Var2.d = recyclerView4;
                    by4Var2.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList, f);
        for (int i7 = 0; i7 < arrayList.size() && (recyclerView = (by4Var = (by4) arrayList.get(i7)).d) != null; i7++) {
            if (by4Var.a) {
                j2 = Long.MAX_VALUE;
            } else {
                j2 = j;
            }
            zf9 c = c(recyclerView, by4Var.e, j2);
            if (c != null && c.b != null && c.g() && !c.h() && (recyclerView2 = (RecyclerView) c.b.get()) != null) {
                if (recyclerView2.R && recyclerView2.e.T() != 0) {
                    recyclerView2.s0();
                }
                po poVar3 = recyclerView2.u0;
                poVar3.c(recyclerView2, true);
                if (poVar3.e != 0) {
                    try {
                        int i8 = t9c.a;
                        Trace.beginSection("RV Nested Prefetch");
                        wf9 wf9Var = recyclerView2.v0;
                        df9 df9Var = recyclerView2.x;
                        wf9Var.d = (byte) 1;
                        wf9Var.e = df9Var.b();
                        wf9Var.g = false;
                        wf9Var.h = false;
                        wf9Var.i = false;
                        for (int i9 = 0; i9 < (poVar3.e << 1); i9 += 2) {
                            c(recyclerView2, poVar3.b[i9], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i10 = t9c.a;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    continue;
                }
            }
            by4Var.a = false;
            by4Var.b = 0;
            by4Var.c = 0;
            by4Var.d = null;
            by4Var.e = 0;
        }
    }

    @Override
    public final void run() {
        ArrayList arrayList = this.a;
        try {
            int i = t9c.a;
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
            int i3 = t9c.a;
            Trace.endSection();
            throw th;
        }
    }
}
