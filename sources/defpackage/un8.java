package defpackage;
public final class un8 implements wae {
    public final z14 a;
    public final xg1 b = new xg1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public ywd e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public un8(z14 z14Var) {
        this.a = z14Var;
    }

    @Override
    public final void a(int i, te8 te8Var) {
        int i2;
        byte b;
        byte b2;
        int i3;
        long j;
        this.e.getClass();
        int i4 = i & 1;
        int i5 = -1;
        byte b3 = 2;
        int i6 = 0;
        byte b4 = 3;
        z14 z14Var = this.a;
        if (i4 != 0) {
            byte b5 = this.c;
            if (b5 != 0 && b5 != 1) {
                if (b5 != 2) {
                    if (b5 == 3) {
                        if (this.j != -1) {
                            rmf.g("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                        }
                        z14Var.d();
                    } else {
                        dld.a();
                        return;
                    }
                } else {
                    rmf.g("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            if (te8Var.c == 0) {
                z14Var.e();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i7 = i;
        while (te8Var.a() > 0) {
            byte b6 = this.c;
            if (b6 != 0) {
                xg1 xg1Var = this.b;
                if (b6 != 1) {
                    if (b6 != b3) {
                        if (b6 == b4) {
                            int a = te8Var.a();
                            int i8 = this.j;
                            if (i8 == i5) {
                                i3 = i6;
                            } else {
                                i3 = a - i8;
                            }
                            if (i3 > 0) {
                                a -= i3;
                                te8Var.M(te8Var.b + a);
                            }
                            z14Var.a(te8Var);
                            int i9 = this.j;
                            if (i9 != i5) {
                                int i10 = i9 - a;
                                this.j = i10;
                                if (i10 == 0) {
                                    z14Var.d();
                                    this.c = (byte) 1;
                                    this.d = i6;
                                }
                            }
                            i2 = i6;
                            b = b4;
                        } else {
                            dld.a();
                            return;
                        }
                    } else {
                        if (d(te8Var, xg1Var.b, Math.min(10, this.i)) && d(te8Var, null, this.i)) {
                            xg1Var.l(i6);
                            int i11 = 4;
                            if (this.f) {
                                xg1Var.n(4);
                                xg1Var.n(1);
                                xg1Var.n(1);
                                long f = (xg1Var.f(b4) << 30) | (xg1Var.f(15) << 15) | xg1Var.f(15);
                                xg1Var.n(1);
                                if (!this.h && this.g) {
                                    xg1Var.n(4);
                                    xg1Var.n(1);
                                    xg1Var.n(1);
                                    xg1Var.n(1);
                                    this.e.b((xg1Var.f(b4) << 30) | (xg1Var.f(15) << 15) | xg1Var.f(15));
                                    this.h = true;
                                }
                                j = this.e.b(f);
                            } else {
                                j = -9223372036854775807L;
                            }
                            if (!this.k) {
                                i11 = 0;
                            }
                            i7 |= i11;
                            z14Var.f(i7, j);
                            this.c = (byte) 3;
                            this.d = 0;
                            b4 = 3;
                            i5 = -1;
                            b3 = 2;
                            i6 = 0;
                        } else {
                            b = b4;
                            i2 = i6;
                        }
                    }
                } else {
                    b = b4;
                    if (d(te8Var, xg1Var.b, 9)) {
                        if (e()) {
                            b2 = 2;
                        } else {
                            b2 = 0;
                        }
                        this.c = b2;
                        i2 = 0;
                        this.d = 0;
                    } else {
                        i2 = 0;
                    }
                }
            } else {
                i2 = i6;
                b = b4;
                te8Var.O(te8Var.a());
            }
            b4 = b;
            i6 = i2;
            i5 = -1;
            b3 = 2;
        }
    }

    @Override
    public final void b(ywd ywdVar, of4 of4Var, vae vaeVar) {
        this.e = ywdVar;
        this.a.g(of4Var, vaeVar);
    }

    @Override
    public final void c() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.c();
    }

    public final boolean d(te8 te8Var, byte[] bArr, int i) {
        int min = Math.min(te8Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            te8Var.O(min);
        } else {
            te8Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        if (i2 == i) {
            return true;
        }
        return false;
    }

    public final boolean e() {
        xg1 xg1Var = this.b;
        xg1Var.l(0);
        int f = xg1Var.f(24);
        if (f != 1) {
            g19.q(f, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        xg1Var.n(8);
        int f2 = xg1Var.f(16);
        xg1Var.n(5);
        this.k = xg1Var.e();
        xg1Var.n(2);
        this.f = xg1Var.e();
        this.g = xg1Var.e();
        xg1Var.n(6);
        int f3 = xg1Var.f(8);
        this.i = f3;
        if (f2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (f2 - 3) - f3;
        this.j = i;
        if (i < 0) {
            rmf.g("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }
}
