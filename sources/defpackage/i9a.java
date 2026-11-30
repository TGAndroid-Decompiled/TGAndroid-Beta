package defpackage;

import java.util.ArrayList;
public final class i9a implements Runnable {
    public final k97 E;
    public final vl8 F;
    public final ArrayList G;
    public final ArrayList H;
    public final ArrayList a;
    public final ArrayList b;
    public final k5 c;
    public final ArrayList d;
    public final long e;
    public final a77 f;
    public final a77 h;
    public final ru1 n;
    public final boolean r;
    public final int s;
    public final u8a w;
    public final long x;
    public final long y;

    public i9a(ArrayList arrayList, ArrayList arrayList2, k5 k5Var, ArrayList arrayList3, long j, a77 a77Var, a77 a77Var2, ru1 ru1Var, boolean z, int i, u8a u8aVar, long j2, long j3, k97 k97Var, vl8 vl8Var, ArrayList arrayList4, ArrayList arrayList5) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = k5Var;
        this.d = arrayList3;
        this.e = j;
        this.f = a77Var;
        this.h = a77Var2;
        this.n = ru1Var;
        this.r = z;
        this.s = i;
        this.w = u8aVar;
        this.x = j2;
        this.y = j3;
        this.E = k97Var;
        this.F = vl8Var;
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
        kba.U(this.s, this.e, 0L, this.x, this.y, this.c, this.n, null, this.f, this.h, null, this.E, this.F, this.w, null, null, arrayList, this.d, arrayList2, null, this.G, this.H, null, this.r, false);
    }
}
