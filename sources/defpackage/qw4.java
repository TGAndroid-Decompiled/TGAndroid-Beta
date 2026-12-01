package defpackage;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
public final class qw4 implements Runnable {
    public static final ThreadLocal e = new ThreadLocal();
    public static final rx6 f = new rx6((byte) 7);
    public ArrayList a;
    public long b;
    public long c;
    public ArrayList d;

    public static vc9 c(RecyclerView recyclerView, int i, long j) {
        int U = recyclerView.e.U();
        for (int i2 = 0; i2 < U; i2++) {
            vc9 V = RecyclerView.V(recyclerView.e.T(i2));
            if (V.c == i && !V.h()) {
                return null;
            }
        }
        qi2 qi2Var = recyclerView.b;
        try {
            recyclerView.k0();
            vc9 k = qi2Var.k(i, j);
            if (k != null) {
                if (k.g() && !k.h()) {
                    qi2Var.h(k.a);
                } else {
                    qi2Var.a(k, false);
                }
            }
            return k;
        } catch (Exception e2) {
            zd4.g(e2, true);
            gl.d3(new lj4(recyclerView, (byte) 15));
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
        on onVar = recyclerView.u0;
        onVar.c = i;
        onVar.d = i2;
    }

    public final void b(long j) {
        pw4 pw4Var;
        RecyclerView recyclerView;
        long j2;
        RecyclerView recyclerView2;
        pw4 pw4Var2;
        boolean z;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i2);
            int windowVisibility = recyclerView3.getWindowVisibility();
            on onVar = recyclerView3.u0;
            if (windowVisibility == 0) {
                onVar.c(recyclerView3, false);
                i += onVar.e;
            }
        }
        arrayList.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                on onVar2 = recyclerView4.u0;
                int abs = Math.abs(onVar2.d) + Math.abs(onVar2.c);
                for (int i5 = 0; i5 < (onVar2.e << 1); i5 += 2) {
                    if (i3 >= arrayList.size()) {
                        Object obj = new Object();
                        arrayList.add(obj);
                        pw4Var2 = obj;
                    } else {
                        pw4Var2 = (pw4) arrayList.get(i3);
                    }
                    int[] iArr = onVar2.b;
                    int i6 = iArr[i5 + 1];
                    if (i6 <= abs) {
                        z = true;
                    } else {
                        z = false;
                    }
                    pw4Var2.a = z;
                    pw4Var2.b = abs;
                    pw4Var2.c = i6;
                    pw4Var2.d = recyclerView4;
                    pw4Var2.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList, f);
        for (int i7 = 0; i7 < arrayList.size() && (recyclerView = (pw4Var = (pw4) arrayList.get(i7)).d) != null; i7++) {
            if (pw4Var.a) {
                j2 = Long.MAX_VALUE;
            } else {
                j2 = j;
            }
            vc9 c = c(recyclerView, pw4Var.e, j2);
            if (c != null && c.b != null && c.g() && !c.h() && (recyclerView2 = (RecyclerView) c.b.get()) != null) {
                if (recyclerView2.R && recyclerView2.e.U() != 0) {
                    recyclerView2.s0();
                }
                on onVar3 = recyclerView2.u0;
                onVar3.c(recyclerView2, true);
                if (onVar3.e != 0) {
                    try {
                        int i8 = n6c.a;
                        Trace.beginSection("RV Nested Prefetch");
                        sc9 sc9Var = recyclerView2.v0;
                        yb9 yb9Var = recyclerView2.x;
                        sc9Var.d = (byte) 1;
                        sc9Var.e = yb9Var.b();
                        sc9Var.g = false;
                        sc9Var.h = false;
                        sc9Var.i = false;
                        for (int i9 = 0; i9 < (onVar3.e << 1); i9 += 2) {
                            c(recyclerView2, onVar3.b[i9], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i10 = n6c.a;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    continue;
                }
            }
            pw4Var.a = false;
            pw4Var.b = 0;
            pw4Var.c = 0;
            pw4Var.d = null;
            pw4Var.e = 0;
        }
    }

    @Override
    public final void run() {
        ArrayList arrayList = this.a;
        try {
            int i = n6c.a;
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
            int i3 = n6c.a;
            Trace.endSection();
            throw th;
        }
    }
}
