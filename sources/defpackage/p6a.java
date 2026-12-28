package defpackage;
public final class p6a implements p1f {
    public final o6a a;
    public final z68 b = new z68(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public p6a(o6a o6aVar) {
        this.a = o6aVar;
    }

    @Override
    public final void a(int i, z68 z68Var) {
        boolean z;
        int i2;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = z68Var.b + z68Var.A();
        } else {
            i2 = -1;
        }
        if (this.f) {
            if (z) {
                this.f = false;
                z68Var.N(i2);
                this.d = 0;
            } else {
                return;
            }
        }
        while (z68Var.a() > 0) {
            int i3 = this.d;
            z68 z68Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int A = z68Var.A();
                    z68Var.N(z68Var.b - 1);
                    if (A == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(z68Var.a(), 3 - this.d);
                z68Var.k(this.d, min, z68Var2.a);
                int i4 = this.d + min;
                this.d = i4;
                if (i4 == 3) {
                    z68Var2.N(0);
                    z68Var2.M(3);
                    z68Var2.O(1);
                    int A2 = z68Var2.A();
                    int A3 = z68Var2.A();
                    if ((A2 & 128) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                    int i5 = (((A2 & 15) << 8) | A3) + 3;
                    this.c = i5;
                    byte[] bArr = z68Var2.a;
                    if (bArr.length < i5) {
                        z68Var2.c(Math.min(4098, Math.max(i5, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(z68Var.a(), this.c - this.d);
                z68Var.k(this.d, min2, z68Var2.a);
                int i6 = this.d + min2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.e) {
                        if (t7f.q(0, i7, -1, z68Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        z68Var2.M(this.c - 4);
                    } else {
                        z68Var2.M(i7);
                    }
                    z68Var2.N(0);
                    this.a.e(z68Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override
    public final void f(aoe aoeVar, yb4 yb4Var, o1f o1fVar) {
        this.a.f(aoeVar, yb4Var, o1fVar);
        this.f = true;
    }

    @Override
    public final void g() {
        this.f = true;
    }
}
