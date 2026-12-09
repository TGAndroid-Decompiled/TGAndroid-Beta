package defpackage;

import java.util.ArrayList;
public final class oda implements Runnable {
    public final bd7 E;
    public final lq8 F;
    public final ArrayList G;
    public final ArrayList H;
    public final ArrayList a;
    public final ArrayList b;
    public final k5 c;
    public final ArrayList d;
    public final long e;
    public final pa7 f;
    public final pa7 h;
    public final zv1 n;
    public final boolean r;
    public final int s;
    public final ada w;
    public final long x;
    public final long y;

    public oda(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, pa7 pa7Var, pa7 pa7Var2, zv1 zv1Var, boolean z, int i, ada adaVar, long j2, long j3, bd7 bd7Var, lq8 lq8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = pa7Var;
        this.h = pa7Var2;
        this.n = zv1Var;
        this.r = z;
        this.s = i;
        this.w = adaVar;
        this.x = j2;
        this.y = j3;
        this.E = bd7Var;
        this.F = lq8Var;
        this.G = arrayList4;
        this.H = arrayList5;
    }

    @Override
    public final void run() {
        ArrayList arrayList = this.a;
        boolean isEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.b;
        if (isEmpty && arrayList2.isEmpty()) {
            return;
        }
        qfa.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.E, this.F, this.w, null, null, arrayList, this.d, arrayList2, null, this.G, this.H, null, this.r, false);
    }
}
