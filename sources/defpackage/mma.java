package defpackage;

import java.util.ArrayList;
public final class mma implements Runnable {
    public final ij7 H;
    public final yx8 I;
    public final ArrayList J;
    public final ArrayList K;
    public final ArrayList a;
    public final ArrayList b;
    public final k5 c;
    public final ArrayList d;
    public final long e;
    public final ug7 f;
    public final ug7 h;
    public final ow1 n;
    public final boolean r;
    public final int s;
    public final yla w;
    public final long x;
    public final long y;

    public mma(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, ug7 ug7Var, ug7 ug7Var2, ow1 ow1Var, boolean z, int i, yla ylaVar, long j2, long j3, ij7 ij7Var, yx8 yx8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = ug7Var;
        this.h = ug7Var2;
        this.n = ow1Var;
        this.r = z;
        this.s = i;
        this.w = ylaVar;
        this.x = j2;
        this.y = j3;
        this.H = ij7Var;
        this.I = yx8Var;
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
        noa.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.H, this.I, this.w, null, null, arrayList, this.d, arrayList2, null, this.J, this.K, null, this.r, false);
    }
}
