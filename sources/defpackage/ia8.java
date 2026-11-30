package defpackage;
public final class ia8 implements jac {
    public final mv3 a;
    public final ae1 b = new ae1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public rwb e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public ia8(mv3 mv3Var) {
        this.a = mv3Var;
    }

    @Override
    public final void a(int i, i18 i18Var) {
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
        mv3 mv3Var = this.a;
        if (i4 != 0) {
            byte b5 = this.c;
            if (b5 != 0 && b5 != 1) {
                if (b5 != 2) {
                    if (b5 == 3) {
                        if (this.j != -1) {
                            xjd.f("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                        }
                        mv3Var.e();
                    } else {
                        llb.c();
                        return;
                    }
                } else {
                    xjd.f("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            if (i18Var.c == 0) {
                mv3Var.f();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i7 = i;
        while (i18Var.a() > 0) {
            byte b6 = this.c;
            if (b6 != 0) {
                ae1 ae1Var = this.b;
                if (b6 != 1) {
                    if (b6 != b3) {
                        if (b6 == b4) {
                            int a = i18Var.a();
                            int i8 = this.j;
                            if (i8 == i5) {
                                i3 = i6;
                            } else {
                                i3 = a - i8;
                            }
                            if (i3 > 0) {
                                a -= i3;
                                i18Var.M(i18Var.b + a);
                            }
                            mv3Var.b(i18Var);
                            int i9 = this.j;
                            if (i9 != i5) {
                                int i10 = i9 - a;
                                this.j = i10;
                                if (i10 == 0) {
                                    mv3Var.e();
                                    this.c = (byte) 1;
                                    this.d = i6;
                                }
                            }
                            i2 = i6;
                            b = b4;
                        } else {
                            llb.c();
                            return;
                        }
                    } else {
                        if (b(i18Var, ae1Var.b, Math.min(10, this.i)) && b(i18Var, null, this.i)) {
                            ae1Var.l(i6);
                            int i11 = 4;
                            if (this.f) {
                                ae1Var.n(4);
                                ae1Var.n(1);
                                ae1Var.n(1);
                                long f = (ae1Var.f(b4) << 30) | (ae1Var.f(15) << 15) | ae1Var.f(15);
                                ae1Var.n(1);
                                if (!this.h && this.g) {
                                    ae1Var.n(4);
                                    ae1Var.n(1);
                                    ae1Var.n(1);
                                    ae1Var.n(1);
                                    this.e.b((ae1Var.f(b4) << 30) | (ae1Var.f(15) << 15) | ae1Var.f(15));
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
                            mv3Var.g(i7, j);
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
                    if (b(i18Var, ae1Var.b, 9)) {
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
                i18Var.O(i18Var.a());
            }
            b4 = b;
            i6 = i2;
            i5 = -1;
            b3 = 2;
        }
    }

    public final boolean b(i18 i18Var, byte[] bArr, int i) {
        int min = Math.min(i18Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            i18Var.O(min);
        } else {
            i18Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        if (i2 == i) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(rwb rwbVar, r84 r84Var, iac iacVar) {
        this.e = rwbVar;
        this.a.h(r84Var, iacVar);
    }

    @Override
    public final void d() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.d();
    }

    public final boolean e() {
        ae1 ae1Var = this.b;
        ae1Var.l(0);
        int f = ae1Var.f(24);
        if (f != 1) {
            b00.p(f, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        ae1Var.n(8);
        int f2 = ae1Var.f(16);
        ae1Var.n(5);
        this.k = ae1Var.e();
        ae1Var.n(2);
        this.f = ae1Var.e();
        this.g = ae1Var.e();
        ae1Var.n(6);
        int f3 = ae1Var.f(8);
        this.i = f3;
        if (f2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (f2 - 3) - f3;
        this.j = i;
        if (i < 0) {
            xjd.f("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }
}
