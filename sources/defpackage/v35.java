package defpackage;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
public final class v35 implements Runnable {
    public static final ThreadLocal e = new ThreadLocal();
    public static final r77 f = new r77((byte) 7);
    public ArrayList a;
    public long b;
    public long c;
    public ArrayList d;

    public static pp9 c(RecyclerView recyclerView, int i, long j) {
        int W = recyclerView.e.W();
        for (int i2 = 0; i2 < W; i2++) {
            pp9 X = RecyclerView.X(recyclerView.e.V(i2));
            if (X.c == i && !X.h()) {
                return null;
            }
        }
        vl2 vl2Var = recyclerView.b;
        try {
            recyclerView.m0();
            pp9 k = vl2Var.k(i, j);
            if (k != null) {
                if (k.g() && !k.h()) {
                    vl2Var.h(k.a);
                } else {
                    vl2Var.a(k, false);
                }
            }
            return k;
        } catch (Exception e2) {
            mk4.g(e2, true);
            an.h3(new bp4(recyclerView, (byte) 20));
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
        pp ppVar = recyclerView.x0;
        ppVar.c = i;
        ppVar.d = i2;
    }

    public final void b(long j) {
        u35 u35Var;
        RecyclerView recyclerView;
        long j2;
        RecyclerView recyclerView2;
        u35 u35Var2;
        boolean z;
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = this.a;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i2);
            int windowVisibility = recyclerView3.getWindowVisibility();
            pp ppVar = recyclerView3.x0;
            if (windowVisibility == 0) {
                ppVar.c(recyclerView3, false);
                i += ppVar.e;
            }
        }
        arrayList.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                pp ppVar2 = recyclerView4.x0;
                int abs = Math.abs(ppVar2.d) + Math.abs(ppVar2.c);
                for (int i5 = 0; i5 < (ppVar2.e << 1); i5 += 2) {
                    if (i3 >= arrayList.size()) {
                        Object obj = new Object();
                        arrayList.add(obj);
                        u35Var2 = obj;
                    } else {
                        u35Var2 = (u35) arrayList.get(i3);
                    }
                    int[] iArr = ppVar2.b;
                    int i6 = iArr[i5 + 1];
                    if (i6 <= abs) {
                        z = true;
                    } else {
                        z = false;
                    }
                    u35Var2.a = z;
                    u35Var2.b = abs;
                    u35Var2.c = i6;
                    u35Var2.d = recyclerView4;
                    u35Var2.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList, f);
        for (int i7 = 0; i7 < arrayList.size() && (recyclerView = (u35Var = (u35) arrayList.get(i7)).d) != null; i7++) {
            if (u35Var.a) {
                j2 = Long.MAX_VALUE;
            } else {
                j2 = j;
            }
            pp9 c = c(recyclerView, u35Var.e, j2);
            if (c != null && c.b != null && c.g() && !c.h() && (recyclerView2 = (RecyclerView) c.b.get()) != null) {
                if (recyclerView2.U && recyclerView2.e.W() != 0) {
                    recyclerView2.u0();
                }
                pp ppVar3 = recyclerView2.x0;
                ppVar3.c(recyclerView2, true);
                if (ppVar3.e != 0) {
                    try {
                        int i8 = o5e.a;
                        Trace.beginSection("RV Nested Prefetch");
                        mp9 mp9Var = recyclerView2.y0;
                        to9 to9Var = recyclerView2.x;
                        mp9Var.d = (byte) 1;
                        mp9Var.e = to9Var.b();
                        mp9Var.g = false;
                        mp9Var.h = false;
                        mp9Var.i = false;
                        for (int i9 = 0; i9 < (ppVar3.e << 1); i9 += 2) {
                            c(recyclerView2, ppVar3.b[i9], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i10 = o5e.a;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    continue;
                }
            }
            u35Var.a = false;
            u35Var.b = 0;
            u35Var.c = 0;
            u35Var.d = null;
            u35Var.e = 0;
        }
    }

    @Override
    public final void run() {
        ArrayList arrayList = this.a;
        try {
            int i = o5e.a;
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
            int i3 = o5e.a;
            Trace.endSection();
            throw th;
        }
    }
}
