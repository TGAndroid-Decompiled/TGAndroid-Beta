package defpackage;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
public final class ay4 implements Runnable {
    public static final ThreadLocal e = new ThreadLocal();
    public static final bz6 f = new bz6((byte) 7);
    public ArrayList a;
    public long b;
    public long c;
    public ArrayList d;

    public static ef9 c(RecyclerView recyclerView, int i, long j) {
        int U = recyclerView.e.U();
        for (int i2 = 0; i2 < U; i2++) {
            ef9 V = RecyclerView.V(recyclerView.e.T(i2));
            if (V.c == i && !V.h()) {
                return null;
            }
        }
        ij2 ij2Var = recyclerView.b;
        try {
            recyclerView.k0();
            ef9 k = ij2Var.k(i, j);
            if (k != null) {
                if (k.g() && !k.h()) {
                    ij2Var.h(k.a);
                } else {
                    ij2Var.a(k, false);
                }
            }
            return k;
        } catch (Exception e2) {
            if4.g(e2, true);
            ul.e3(new sk4(recyclerView, (byte) 15));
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
        io ioVar = recyclerView.u0;
        ioVar.c = i;
        ioVar.d = i2;
    }

    public final void b(long j) {
        zx4 zx4Var;
        RecyclerView recyclerView;
        long j2;
        RecyclerView recyclerView2;
        zx4 zx4Var2;
        boolean z;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i2);
            int windowVisibility = recyclerView3.getWindowVisibility();
            io ioVar = recyclerView3.u0;
            if (windowVisibility == 0) {
                ioVar.c(recyclerView3, false);
                i += ioVar.e;
            }
        }
        arrayList.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                io ioVar2 = recyclerView4.u0;
                int abs = Math.abs(ioVar2.d) + Math.abs(ioVar2.c);
                for (int i5 = 0; i5 < (ioVar2.e << 1); i5 += 2) {
                    if (i3 >= arrayList.size()) {
                        Object obj = new Object();
                        arrayList.add(obj);
                        zx4Var2 = obj;
                    } else {
                        zx4Var2 = (zx4) arrayList.get(i3);
                    }
                    int[] iArr = ioVar2.b;
                    int i6 = iArr[i5 + 1];
                    if (i6 <= abs) {
                        z = true;
                    } else {
                        z = false;
                    }
                    zx4Var2.a = z;
                    zx4Var2.b = abs;
                    zx4Var2.c = i6;
                    zx4Var2.d = recyclerView4;
                    zx4Var2.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList, f);
        for (int i7 = 0; i7 < arrayList.size() && (recyclerView = (zx4Var = (zx4) arrayList.get(i7)).d) != null; i7++) {
            if (zx4Var.a) {
                j2 = Long.MAX_VALUE;
            } else {
                j2 = j;
            }
            ef9 c = c(recyclerView, zx4Var.e, j2);
            if (c != null && c.b != null && c.g() && !c.h() && (recyclerView2 = (RecyclerView) c.b.get()) != null) {
                if (recyclerView2.R && recyclerView2.e.U() != 0) {
                    recyclerView2.s0();
                }
                io ioVar3 = recyclerView2.u0;
                ioVar3.c(recyclerView2, true);
                if (ioVar3.e != 0) {
                    try {
                        int i8 = f9c.a;
                        Trace.beginSection("RV Nested Prefetch");
                        bf9 bf9Var = recyclerView2.v0;
                        ie9 ie9Var = recyclerView2.x;
                        bf9Var.d = (byte) 1;
                        bf9Var.e = ie9Var.b();
                        bf9Var.g = false;
                        bf9Var.h = false;
                        bf9Var.i = false;
                        for (int i9 = 0; i9 < (ioVar3.e << 1); i9 += 2) {
                            c(recyclerView2, ioVar3.b[i9], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i10 = f9c.a;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    continue;
                }
            }
            zx4Var.a = false;
            zx4Var.b = 0;
            zx4Var.c = 0;
            zx4Var.d = null;
            zx4Var.e = 0;
        }
    }

    @Override
    public final void run() {
        ArrayList arrayList = this.a;
        try {
            int i = f9c.a;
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
            int i3 = f9c.a;
            Trace.endSection();
            throw th;
        }
    }
}
