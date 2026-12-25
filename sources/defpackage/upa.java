package defpackage;
public final class upa implements nz {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final gx4 d;
    public final gx4 e;
    public boolean f;
    public boolean g;
    public final wpa h;

    public upa(wpa wpaVar, long j) {
        boolean z;
        boolean z2;
        this.h = wpaVar;
        this.a = j;
        boolean z3 = false;
        if (!wpaVar.y && !wpaVar.b.contains(1)) {
            z = false;
        } else {
            z = true;
        }
        this.b = z;
        if (!wpaVar.z && !wpaVar.b.contains(2)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.c = z2;
        tjf.q((z || z2) ? true : z3);
        fx4 fx4Var = new fx4();
        fx4Var.s = lt7.n("audio/raw");
        this.d = new gx4(fx4Var);
        fx4 fx4Var2 = new fx4();
        fx4Var2.s = lt7.n("audio/raw");
        fx4Var2.O = 44100;
        fx4Var2.M = 2;
        fx4Var2.P = 2;
        this.e = new gx4(fx4Var2);
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.upa.a():void");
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
    public final b16 e() {
        return eq9.h;
    }

    @Override
    public final void start() {
        int i;
        long j = this.a;
        wpa wpaVar = this.h;
        wpaVar.f(j);
        boolean z = this.c;
        boolean z2 = this.b;
        if (z2 && z) {
            i = 2;
        } else {
            i = 1;
        }
        wpaVar.c(i);
        if (z2) {
            wpaVar.g(2, this.d);
        }
        if (z) {
            wpaVar.g(2, wpa.B);
        }
        a();
    }

    @Override
    public final void release() {
    }
}
