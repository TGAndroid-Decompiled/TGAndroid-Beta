package defpackage;

import java.util.ArrayList;
public final class qga implements Runnable {
    public final te7 E;
    public final xs8 F;
    public final ArrayList G;
    public final ArrayList H;
    public final ArrayList a;
    public final ArrayList b;
    public final k5 c;
    public final ArrayList d;
    public final long e;
    public final fc7 f;
    public final fc7 h;
    public final ov1 n;
    public final boolean r;
    public final int s;
    public final zfa w;
    public final long x;
    public final long y;

    public qga(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, fc7 fc7Var, fc7 fc7Var2, ov1 ov1Var, boolean z, int i, zfa zfaVar, long j2, long j3, te7 te7Var, xs8 xs8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = fc7Var;
        this.h = fc7Var2;
        this.n = ov1Var;
        this.r = z;
        this.s = i;
        this.w = zfaVar;
        this.x = j2;
        this.y = j3;
        this.E = te7Var;
        this.F = xs8Var;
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
        pia.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.E, this.F, this.w, null, null, arrayList, this.d, arrayList2, null, this.G, this.H, null, this.r, false);
    }
}
