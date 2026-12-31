package defpackage;
public final class mc8 implements ndf {
    public final hx3 a;
    public final af1 b = new af1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public yze e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public mc8(hx3 hx3Var) {
        this.a = hx3Var;
    }

    @Override
    public final void a(int i, h48 h48Var) {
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
        hx3 hx3Var = this.a;
        if (i4 != 0) {
            byte b5 = this.c;
            if (b5 != 0 && b5 != 1) {
                if (b5 != 2) {
                    if (b5 == 3) {
                        if (this.j != -1) {
                            log.g("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                        }
                        hx3Var.e();
                    } else {
                        une.a();
                        return;
                    }
                } else {
                    log.g("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            if (h48Var.c == 0) {
                hx3Var.f();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i7 = i;
        while (h48Var.a() > 0) {
            byte b6 = this.c;
            if (b6 != 0) {
                af1 af1Var = this.b;
                if (b6 != 1) {
                    if (b6 != b3) {
                        if (b6 == b4) {
                            int a = h48Var.a();
                            int i8 = this.j;
                            if (i8 == i5) {
                                i3 = i6;
                            } else {
                                i3 = a - i8;
                            }
                            if (i3 > 0) {
                                a -= i3;
                                h48Var.M(h48Var.b + a);
                            }
                            hx3Var.c(h48Var);
                            int i9 = this.j;
                            if (i9 != i5) {
                                int i10 = i9 - a;
                                this.j = i10;
                                if (i10 == 0) {
                                    hx3Var.e();
                                    this.c = (byte) 1;
                                    this.d = i6;
                                }
                            }
                            i2 = i6;
                            b = b4;
                        } else {
                            une.a();
                            return;
                        }
                    } else {
                        if (b(h48Var, af1Var.b, Math.min(10, this.i)) && b(h48Var, null, this.i)) {
                            af1Var.l(i6);
                            int i11 = 4;
                            if (this.f) {
                                af1Var.n(4);
                                af1Var.n(1);
                                af1Var.n(1);
                                long f = (af1Var.f(b4) << 30) | (af1Var.f(15) << 15) | af1Var.f(15);
                                af1Var.n(1);
                                if (!this.h && this.g) {
                                    af1Var.n(4);
                                    af1Var.n(1);
                                    af1Var.n(1);
                                    af1Var.n(1);
                                    this.e.b((af1Var.f(b4) << 30) | (af1Var.f(15) << 15) | af1Var.f(15));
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
                            hx3Var.g(i7, j);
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
                    if (b(h48Var, af1Var.b, 9)) {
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
                h48Var.O(h48Var.a());
            }
            b4 = b;
            i6 = i2;
            i5 = -1;
            b3 = 2;
        }
    }

    public final boolean b(h48 h48Var, byte[] bArr, int i) {
        int min = Math.min(h48Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            h48Var.O(min);
        } else {
            h48Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        if (i2 == i) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        af1 af1Var = this.b;
        af1Var.l(0);
        int f = af1Var.f(24);
        if (f != 1) {
            qp8.q(f, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        af1Var.n(8);
        int f2 = af1Var.f(16);
        af1Var.n(5);
        this.k = af1Var.e();
        af1Var.n(2);
        this.f = af1Var.e();
        this.g = af1Var.e();
        af1Var.n(6);
        int f3 = af1Var.f(8);
        this.i = f3;
        if (f2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (f2 - 3) - f3;
        this.j = i;
        if (i < 0) {
            log.g("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }

    @Override
    public final void d() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.d();
    }

    @Override
    public final void e(yze yzeVar, y94 y94Var, mdf mdfVar) {
        this.e = yzeVar;
        this.a.h(y94Var, mdfVar);
    }
}
