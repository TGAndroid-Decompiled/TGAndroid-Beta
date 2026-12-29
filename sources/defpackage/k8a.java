package defpackage;
public final class k8a implements h5f {
    public final j8a a;
    public final r88 b = new r88(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public k8a(j8a j8aVar) {
        this.a = j8aVar;
    }

    @Override
    public final void a(int i, r88 r88Var) {
        boolean z;
        int i2;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = r88Var.b + r88Var.A();
        } else {
            i2 = -1;
        }
        if (this.f) {
            if (z) {
                this.f = false;
                r88Var.N(i2);
                this.d = 0;
            } else {
                return;
            }
        }
        while (r88Var.a() > 0) {
            int i3 = this.d;
            r88 r88Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int A = r88Var.A();
                    r88Var.N(r88Var.b - 1);
                    if (A == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(r88Var.a(), 3 - this.d);
                r88Var.k(this.d, min, r88Var2.a);
                int i4 = this.d + min;
                this.d = i4;
                if (i4 == 3) {
                    r88Var2.N(0);
                    r88Var2.M(3);
                    r88Var2.O(1);
                    int A2 = r88Var2.A();
                    int A3 = r88Var2.A();
                    if ((A2 & 128) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                    int i5 = (((A2 & 15) << 8) | A3) + 3;
                    this.c = i5;
                    byte[] bArr = r88Var2.a;
                    if (bArr.length < i5) {
                        r88Var2.c(Math.min(4098, Math.max(i5, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(r88Var.a(), this.c - this.d);
                r88Var.k(this.d, min2, r88Var2.a);
                int i6 = this.d + min2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.e) {
                        if (lbf.q(0, i7, -1, r88Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        r88Var2.M(this.c - 4);
                    } else {
                        r88Var2.M(i7);
                    }
                    r88Var2.N(0);
                    this.a.e(r88Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override
    public final void f(bre breVar, zb4 zb4Var, g5f g5fVar) {
        this.a.f(breVar, zb4Var, g5fVar);
        this.f = true;
    }

    @Override
    public final void g() {
        this.f = true;
    }
}
