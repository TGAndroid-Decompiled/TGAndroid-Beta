package defpackage;
public final class e2a implements jac {
    public final d2a a;
    public final i18 b = new i18(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public e2a(d2a d2aVar) {
        this.a = d2aVar;
    }

    @Override
    public final void a(int i, i18 i18Var) {
        boolean z;
        int i2;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = i18Var.b + i18Var.A();
        } else {
            i2 = -1;
        }
        if (this.f) {
            if (z) {
                this.f = false;
                i18Var.N(i2);
                this.d = 0;
            } else {
                return;
            }
        }
        while (i18Var.a() > 0) {
            int i3 = this.d;
            i18 i18Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int A = i18Var.A();
                    i18Var.N(i18Var.b - 1);
                    if (A == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(i18Var.a(), 3 - this.d);
                i18Var.k(this.d, min, i18Var2.a);
                int i4 = this.d + min;
                this.d = i4;
                if (i4 == 3) {
                    i18Var2.N(0);
                    i18Var2.M(3);
                    i18Var2.O(1);
                    int A2 = i18Var2.A();
                    int A3 = i18Var2.A();
                    if ((A2 & 128) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                    int i5 = (((A2 & 15) << 8) | A3) + 3;
                    this.c = i5;
                    byte[] bArr = i18Var2.a;
                    if (bArr.length < i5) {
                        i18Var2.c(Math.min(4098, Math.max(i5, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(i18Var.a(), this.c - this.d);
                i18Var.k(this.d, min2, i18Var2.a);
                int i6 = this.d + min2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.e) {
                        if (egc.p(0, i7, -1, i18Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        i18Var2.M(this.c - 4);
                    } else {
                        i18Var2.M(i7);
                    }
                    i18Var2.N(0);
                    this.a.b(i18Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override
    public final void c(rwb rwbVar, r84 r84Var, iac iacVar) {
        this.a.c(rwbVar, r84Var, iacVar);
        this.f = true;
    }

    @Override
    public final void d() {
        this.f = true;
    }
}
