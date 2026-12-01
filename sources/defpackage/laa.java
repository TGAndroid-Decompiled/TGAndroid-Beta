package defpackage;

import java.util.ArrayList;
public final class laa implements Runnable {
    public final la7 E;
    public final an8 F;
    public final ArrayList G;
    public final ArrayList H;
    public final ArrayList a;
    public final ArrayList b;
    public final k5 c;
    public final ArrayList d;
    public final long e;
    public final a87 f;
    public final a87 h;
    public final dv1 n;
    public final boolean r;
    public final int s;
    public final x9a w;
    public final long x;
    public final long y;

    public laa(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, a87 a87Var, a87 a87Var2, dv1 dv1Var, boolean z, int i, x9a x9aVar, long j2, long j3, la7 la7Var, an8 an8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = a87Var;
        this.h = a87Var2;
        this.n = dv1Var;
        this.r = z;
        this.s = i;
        this.w = x9aVar;
        this.x = j2;
        this.y = j3;
        this.E = la7Var;
        this.F = an8Var;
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
        nca.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.E, this.F, this.w, null, null, arrayList, this.d, arrayList2, null, this.G, this.H, null, this.r, false);
    }
}
