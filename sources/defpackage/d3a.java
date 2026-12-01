package defpackage;
public final class d3a implements lbc {
    public final c3a a;
    public final j28 b = new j28(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public d3a(c3a c3aVar) {
        this.a = c3aVar;
    }

    @Override
    public final void a(int i, j28 j28Var) {
        boolean z;
        int i2;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = j28Var.b + j28Var.A();
        } else {
            i2 = -1;
        }
        if (this.f) {
            if (z) {
                this.f = false;
                j28Var.N(i2);
                this.d = 0;
            } else {
                return;
            }
        }
        while (j28Var.a() > 0) {
            int i3 = this.d;
            j28 j28Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int A = j28Var.A();
                    j28Var.N(j28Var.b - 1);
                    if (A == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(j28Var.a(), 3 - this.d);
                j28Var.k(this.d, min, j28Var2.a);
                int i4 = this.d + min;
                this.d = i4;
                if (i4 == 3) {
                    j28Var2.N(0);
                    j28Var2.M(3);
                    j28Var2.O(1);
                    int A2 = j28Var2.A();
                    int A3 = j28Var2.A();
                    if ((A2 & 128) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                    int i5 = (((A2 & 15) << 8) | A3) + 3;
                    this.c = i5;
                    byte[] bArr = j28Var2.a;
                    if (bArr.length < i5) {
                        j28Var2.c(Math.min(4098, Math.max(i5, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(j28Var.a(), this.c - this.d);
                j28Var.k(this.d, min2, j28Var2.a);
                int i6 = this.d + min2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.e) {
                        if (ghc.p(0, i7, -1, j28Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        j28Var2.M(this.c - 4);
                    } else {
                        j28Var2.M(i7);
                    }
                    j28Var2.N(0);
                    this.a.b(j28Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override
    public final void c(uxb uxbVar, m94 m94Var, kbc kbcVar) {
        this.a.c(uxbVar, m94Var, kbcVar);
        this.f = true;
    }

    @Override
    public final void d() {
        this.f = true;
    }
}
