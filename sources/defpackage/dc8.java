package defpackage;
public final class dc8 implements kcc {
    public final dx3 a;
    public final ze1 b = new ze1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public syb e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public dc8(dx3 dx3Var) {
        this.a = dx3Var;
    }

    @Override
    public final void a(int i, d38 d38Var) {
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
        dx3 dx3Var = this.a;
        if (i4 != 0) {
            byte b5 = this.c;
            if (b5 != 0 && b5 != 1) {
                if (b5 != 2) {
                    if (b5 == 3) {
                        if (this.j != -1) {
                            bmd.f("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                        }
                        dx3Var.e();
                    } else {
                        knb.c();
                        return;
                    }
                } else {
                    bmd.f("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            if (d38Var.c == 0) {
                dx3Var.f();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i7 = i;
        while (d38Var.a() > 0) {
            byte b6 = this.c;
            if (b6 != 0) {
                ze1 ze1Var = this.b;
                if (b6 != 1) {
                    if (b6 != b3) {
                        if (b6 == b4) {
                            int a = d38Var.a();
                            int i8 = this.j;
                            if (i8 == i5) {
                                i3 = i6;
                            } else {
                                i3 = a - i8;
                            }
                            if (i3 > 0) {
                                a -= i3;
                                d38Var.M(d38Var.b + a);
                            }
                            dx3Var.b(d38Var);
                            int i9 = this.j;
                            if (i9 != i5) {
                                int i10 = i9 - a;
                                this.j = i10;
                                if (i10 == 0) {
                                    dx3Var.e();
                                    this.c = (byte) 1;
                                    this.d = i6;
                                }
                            }
                            i2 = i6;
                            b = b4;
                        } else {
                            knb.c();
                            return;
                        }
                    } else {
                        if (b(d38Var, ze1Var.b, Math.min(10, this.i)) && b(d38Var, null, this.i)) {
                            ze1Var.l(i6);
                            int i11 = 4;
                            if (this.f) {
                                ze1Var.n(4);
                                ze1Var.n(1);
                                ze1Var.n(1);
                                long f = (ze1Var.f(b4) << 30) | (ze1Var.f(15) << 15) | ze1Var.f(15);
                                ze1Var.n(1);
                                if (!this.h && this.g) {
                                    ze1Var.n(4);
                                    ze1Var.n(1);
                                    ze1Var.n(1);
                                    ze1Var.n(1);
                                    this.e.b((ze1Var.f(b4) << 30) | (ze1Var.f(15) << 15) | ze1Var.f(15));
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
                            dx3Var.g(i7, j);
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
                    if (b(d38Var, ze1Var.b, 9)) {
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
                d38Var.O(d38Var.a());
            }
            b4 = b;
            i6 = i2;
            i5 = -1;
            b3 = 2;
        }
    }

    public final boolean b(d38 d38Var, byte[] bArr, int i) {
        int min = Math.min(d38Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            d38Var.O(min);
        } else {
            d38Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        if (i2 == i) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(syb sybVar, ha4 ha4Var, jcc jccVar) {
        this.e = sybVar;
        this.a.h(ha4Var, jccVar);
    }

    @Override
    public final void d() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.d();
    }

    public final boolean e() {
        ze1 ze1Var = this.b;
        ze1Var.l(0);
        int f = ze1Var.f(24);
        if (f != 1) {
            z00.p(f, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        ze1Var.n(8);
        int f2 = ze1Var.f(16);
        ze1Var.n(5);
        this.k = ze1Var.e();
        ze1Var.n(2);
        this.f = ze1Var.e();
        this.g = ze1Var.e();
        ze1Var.n(6);
        int f3 = ze1Var.f(8);
        this.i = f3;
        if (f2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (f2 - 3) - f3;
        this.j = i;
        if (i < 0) {
            bmd.f("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }
}
