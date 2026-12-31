package defpackage;

import java.util.ArrayList;
public final class h9a implements Runnable {
    public final ha7 H;
    public final tn8 I;
    public final ArrayList J;
    public final ArrayList K;
    public final ArrayList a;
    public final ArrayList b;
    public final l5 c;
    public final ArrayList d;
    public final long e;
    public final z77 f;
    public final z77 h;
    public final nu1 n;
    public final boolean r;
    public final int s;
    public final v8a w;
    public final long x;
    public final long y;

    public h9a(ArrayList arrayList, ArrayList arrayList2, l5 l5Var, ArrayList arrayList3, long j, z77 z77Var, z77 z77Var2, nu1 nu1Var, boolean z, int i, v8a v8aVar, long j2, long j3, ha7 ha7Var, tn8 tn8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = l5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = z77Var;
        this.h = z77Var2;
        this.n = nu1Var;
        this.r = z;
        this.s = i;
        this.w = v8aVar;
        this.x = j2;
        this.y = j3;
        this.H = ha7Var;
        this.I = tn8Var;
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
        hba.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.H, this.I, this.w, null, null, null, arrayList, this.d, arrayList2, null, this.J, this.K, this.r, false);
    }
}
