package defpackage;
public final class kga implements wae {
    public final jga a;
    public final te8 b = new te8(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public kga(jga jgaVar) {
        this.a = jgaVar;
    }

    @Override
    public final void a(int i, te8 te8Var) {
        boolean z;
        int i2;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = te8Var.b + te8Var.A();
        } else {
            i2 = -1;
        }
        if (this.f) {
            if (z) {
                this.f = false;
                te8Var.N(i2);
                this.d = 0;
            } else {
                return;
            }
        }
        while (te8Var.a() > 0) {
            int i3 = this.d;
            te8 te8Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int A = te8Var.A();
                    te8Var.N(te8Var.b - 1);
                    if (A == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(te8Var.a(), 3 - this.d);
                te8Var.k(this.d, min, te8Var2.a);
                int i4 = this.d + min;
                this.d = i4;
                if (i4 == 3) {
                    te8Var2.N(0);
                    te8Var2.M(3);
                    te8Var2.O(1);
                    int A2 = te8Var2.A();
                    int A3 = te8Var2.A();
                    if ((A2 & 128) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                    int i5 = (((A2 & 15) << 8) | A3) + 3;
                    this.c = i5;
                    byte[] bArr = te8Var2.a;
                    if (bArr.length < i5) {
                        te8Var2.c(Math.min(4098, Math.max(i5, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(te8Var.a(), this.c - this.d);
                te8Var.k(this.d, min2, te8Var2.a);
                int i6 = this.d + min2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.e) {
                        if (ghe.q(0, i7, -1, te8Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        te8Var2.M(this.c - 4);
                    } else {
                        te8Var2.M(i7);
                    }
                    te8Var2.N(0);
                    this.a.a(te8Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override
    public final void b(ywd ywdVar, of4 of4Var, vae vaeVar) {
        this.a.b(ywdVar, of4Var, vaeVar);
        this.f = true;
    }

    @Override
    public final void c() {
        this.f = true;
    }
}
