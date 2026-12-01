package defpackage;
public final class h3a implements rbc {
    public final g3a a;
    public final n28 b = new n28(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public h3a(g3a g3aVar) {
        this.a = g3aVar;
    }

    @Override
    public final void a(int i, n28 n28Var) {
        boolean z;
        int i2;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = n28Var.b + n28Var.A();
        } else {
            i2 = -1;
        }
        if (this.f) {
            if (z) {
                this.f = false;
                n28Var.N(i2);
                this.d = 0;
            } else {
                return;
            }
        }
        while (n28Var.a() > 0) {
            int i3 = this.d;
            n28 n28Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int A = n28Var.A();
                    n28Var.N(n28Var.b - 1);
                    if (A == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(n28Var.a(), 3 - this.d);
                n28Var.k(this.d, min, n28Var2.a);
                int i4 = this.d + min;
                this.d = i4;
                if (i4 == 3) {
                    n28Var2.N(0);
                    n28Var2.M(3);
                    n28Var2.O(1);
                    int A2 = n28Var2.A();
                    int A3 = n28Var2.A();
                    if ((A2 & 128) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                    int i5 = (((A2 & 15) << 8) | A3) + 3;
                    this.c = i5;
                    byte[] bArr = n28Var2.a;
                    if (bArr.length < i5) {
                        n28Var2.c(Math.min(4098, Math.max(i5, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(n28Var.a(), this.c - this.d);
                n28Var.k(this.d, min2, n28Var2.a);
                int i6 = this.d + min2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.e) {
                        if (mhc.p(0, i7, -1, n28Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        n28Var2.M(this.c - 4);
                    } else {
                        n28Var2.M(i7);
                    }
                    n28Var2.N(0);
                    this.a.b(n28Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override
    public final void c(zxb zxbVar, m94 m94Var, qbc qbcVar) {
        this.a.c(zxbVar, m94Var, qbcVar);
        this.f = true;
    }

    @Override
    public final void d() {
        this.f = true;
    }
}
