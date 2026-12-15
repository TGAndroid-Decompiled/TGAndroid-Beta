package defpackage;
public final class f7a implements ngc {
    public final e7a a;
    public final p68 b = new p68(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public f7a(e7a e7aVar) {
        this.a = e7aVar;
    }

    @Override
    public final void a(int i, p68 p68Var) {
        boolean z;
        int i2;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = p68Var.b + p68Var.A();
        } else {
            i2 = -1;
        }
        if (this.f) {
            if (z) {
                this.f = false;
                p68Var.N(i2);
                this.d = 0;
            } else {
                return;
            }
        }
        while (p68Var.a() > 0) {
            int i3 = this.d;
            p68 p68Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int A = p68Var.A();
                    p68Var.N(p68Var.b - 1);
                    if (A == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(p68Var.a(), 3 - this.d);
                p68Var.k(this.d, min, p68Var2.a);
                int i4 = this.d + min;
                this.d = i4;
                if (i4 == 3) {
                    p68Var2.N(0);
                    p68Var2.M(3);
                    p68Var2.O(1);
                    int A2 = p68Var2.A();
                    int A3 = p68Var2.A();
                    if ((A2 & 128) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                    int i5 = (((A2 & 15) << 8) | A3) + 3;
                    this.c = i5;
                    byte[] bArr = p68Var2.a;
                    if (bArr.length < i5) {
                        p68Var2.c(Math.min(4098, Math.max(i5, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(p68Var.a(), this.c - this.d);
                p68Var.k(this.d, min2, p68Var2.a);
                int i6 = this.d + min2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.e) {
                        if (gmc.p(0, i7, -1, p68Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        p68Var2.M(this.c - 4);
                    } else {
                        p68Var2.M(i7);
                    }
                    p68Var2.N(0);
                    this.a.b(p68Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override
    public final void c(u2c u2cVar, bb4 bb4Var, mgc mgcVar) {
        this.a.c(u2cVar, bb4Var, mgcVar);
        this.f = true;
    }

    @Override
    public final void d() {
        this.f = true;
    }
}
