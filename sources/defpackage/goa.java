package defpackage;

import java.util.ArrayList;
public final class goa implements Runnable {
    public final uk7 H;
    public final lz8 I;
    public final ArrayList J;
    public final ArrayList K;
    public final ArrayList a;
    public final ArrayList b;
    public final k5 c;
    public final ArrayList d;
    public final long e;
    public final fi7 f;
    public final fi7 h;
    public final nx1 n;
    public final boolean r;
    public final int s;
    public final pna w;
    public final long x;
    public final long y;

    public goa(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, fi7 fi7Var, fi7 fi7Var2, nx1 nx1Var, boolean z, int i, pna pnaVar, long j2, long j3, uk7 uk7Var, lz8 lz8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = fi7Var;
        this.h = fi7Var2;
        this.n = nx1Var;
        this.r = z;
        this.s = i;
        this.w = pnaVar;
        this.x = j2;
        this.y = j3;
        this.H = uk7Var;
        this.I = lz8Var;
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
        eqa.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.H, this.I, this.w, null, null, arrayList, this.d, arrayList2, null, this.J, this.K, null, this.r, false);
    }
}
