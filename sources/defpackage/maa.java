package defpackage;

import java.util.ArrayList;
public final class maa implements Runnable {
    public final la7 E;
    public final bn8 F;
    public final ArrayList G;
    public final ArrayList H;
    public final ArrayList a;
    public final ArrayList b;
    public final k5 c;
    public final ArrayList d;
    public final long e;
    public final z77 f;
    public final z77 h;
    public final dv1 n;
    public final boolean r;
    public final int s;
    public final y9a w;
    public final long x;
    public final long y;

    public maa(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, z77 z77Var, z77 z77Var2, dv1 dv1Var, boolean z, int i, y9a y9aVar, long j2, long j3, la7 la7Var, bn8 bn8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = z77Var;
        this.h = z77Var2;
        this.n = dv1Var;
        this.r = z;
        this.s = i;
        this.w = y9aVar;
        this.x = j2;
        this.y = j3;
        this.E = la7Var;
        this.F = bn8Var;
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
        oca.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.E, this.F, this.w, null, null, arrayList, this.d, arrayList2, null, this.G, this.H, null, this.r, false);
    }
}
