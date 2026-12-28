package defpackage;
public final class jga implements wy {
    public final long a;
    public final boolean b;
    public final boolean c;
    public final dt4 d;
    public final dt4 e;
    public boolean f;
    public boolean g;
    public final lga h;

    public jga(lga lgaVar, long j) {
        boolean z;
        boolean z2;
        this.h = lgaVar;
        this.a = j;
        boolean z3 = false;
        if (!lgaVar.y && !lgaVar.b.contains(1)) {
            z = false;
        } else {
            z = true;
        }
        this.b = z;
        if (!lgaVar.z && !lgaVar.b.contains(2)) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.c = z2;
        evh.q((z || z2) ? true : z3);
        ct4 ct4Var = new ct4();
        ct4Var.s = sm7.n("audio/raw");
        this.d = new dt4(ct4Var);
        ct4 ct4Var2 = new ct4();
        ct4Var2.s = sm7.n("audio/raw");
        ct4Var2.O = 44100;
        ct4Var2.M = 2;
        ct4Var2.P = 2;
        this.e = new dt4(ct4Var2);
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jga.a():void");
    }

    @Override
    public final int b(i50 i50Var) {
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
                i50Var.a = 0;
                return 2;
            }
        } else if (!z2) {
            i50Var.a = 99;
            return 2;
        }
        i50Var.a = 50;
        return 2;
    }

    @Override
    public final hv5 e() {
        return th9.h;
    }

    @Override
    public final void start() {
        int i;
        long j = this.a;
        lga lgaVar = this.h;
        lgaVar.f(j);
        boolean z = this.c;
        boolean z2 = this.b;
        if (z2 && z) {
            i = 2;
        } else {
            i = 1;
        }
        lgaVar.c(i);
        if (z2) {
            lgaVar.g(2, this.d);
        }
        if (z) {
            lgaVar.g(2, lga.B);
        }
        a();
    }

    @Override
    public final void release() {
    }
}
