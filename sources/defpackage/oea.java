package defpackage;

import java.util.ArrayList;
public final class oea implements Runnable {
    public final pd7 E;
    public final er8 F;
    public final ArrayList G;
    public final ArrayList H;
    public final ArrayList a;
    public final ArrayList b;
    public final k5 c;
    public final ArrayList d;
    public final long e;
    public final ab7 f;
    public final ab7 h;
    public final vv1 n;
    public final boolean r;
    public final int s;
    public final aea w;
    public final long x;
    public final long y;

    public oea(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, ab7 ab7Var, ab7 ab7Var2, vv1 vv1Var, boolean z, int i, aea aeaVar, long j2, long j3, pd7 pd7Var, er8 er8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = ab7Var;
        this.h = ab7Var2;
        this.n = vv1Var;
        this.r = z;
        this.s = i;
        this.w = aeaVar;
        this.x = j2;
        this.y = j3;
        this.E = pd7Var;
        this.F = er8Var;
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
        qga.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.E, this.F, this.w, null, null, arrayList, this.d, arrayList2, null, this.G, this.H, null, this.r, false);
    }
}
