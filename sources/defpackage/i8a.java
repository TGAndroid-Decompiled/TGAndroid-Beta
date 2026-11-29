package defpackage;

import java.util.ArrayList;
public final class i8a implements Runnable {
    public final e97 E;
    public final wk8 F;
    public final ArrayList G;
    public final ArrayList H;
    public final ArrayList a;
    public final ArrayList b;
    public final k5 c;
    public final ArrayList d;
    public final long e;
    public final s67 f;
    public final s67 h;
    public final ov1 n;
    public final boolean r;
    public final int s;
    public final u7a w;
    public final long x;
    public final long y;

    public i8a(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, s67 s67Var, s67 s67Var2, ov1 ov1Var, boolean z, int i, u7a u7aVar, long j2, long j3, e97 e97Var, wk8 wk8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = s67Var;
        this.h = s67Var2;
        this.n = ov1Var;
        this.r = z;
        this.s = i;
        this.w = u7aVar;
        this.x = j2;
        this.y = j3;
        this.E = e97Var;
        this.F = wk8Var;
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
        jaa.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.E, this.F, this.w, null, null, arrayList, this.d, arrayList2, null, this.G, this.H, null, this.r, false);
    }
}
