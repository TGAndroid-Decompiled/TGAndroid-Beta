package defpackage;

import java.util.ArrayList;
public final class jca implements Runnable {
    public final qb7 E;
    public final yo8 F;
    public final ArrayList G;
    public final ArrayList H;
    public final ArrayList a;
    public final ArrayList b;
    public final k5 c;
    public final ArrayList d;
    public final long e;
    public final e97 f;
    public final e97 h;
    public final qv1 n;
    public final boolean r;
    public final int s;
    public final vba w;
    public final long x;
    public final long y;

    public jca(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, e97 e97Var, e97 e97Var2, qv1 qv1Var, boolean z, int i, vba vbaVar, long j2, long j3, qb7 qb7Var, yo8 yo8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = e97Var;
        this.h = e97Var2;
        this.n = qv1Var;
        this.r = z;
        this.s = i;
        this.w = vbaVar;
        this.x = j2;
        this.y = j3;
        this.E = qb7Var;
        this.F = yo8Var;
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
        kea.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.E, this.F, this.w, null, null, arrayList, this.d, arrayList2, null, this.G, this.H, null, this.r, false);
    }
}
