package defpackage;
public final class k2a implements ndf {
    public final j2a a;
    public final h48 b = new h48(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public k2a(j2a j2aVar) {
        this.a = j2aVar;
    }

    @Override
    public final void a(int i, h48 h48Var) {
        boolean z;
        int i2;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = h48Var.b + h48Var.A();
        } else {
            i2 = -1;
        }
        if (this.f) {
            if (z) {
                this.f = false;
                h48Var.N(i2);
                this.d = 0;
            } else {
                return;
            }
        }
        while (h48Var.a() > 0) {
            int i3 = this.d;
            h48 h48Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int A = h48Var.A();
                    h48Var.N(h48Var.b - 1);
                    if (A == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(h48Var.a(), 3 - this.d);
                h48Var.k(this.d, min, h48Var2.a);
                int i4 = this.d + min;
                this.d = i4;
                if (i4 == 3) {
                    h48Var2.N(0);
                    h48Var2.M(3);
                    h48Var2.O(1);
                    int A2 = h48Var2.A();
                    int A3 = h48Var2.A();
                    if ((A2 & 128) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                    int i5 = (((A2 & 15) << 8) | A3) + 3;
                    this.c = i5;
                    byte[] bArr = h48Var2.a;
                    if (bArr.length < i5) {
                        h48Var2.c(Math.min(4098, Math.max(i5, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(h48Var.a(), this.c - this.d);
                h48Var.k(this.d, min2, h48Var2.a);
                int i6 = this.d + min2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.e) {
                        if (pjf.q(0, i7, -1, h48Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        h48Var2.M(this.c - 4);
                    } else {
                        h48Var2.M(i7);
                    }
                    h48Var2.N(0);
                    this.a.c(h48Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override
    public final void d() {
        this.f = true;
    }

    @Override
    public final void e(yze yzeVar, y94 y94Var, mdf mdfVar) {
        this.a.e(yzeVar, y94Var, mdfVar);
        this.f = true;
    }
}
