package defpackage;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
public final class mx4 implements Runnable {
    public static final ThreadLocal e = new ThreadLocal();
    public static final ly6 f = new ly6((byte) 7);
    public ArrayList a;
    public long b;
    public long c;
    public ArrayList d;

    public static pd9 c(RecyclerView recyclerView, int i, long j) {
        int U = recyclerView.e.U();
        for (int i2 = 0; i2 < U; i2++) {
            pd9 V = RecyclerView.V(recyclerView.e.T(i2));
            if (V.c == i && !V.h()) {
                return null;
            }
        }
        ej2 ej2Var = recyclerView.b;
        try {
            recyclerView.k0();
            pd9 k = ej2Var.k(i, j);
            if (k != null) {
                if (k.g() && !k.h()) {
                    ej2Var.h(k.a);
                } else {
                    ej2Var.a(k, false);
                }
            }
            return k;
        } catch (Exception e2) {
            ve4.g(e2, true);
            pl.e3(new vl4(recyclerView, (byte) 14));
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
        co coVar = recyclerView.u0;
        coVar.c = i;
        coVar.d = i2;
    }

    public final void b(long j) {
        lx4 lx4Var;
        RecyclerView recyclerView;
        long j2;
        RecyclerView recyclerView2;
        lx4 lx4Var2;
        boolean z;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i2);
            int windowVisibility = recyclerView3.getWindowVisibility();
            co coVar = recyclerView3.u0;
            if (windowVisibility == 0) {
                coVar.c(recyclerView3, false);
                i += coVar.e;
            }
        }
        arrayList.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                co coVar2 = recyclerView4.u0;
                int abs = Math.abs(coVar2.d) + Math.abs(coVar2.c);
                for (int i5 = 0; i5 < (coVar2.e << 1); i5 += 2) {
                    if (i3 >= arrayList.size()) {
                        Object obj = new Object();
                        arrayList.add(obj);
                        lx4Var2 = obj;
                    } else {
                        lx4Var2 = (lx4) arrayList.get(i3);
                    }
                    int[] iArr = coVar2.b;
                    int i6 = iArr[i5 + 1];
                    if (i6 <= abs) {
                        z = true;
                    } else {
                        z = false;
                    }
                    lx4Var2.a = z;
                    lx4Var2.b = abs;
                    lx4Var2.c = i6;
                    lx4Var2.d = recyclerView4;
                    lx4Var2.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList, f);
        for (int i7 = 0; i7 < arrayList.size() && (recyclerView = (lx4Var = (lx4) arrayList.get(i7)).d) != null; i7++) {
            if (lx4Var.a) {
                j2 = Long.MAX_VALUE;
            } else {
                j2 = j;
            }
            pd9 c = c(recyclerView, lx4Var.e, j2);
            if (c != null && c.b != null && c.g() && !c.h() && (recyclerView2 = (RecyclerView) c.b.get()) != null) {
                if (recyclerView2.R && recyclerView2.e.U() != 0) {
                    recyclerView2.s0();
                }
                co coVar3 = recyclerView2.u0;
                coVar3.c(recyclerView2, true);
                if (coVar3.e != 0) {
                    try {
                        int i8 = l7c.a;
                        Trace.beginSection("RV Nested Prefetch");
                        md9 md9Var = recyclerView2.v0;
                        sc9 sc9Var = recyclerView2.x;
                        md9Var.d = (byte) 1;
                        md9Var.e = sc9Var.b();
                        md9Var.g = false;
                        md9Var.h = false;
                        md9Var.i = false;
                        for (int i9 = 0; i9 < (coVar3.e << 1); i9 += 2) {
                            c(recyclerView2, coVar3.b[i9], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i10 = l7c.a;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    continue;
                }
            }
            lx4Var.a = false;
            lx4Var.b = 0;
            lx4Var.c = 0;
            lx4Var.d = null;
            lx4Var.e = 0;
        }
    }

    @Override
    public final void run() {
        ArrayList arrayList = this.a;
        try {
            int i = l7c.a;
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
            int i3 = l7c.a;
            Trace.endSection();
            throw th;
        }
    }
}
