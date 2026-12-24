package defpackage;
public final class uqa implements nz {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final ix4 d;
    public final ix4 e;
    public boolean f;
    public boolean g;
    public final wqa h;

    public uqa(wqa wqaVar, long j) {
        boolean z;
        boolean z2;
        this.h = wqaVar;
        this.a = j;
        boolean z3 = false;
        if (!wqaVar.y && !wqaVar.b.contains(1)) {
            z = false;
        } else {
            z = true;
        }
        this.b = z;
        if (!wqaVar.z && !wqaVar.b.contains(2)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.c = z2;
        alf.q((z || z2) ? true : z3);
        hx4 hx4Var = new hx4();
        hx4Var.s = zt7.n("audio/raw");
        this.d = new ix4(hx4Var);
        hx4 hx4Var2 = new hx4();
        hx4Var2.s = zt7.n("audio/raw");
        hx4Var2.O = 44100;
        hx4Var2.M = 2;
        hx4Var2.P = 2;
        this.e = new ix4(hx4Var2);
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uqa.a():void");
    }

    @Override
    public final int b(z50 z50Var) {
        boolean z;
        boolean z2 = true;
        if (this.b && !this.f) {
            z = true;
        } else {
            z = false;
        }
        if (!this.c || this.g) {
            z2 = false;
        }
        if (z) {
            if (z2) {
                z50Var.a = 0;
                return 2;
            }
        } else if (!z2) {
            z50Var.a = 99;
            return 2;
        }
        z50Var.a = 50;
        return 2;
    }

    @Override
    public final f16 e() {
        return er9.h;
    }

    @Override
    public final void start() {
        int i;
        long j = this.a;
        wqa wqaVar = this.h;
        wqaVar.f(j);
        boolean z = this.c;
        boolean z2 = this.b;
        if (z2 && z) {
            i = 2;
        } else {
            i = 1;
        }
        wqaVar.c(i);
        if (z2) {
            wqaVar.g(2, this.d);
        }
        if (z) {
            wqaVar.g(2, wqa.B);
        }
        a();
    }

    @Override
    public final void release() {
    }
}
