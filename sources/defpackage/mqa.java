package defpackage;
public final class mqa implements lz {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final cx4 d;
    public final cx4 e;
    public boolean f;
    public boolean g;
    public final oqa h;

    public mqa(oqa oqaVar, long j) {
        boolean z;
        boolean z2;
        this.h = oqaVar;
        this.a = j;
        boolean z3 = false;
        if (!oqaVar.y && !oqaVar.b.contains(1)) {
            z = false;
        } else {
            z = true;
        }
        this.b = z;
        if (!oqaVar.z && !oqaVar.b.contains(2)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.c = z2;
        i4h.q((z || z2) ? true : z3);
        bx4 bx4Var = new bx4();
        bx4Var.s = vt7.n("audio/raw");
        this.d = new cx4(bx4Var);
        bx4 bx4Var2 = new bx4();
        bx4Var2.s = vt7.n("audio/raw");
        bx4Var2.O = 44100;
        bx4Var2.M = 2;
        bx4Var2.P = 2;
        this.e = new cx4(bx4Var2);
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mqa.a():void");
    }

    @Override
    public final int b(x50 x50Var) {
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
                x50Var.a = 0;
                return 2;
            }
        } else if (!z2) {
            x50Var.a = 99;
            return 2;
        }
        x50Var.a = 50;
        return 2;
    }

    @Override
    public final x06 e() {
        return yq9.h;
    }

    @Override
    public final void start() {
        int i;
        long j = this.a;
        oqa oqaVar = this.h;
        oqaVar.f(j);
        boolean z = this.c;
        boolean z2 = this.b;
        if (z2 && z) {
            i = 2;
        } else {
            i = 1;
        }
        oqaVar.c(i);
        if (z2) {
            oqaVar.g(2, this.d);
        }
        if (z) {
            oqaVar.g(2, oqa.B);
        }
        a();
    }

    @Override
    public final void release() {
    }
}
