package defpackage;
public final class sfa implements jqc {
    public final rfa a;
    public final yd8 b = new yd8(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public sfa(rfa rfaVar) {
        this.a = rfaVar;
    }

    @Override
    public final void a(int i, yd8 yd8Var) {
        boolean z;
        int i2;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i2 = yd8Var.b + yd8Var.A();
        } else {
            i2 = -1;
        }
        if (this.f) {
            if (z) {
                this.f = false;
                yd8Var.N(i2);
                this.d = 0;
            } else {
                return;
            }
        }
        while (yd8Var.a() > 0) {
            int i3 = this.d;
            yd8 yd8Var2 = this.b;
            if (i3 < 3) {
                if (i3 == 0) {
                    int A = yd8Var.A();
                    yd8Var.N(yd8Var.b - 1);
                    if (A == 255) {
                        this.f = true;
                        return;
                    }
                }
                int min = Math.min(yd8Var.a(), 3 - this.d);
                yd8Var.k(this.d, min, yd8Var2.a);
                int i4 = this.d + min;
                this.d = i4;
                if (i4 == 3) {
                    yd8Var2.N(0);
                    yd8Var2.M(3);
                    yd8Var2.O(1);
                    int A2 = yd8Var2.A();
                    int A3 = yd8Var2.A();
                    if ((A2 & 128) != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.e = z2;
                    int i5 = (((A2 & 15) << 8) | A3) + 3;
                    this.c = i5;
                    byte[] bArr = yd8Var2.a;
                    if (bArr.length < i5) {
                        yd8Var2.c(Math.min(4098, Math.max(i5, bArr.length << 1)));
                    }
                }
            } else {
                int min2 = Math.min(yd8Var.a(), this.c - this.d);
                yd8Var.k(this.d, min2, yd8Var2.a);
                int i6 = this.d + min2;
                this.d = i6;
                int i7 = this.c;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.e) {
                        if (swc.q(0, i7, -1, yd8Var2.a) != 0) {
                            this.f = true;
                            return;
                        }
                        yd8Var2.M(this.c - 4);
                    } else {
                        yd8Var2.M(i7);
                    }
                    yd8Var2.N(0);
                    this.a.a(yd8Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override
    public final void b(kcc kccVar, tf4 tf4Var, iqc iqcVar) {
        this.a.b(kccVar, tf4Var, iqcVar);
        this.f = true;
    }

    @Override
    public final void c() {
        this.f = true;
    }
}
