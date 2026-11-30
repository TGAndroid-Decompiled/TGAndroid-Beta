package defpackage;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
public final class uv4 implements Runnable {
    public static final ThreadLocal e = new ThreadLocal();
    public static final uw6 f = new uw6((byte) 7);
    public ArrayList a;
    public long b;
    public long c;
    public ArrayList d;

    public static ub9 c(RecyclerView recyclerView, int i, long j) {
        int S = recyclerView.e.S();
        for (int i2 = 0; i2 < S; i2++) {
            ub9 V = RecyclerView.V(recyclerView.e.R(i2));
            if (V.c == i && !V.h()) {
                return null;
            }
        }
        xh2 xh2Var = recyclerView.b;
        try {
            recyclerView.k0();
            ub9 k = xh2Var.k(i, j);
            if (k != null) {
                if (k.g() && !k.h()) {
                    xh2Var.h(k.a);
                } else {
                    xh2Var.a(k, false);
                }
            }
            return k;
        } catch (Exception e2) {
            ed4.g(e2, true);
            hl.d3(new qm4(recyclerView, (byte) 12));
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
        pn pnVar = recyclerView.u0;
        pnVar.c = i;
        pnVar.d = i2;
    }

    public final void b(long j) {
        tv4 tv4Var;
        RecyclerView recyclerView;
        long j2;
        RecyclerView recyclerView2;
        tv4 tv4Var2;
        boolean z;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i2);
            int windowVisibility = recyclerView3.getWindowVisibility();
            pn pnVar = recyclerView3.u0;
            if (windowVisibility == 0) {
                pnVar.c(recyclerView3, false);
                i += pnVar.e;
            }
        }
        arrayList.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                pn pnVar2 = recyclerView4.u0;
                int abs = Math.abs(pnVar2.d) + Math.abs(pnVar2.c);
                for (int i5 = 0; i5 < (pnVar2.e << 1); i5 += 2) {
                    if (i3 >= arrayList.size()) {
                        Object obj = new Object();
                        arrayList.add(obj);
                        tv4Var2 = obj;
                    } else {
                        tv4Var2 = (tv4) arrayList.get(i3);
                    }
                    int[] iArr = pnVar2.b;
                    int i6 = iArr[i5 + 1];
                    if (i6 <= abs) {
                        z = true;
                    } else {
                        z = false;
                    }
                    tv4Var2.a = z;
                    tv4Var2.b = abs;
                    tv4Var2.c = i6;
                    tv4Var2.d = recyclerView4;
                    tv4Var2.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList, f);
        for (int i7 = 0; i7 < arrayList.size() && (recyclerView = (tv4Var = (tv4) arrayList.get(i7)).d) != null; i7++) {
            if (tv4Var.a) {
                j2 = Long.MAX_VALUE;
            } else {
                j2 = j;
            }
            ub9 c = c(recyclerView, tv4Var.e, j2);
            if (c != null && c.b != null && c.g() && !c.h() && (recyclerView2 = (RecyclerView) c.b.get()) != null) {
                if (recyclerView2.R && recyclerView2.e.S() != 0) {
                    recyclerView2.s0();
                }
                pn pnVar3 = recyclerView2.u0;
                pnVar3.c(recyclerView2, true);
                if (pnVar3.e != 0) {
                    try {
                        int i8 = l5c.a;
                        Trace.beginSection("RV Nested Prefetch");
                        rb9 rb9Var = recyclerView2.v0;
                        xa9 xa9Var = recyclerView2.x;
                        rb9Var.d = (byte) 1;
                        rb9Var.e = xa9Var.b();
                        rb9Var.g = false;
                        rb9Var.h = false;
                        rb9Var.i = false;
                        for (int i9 = 0; i9 < (pnVar3.e << 1); i9 += 2) {
                            c(recyclerView2, pnVar3.b[i9], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i10 = l5c.a;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    continue;
                }
            }
            tv4Var.a = false;
            tv4Var.b = 0;
            tv4Var.c = 0;
            tv4Var.d = null;
            tv4Var.e = 0;
        }
    }

    @Override
    public final void run() {
        ArrayList arrayList = this.a;
        try {
            int i = l5c.a;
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
            int i3 = l5c.a;
            Trace.endSection();
            throw th;
        }
    }
}
