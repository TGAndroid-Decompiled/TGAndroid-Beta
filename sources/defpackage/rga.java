package defpackage;
public final class rga implements src {
    public final qga a;
    public final ye8 b = new ye8(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public rga(qga qgaVar) {
        this.a = qgaVar;
    }

    @Override
    public final void a(int i, ye8 ye8Var) {
        boolean z;
        int i2;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = ye8Var.b + ye8Var.A();
        } else {
            i2 = -1;
        }
        if (this.f) {
            if (z) {
                this.f = false;
                ye8Var.N(i2);
                this.d = 0;
            } else {
                return;
            }
        }
        while (ye8Var.a() > 0) {
            int i3 = this.d;
            ye8 ye8Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int A = ye8Var.A();
                    ye8Var.N(ye8Var.b - 1);
                    if (A == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(ye8Var.a(), 3 - this.d);
                ye8Var.k(this.d, min, ye8Var2.a);
                int i4 = this.d + min;
                this.d = i4;
                if (i4 == 3) {
                    ye8Var2.N(0);
                    ye8Var2.M(3);
                    ye8Var2.O(1);
                    int A2 = ye8Var2.A();
                    int A3 = ye8Var2.A();
                    if ((A2 & 128) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                    int i5 = (((A2 & 15) << 8) | A3) + 3;
                    this.c = i5;
                    byte[] bArr = ye8Var2.a;
                    if (bArr.length < i5) {
                        ye8Var2.c(Math.min(4098, Math.max(i5, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(ye8Var.a(), this.c - this.d);
                ye8Var.k(this.d, min2, ye8Var2.a);
                int i6 = this.d + min2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.e) {
                        if (ayc.q(0, i7, -1, ye8Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        ye8Var2.M(this.c - 4);
                    } else {
                        ye8Var2.M(i7);
                    }
                    ye8Var2.N(0);
                    this.a.a(ye8Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override
    public final void b(udc udcVar, vf4 vf4Var, rrc rrcVar) {
        this.a.b(udcVar, vf4Var, rrcVar);
        this.f = true;
    }

    @Override
    public final void c() {
        this.f = true;
    }
}
