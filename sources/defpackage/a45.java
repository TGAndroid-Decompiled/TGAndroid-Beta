package defpackage;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
public final class a45 implements Runnable {
    public static final ThreadLocal e = new ThreadLocal();
    public static final y77 f = new y77((byte) 7);
    public ArrayList a;
    public long b;
    public long c;
    public ArrayList d;

    public static vp9 c(RecyclerView recyclerView, int i, long j) {
        int X = recyclerView.e.X();
        for (int i2 = 0; i2 < X; i2++) {
            vp9 X2 = RecyclerView.X(recyclerView.e.W(i2));
            if (X2.c == i && !X2.h()) {
                return null;
            }
        }
        em2 em2Var = recyclerView.b;
        try {
            recyclerView.m0();
            vp9 k = em2Var.k(i, j);
            if (k != null) {
                if (k.g() && !k.h()) {
                    em2Var.h(k.a);
                } else {
                    em2Var.a(k, false);
                }
            }
            return k;
        } catch (Exception e2) {
            tk4.g(e2, true);
            cn.g3(new dp4(recyclerView, (byte) 21));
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
        rp rpVar = recyclerView.x0;
        rpVar.c = i;
        rpVar.d = i2;
    }

    public final void b(long j) {
        z35 z35Var;
        RecyclerView recyclerView;
        long j2;
        RecyclerView recyclerView2;
        z35 z35Var2;
        boolean z;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i2);
            int windowVisibility = recyclerView3.getWindowVisibility();
            rp rpVar = recyclerView3.x0;
            if (windowVisibility == 0) {
                rpVar.c(recyclerView3, false);
                i += rpVar.e;
            }
        }
        arrayList.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                rp rpVar2 = recyclerView4.x0;
                int abs = Math.abs(rpVar2.d) + Math.abs(rpVar2.c);
                for (int i5 = 0; i5 < (rpVar2.e << 1); i5 += 2) {
                    if (i3 >= arrayList.size()) {
                        Object obj = new Object();
                        arrayList.add(obj);
                        z35Var2 = obj;
                    } else {
                        z35Var2 = (z35) arrayList.get(i3);
                    }
                    int[] iArr = rpVar2.b;
                    int i6 = iArr[i5 + 1];
                    if (i6 <= abs) {
                        z = true;
                    } else {
                        z = false;
                    }
                    z35Var2.a = z;
                    z35Var2.b = abs;
                    z35Var2.c = i6;
                    z35Var2.d = recyclerView4;
                    z35Var2.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList, f);
        for (int i7 = 0; i7 < arrayList.size() && (recyclerView = (z35Var = (z35) arrayList.get(i7)).d) != null; i7++) {
            if (z35Var.a) {
                j2 = Long.MAX_VALUE;
            } else {
                j2 = j;
            }
            vp9 c = c(recyclerView, z35Var.e, j2);
            if (c != null && c.b != null && c.g() && !c.h() && (recyclerView2 = (RecyclerView) c.b.get()) != null) {
                if (recyclerView2.U && recyclerView2.e.X() != 0) {
                    recyclerView2.u0();
                }
                rp rpVar3 = recyclerView2.x0;
                rpVar3.c(recyclerView2, true);
                if (rpVar3.e != 0) {
                    try {
                        int i8 = kmc.a;
                        Trace.beginSection("RV Nested Prefetch");
                        sp9 sp9Var = recyclerView2.y0;
                        zo9 zo9Var = recyclerView2.x;
                        sp9Var.d = (byte) 1;
                        sp9Var.e = zo9Var.b();
                        sp9Var.g = false;
                        sp9Var.h = false;
                        sp9Var.i = false;
                        for (int i9 = 0; i9 < (rpVar3.e << 1); i9 += 2) {
                            c(recyclerView2, rpVar3.b[i9], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i10 = kmc.a;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    continue;
                }
            }
            z35Var.a = false;
            z35Var.b = 0;
            z35Var.c = 0;
            z35Var.d = null;
            z35Var.e = 0;
        }
    }

    @Override
    public final void run() {
        ArrayList arrayList = this.a;
        try {
            int i = kmc.a;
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
            int i3 = kmc.a;
            Trace.endSection();
            throw th;
        }
    }
}
