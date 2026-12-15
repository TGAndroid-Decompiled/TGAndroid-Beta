package defpackage;

import java.util.ArrayList;
public final class pea implements Runnable {
    public final qd7 E;
    public final fr8 F;
    public final ArrayList G;
    public final ArrayList H;
    public final ArrayList a;
    public final ArrayList b;
    public final k5 c;
    public final ArrayList d;
    public final long e;
    public final bb7 f;
    public final bb7 h;
    public final vv1 n;
    public final boolean r;
    public final int s;
    public final bea w;
    public final long x;
    public final long y;

    public pea(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, bb7 bb7Var, bb7 bb7Var2, vv1 vv1Var, boolean z, int i, bea beaVar, long j2, long j3, qd7 qd7Var, fr8 fr8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = bb7Var;
        this.h = bb7Var2;
        this.n = vv1Var;
        this.r = z;
        this.s = i;
        this.w = beaVar;
        this.x = j2;
        this.y = j3;
        this.E = qd7Var;
        this.F = fr8Var;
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
        rga.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.E, this.F, this.w, null, null, arrayList, this.d, arrayList2, null, this.G, this.H, null, this.r, false);
    }
}
