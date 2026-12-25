package defpackage;

import java.util.ArrayList;
public final class gna implements Runnable {
    public final fk7 H;
    public final ly8 I;
    public final ArrayList J;
    public final ArrayList K;
    public final ArrayList a;
    public final ArrayList b;
    public final k5 c;
    public final ArrayList d;
    public final long e;
    public final qh7 f;
    public final qh7 h;
    public final lx1 n;
    public final boolean r;
    public final int s;
    public final pma w;
    public final long x;
    public final long y;

    public gna(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, qh7 qh7Var, qh7 qh7Var2, lx1 lx1Var, boolean z, int i, pma pmaVar, long j2, long j3, fk7 fk7Var, ly8 ly8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = qh7Var;
        this.h = qh7Var2;
        this.n = lx1Var;
        this.r = z;
        this.s = i;
        this.w = pmaVar;
        this.x = j2;
        this.y = j3;
        this.H = fk7Var;
        this.I = ly8Var;
        this.J = arrayList4;
        this.K = arrayList5;
    }

    @Override
    public final void run() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.b;
        if (isEmpty && arrayList2.isEmpty()) {
            return;
        }
        epa.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.H, this.I, this.w, null, null, arrayList, this.d, arrayList2, null, this.J, this.K, null, this.r, false);
    }
}
