package defpackage;
public final class ih8 implements h5f {
    public final zy3 a;
    public final pf1 b = new pf1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public bre e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public ih8(zy3 zy3Var) {
        this.a = zy3Var;
    }

    @Override
    public final void a(int i, r88 r88Var) {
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
        zy3 zy3Var = this.a;
        if (i4 != 0) {
            byte b5 = this.c;
            if (b5 != 0 && b5 != 1) {
                if (b5 != 2) {
                    if (b5 == 3) {
                        if (this.j != -1) {
                            tgg.g("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                        }
                        zy3Var.h();
                    } else {
                        rfe.a();
                        return;
                    }
                } else {
                    tgg.g("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            if (r88Var.c == 0) {
                zy3Var.i();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i7 = i;
        while (r88Var.a() > 0) {
            byte b6 = this.c;
            if (b6 != 0) {
                pf1 pf1Var = this.b;
                if (b6 != 1) {
                    if (b6 != b3) {
                        if (b6 == b4) {
                            int a = r88Var.a();
                            int i8 = this.j;
                            if (i8 == i5) {
                                i3 = i6;
                            } else {
                                i3 = a - i8;
                            }
                            if (i3 > 0) {
                                a -= i3;
                                r88Var.M(r88Var.b + a);
                            }
                            zy3Var.e(r88Var);
                            int i9 = this.j;
                            if (i9 != i5) {
                                int i10 = i9 - a;
                                this.j = i10;
                                if (i10 == 0) {
                                    zy3Var.h();
                                    this.c = (byte) 1;
                                    this.d = i6;
                                }
                            }
                            i2 = i6;
                            b = b4;
                        } else {
                            rfe.a();
                            return;
                        }
                    } else {
                        if (b(r88Var, pf1Var.b, Math.min(10, this.i)) && b(r88Var, null, this.i)) {
                            pf1Var.l(i6);
                            int i11 = 4;
                            if (this.f) {
                                pf1Var.n(4);
                                pf1Var.n(1);
                                pf1Var.n(1);
                                long f = (pf1Var.f(b4) << 30) | (pf1Var.f(15) << 15) | pf1Var.f(15);
                                pf1Var.n(1);
                                if (!this.h && this.g) {
                                    pf1Var.n(4);
                                    pf1Var.n(1);
                                    pf1Var.n(1);
                                    pf1Var.n(1);
                                    this.e.b((pf1Var.f(b4) << 30) | (pf1Var.f(15) << 15) | pf1Var.f(15));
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
                            zy3Var.j(i7, j);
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
                    if (b(r88Var, pf1Var.b, 9)) {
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
                r88Var.O(r88Var.a());
            }
            b4 = b;
            i6 = i2;
            i5 = -1;
            b3 = 2;
        }
    }

    public final boolean b(r88 r88Var, byte[] bArr, int i) {
        int min = Math.min(r88Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            r88Var.O(min);
        } else {
            r88Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        if (i2 == i) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        pf1 pf1Var = this.b;
        pf1Var.l(0);
        int f = pf1Var.f(24);
        if (f != 1) {
            nu8.q(f, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        pf1Var.n(8);
        int f2 = pf1Var.f(16);
        pf1Var.n(5);
        this.k = pf1Var.e();
        pf1Var.n(2);
        this.f = pf1Var.e();
        this.g = pf1Var.e();
        pf1Var.n(6);
        int f3 = pf1Var.f(8);
        this.i = f3;
        if (f2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (f2 - 3) - f3;
        this.j = i;
        if (i < 0) {
            tgg.g("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }

    @Override
    public final void f(bre breVar, zb4 zb4Var, g5f g5fVar) {
        this.e = breVar;
        this.a.k(zb4Var, g5fVar);
    }

    @Override
    public final void g() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.g();
    }
}
