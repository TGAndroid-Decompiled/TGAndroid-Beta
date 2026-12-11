package defpackage;

import java.util.ArrayList;
public final class hda implements Runnable {
    public final pc7 E;
    public final bq8 F;
    public final ArrayList G;
    public final ArrayList H;
    public final ArrayList a;
    public final ArrayList b;
    public final k5 c;
    public final ArrayList d;
    public final long e;
    public final ca7 f;
    public final ca7 h;
    public final wv1 n;
    public final boolean r;
    public final int s;
    public final tca w;
    public final long x;
    public final long y;

    public hda(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, ca7 ca7Var, ca7 ca7Var2, wv1 wv1Var, boolean z, int i, tca tcaVar, long j2, long j3, pc7 pc7Var, bq8 bq8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = ca7Var;
        this.h = ca7Var2;
        this.n = wv1Var;
        this.r = z;
        this.s = i;
        this.w = tcaVar;
        this.x = j2;
        this.y = j3;
        this.E = pc7Var;
        this.F = bq8Var;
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
        ifa.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.E, this.F, this.w, null, null, arrayList, this.d, arrayList2, null, this.G, this.H, null, this.r, false);
    }
}
