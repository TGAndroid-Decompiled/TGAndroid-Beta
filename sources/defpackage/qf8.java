package defpackage;
public final class qf8 implements p1f {
    public final yy3 a;
    public final of1 b = new of1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public aoe e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public qf8(yy3 yy3Var) {
        this.a = yy3Var;
    }

    @Override
    public final void a(int i, z68 z68Var) {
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
        yy3 yy3Var = this.a;
        if (i4 != 0) {
            byte b5 = this.c;
            if (b5 != 0 && b5 != 1) {
                if (b5 != 2) {
                    if (b5 == 3) {
                        if (this.j != -1) {
                            cdg.g("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                        }
                        yy3Var.h();
                    } else {
                        vce.a();
                        return;
                    }
                } else {
                    cdg.g("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            if (z68Var.c == 0) {
                yy3Var.i();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i7 = i;
        while (z68Var.a() > 0) {
            byte b6 = this.c;
            if (b6 != 0) {
                of1 of1Var = this.b;
                if (b6 != 1) {
                    if (b6 != b3) {
                        if (b6 == b4) {
                            int a = z68Var.a();
                            int i8 = this.j;
                            if (i8 == i5) {
                                i3 = i6;
                            } else {
                                i3 = a - i8;
                            }
                            if (i3 > 0) {
                                a -= i3;
                                z68Var.M(z68Var.b + a);
                            }
                            yy3Var.e(z68Var);
                            int i9 = this.j;
                            if (i9 != i5) {
                                int i10 = i9 - a;
                                this.j = i10;
                                if (i10 == 0) {
                                    yy3Var.h();
                                    this.c = (byte) 1;
                                    this.d = i6;
                                }
                            }
                            i2 = i6;
                            b = b4;
                        } else {
                            vce.a();
                            return;
                        }
                    } else {
                        if (b(z68Var, of1Var.b, Math.min(10, this.i)) && b(z68Var, null, this.i)) {
                            of1Var.l(i6);
                            int i11 = 4;
                            if (this.f) {
                                of1Var.n(4);
                                of1Var.n(1);
                                of1Var.n(1);
                                long f = (of1Var.f(b4) << 30) | (of1Var.f(15) << 15) | of1Var.f(15);
                                of1Var.n(1);
                                if (!this.h && this.g) {
                                    of1Var.n(4);
                                    of1Var.n(1);
                                    of1Var.n(1);
                                    of1Var.n(1);
                                    this.e.b((of1Var.f(b4) << 30) | (of1Var.f(15) << 15) | of1Var.f(15));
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
                            yy3Var.j(i7, j);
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
                    if (b(z68Var, of1Var.b, 9)) {
                        if (c()) {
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
                z68Var.O(z68Var.a());
            }
            b4 = b;
            i6 = i2;
            i5 = -1;
            b3 = 2;
        }
    }

    public final boolean b(z68 z68Var, byte[] bArr, int i) {
        int min = Math.min(z68Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            z68Var.O(min);
        } else {
            z68Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        if (i2 == i) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        of1 of1Var = this.b;
        of1Var.l(0);
        int f = of1Var.f(24);
        if (f != 1) {
            vs8.q(f, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        of1Var.n(8);
        int f2 = of1Var.f(16);
        of1Var.n(5);
        this.k = of1Var.e();
        of1Var.n(2);
        this.f = of1Var.e();
        this.g = of1Var.e();
        of1Var.n(6);
        int f3 = of1Var.f(8);
        this.i = f3;
        if (f2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (f2 - 3) - f3;
        this.j = i;
        if (i < 0) {
            cdg.g("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }

    @Override
    public final void f(aoe aoeVar, yb4 yb4Var, o1f o1fVar) {
        this.e = aoeVar;
        this.a.k(yb4Var, o1fVar);
    }

    @Override
    public final void g() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.g();
    }
}
