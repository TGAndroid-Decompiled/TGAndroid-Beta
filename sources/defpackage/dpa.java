package defpackage;
public final class dpa implements ny {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final ew4 d;
    public final ew4 e;
    public boolean f;
    public boolean g;
    public final fpa h;

    public dpa(fpa fpaVar, long j) {
        boolean z;
        boolean z2;
        this.h = fpaVar;
        this.a = j;
        boolean z3 = false;
        if (!fpaVar.y && !fpaVar.b.contains(1)) {
            z = false;
        } else {
            z = true;
        }
        this.b = z;
        if (!fpaVar.z && !fpaVar.b.contains(2)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.c = z2;
        nif.q((z || z2) ? true : z3);
        dw4 dw4Var = new dw4();
        dw4Var.s = ns7.n("audio/raw");
        this.d = new ew4(dw4Var);
        dw4 dw4Var2 = new dw4();
        dw4Var2.s = ns7.n("audio/raw");
        dw4Var2.O = 44100;
        dw4Var2.M = 2;
        dw4Var2.P = 2;
        this.e = new ew4(dw4Var2);
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dpa.a():void");
    }

    @Override
    public final int b(z40 z40Var) {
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
                z40Var.a = 0;
                return 2;
            }
        } else if (!z2) {
            z40Var.a = 99;
            return 2;
        }
        z40Var.a = 50;
        return 2;
    }

    @Override
    public final yz5 e() {
        return mp9.h;
    }

    @Override
    public final void start() {
        int i;
        long j = this.a;
        fpa fpaVar = this.h;
        fpaVar.f(j);
        boolean z = this.c;
        boolean z2 = this.b;
        if (z2 && z) {
            i = 2;
        } else {
            i = 1;
        }
        fpaVar.c(i);
        if (z2) {
            fpaVar.g(2, this.d);
        }
        if (z) {
            fpaVar.g(2, fpa.B);
        }
        a();
    }

    @Override
    public final void release() {
    }
}
