package defpackage;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
public final class kx4 implements Runnable {
    public static final ThreadLocal e = new ThreadLocal();
    public static final jy6 f = new jy6((byte) 7);
    public ArrayList a;
    public long b;
    public long c;
    public ArrayList d;

    public static od9 c(RecyclerView recyclerView, int i, long j) {
        int U = recyclerView.e.U();
        for (int i2 = 0; i2 < U; i2++) {
            od9 V = RecyclerView.V(recyclerView.e.T(i2));
            if (V.c == i && !V.h()) {
                return null;
            }
        }
        dj2 dj2Var = recyclerView.b;
        try {
            recyclerView.k0();
            od9 k = dj2Var.k(i, j);
            if (k != null) {
                if (k.g() && !k.h()) {
                    dj2Var.h(k.a);
                } else {
                    dj2Var.a(k, false);
                }
            }
            return k;
        } catch (Exception e2) {
            ue4.g(e2, true);
            ol.d3(new ul4(recyclerView, (byte) 14));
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
        bo boVar = recyclerView.u0;
        boVar.c = i;
        boVar.d = i2;
    }

    public final void b(long j) {
        jx4 jx4Var;
        RecyclerView recyclerView;
        long j2;
        RecyclerView recyclerView2;
        jx4 jx4Var2;
        boolean z;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i2);
            int windowVisibility = recyclerView3.getWindowVisibility();
            bo boVar = recyclerView3.u0;
            if (windowVisibility == 0) {
                boVar.c(recyclerView3, false);
                i += boVar.e;
            }
        }
        arrayList.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                bo boVar2 = recyclerView4.u0;
                int abs = Math.abs(boVar2.d) + Math.abs(boVar2.c);
                for (int i5 = 0; i5 < (boVar2.e << 1); i5 += 2) {
                    if (i3 >= arrayList.size()) {
                        Object obj = new Object();
                        arrayList.add(obj);
                        jx4Var2 = obj;
                    } else {
                        jx4Var2 = (jx4) arrayList.get(i3);
                    }
                    int[] iArr = boVar2.b;
                    int i6 = iArr[i5 + 1];
                    if (i6 <= abs) {
                        z = true;
                    } else {
                        z = false;
                    }
                    jx4Var2.a = z;
                    jx4Var2.b = abs;
                    jx4Var2.c = i6;
                    jx4Var2.d = recyclerView4;
                    jx4Var2.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList, f);
        for (int i7 = 0; i7 < arrayList.size() && (recyclerView = (jx4Var = (jx4) arrayList.get(i7)).d) != null; i7++) {
            if (jx4Var.a) {
                j2 = Long.MAX_VALUE;
            } else {
                j2 = j;
            }
            od9 c = c(recyclerView, jx4Var.e, j2);
            if (c != null && c.b != null && c.g() && !c.h() && (recyclerView2 = (RecyclerView) c.b.get()) != null) {
                if (recyclerView2.R && recyclerView2.e.U() != 0) {
                    recyclerView2.s0();
                }
                bo boVar3 = recyclerView2.u0;
                boVar3.c(recyclerView2, true);
                if (boVar3.e != 0) {
                    try {
                        int i8 = k7c.a;
                        Trace.beginSection("RV Nested Prefetch");
                        ld9 ld9Var = recyclerView2.v0;
                        rc9 rc9Var = recyclerView2.x;
                        ld9Var.d = (byte) 1;
                        ld9Var.e = rc9Var.b();
                        ld9Var.g = false;
                        ld9Var.h = false;
                        ld9Var.i = false;
                        for (int i9 = 0; i9 < (boVar3.e << 1); i9 += 2) {
                            c(recyclerView2, boVar3.b[i9], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i10 = k7c.a;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    continue;
                }
            }
            jx4Var.a = false;
            jx4Var.b = 0;
            jx4Var.c = 0;
            jx4Var.d = null;
            jx4Var.e = 0;
        }
    }

    @Override
    public final void run() {
        ArrayList arrayList = this.a;
        try {
            int i = k7c.a;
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
            int i3 = k7c.a;
            Trace.endSection();
            throw th;
        }
    }
}
