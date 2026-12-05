package defpackage;
public final class ld8 implements zdc {
    public final fx3 a;
    public final af1 b = new af1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public h0c e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public ld8(fx3 fx3Var) {
        this.a = fx3Var;
    }

    @Override
    public final void a(int i, l48 l48Var) {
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
        fx3 fx3Var = this.a;
        if (i4 != 0) {
            byte b5 = this.c;
            if (b5 != 0 && b5 != 1) {
                if (b5 != 2) {
                    if (b5 == 3) {
                        if (this.j != -1) {
                            qnd.f("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                        }
                        fx3Var.e();
                    } else {
                        xob.b();
                        return;
                    }
                } else {
                    qnd.f("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            if (l48Var.c == 0) {
                fx3Var.f();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i7 = i;
        while (l48Var.a() > 0) {
            byte b6 = this.c;
            if (b6 != 0) {
                af1 af1Var = this.b;
                if (b6 != 1) {
                    if (b6 != b3) {
                        if (b6 == b4) {
                            int a = l48Var.a();
                            int i8 = this.j;
                            if (i8 == i5) {
                                i3 = i6;
                            } else {
                                i3 = a - i8;
                            }
                            if (i3 > 0) {
                                a -= i3;
                                l48Var.M(l48Var.b + a);
                            }
                            fx3Var.b(l48Var);
                            int i9 = this.j;
                            if (i9 != i5) {
                                int i10 = i9 - a;
                                this.j = i10;
                                if (i10 == 0) {
                                    fx3Var.e();
                                    this.c = (byte) 1;
                                    this.d = i6;
                                }
                            }
                            i2 = i6;
                            b = b4;
                        } else {
                            xob.b();
                            return;
                        }
                    } else {
                        if (b(l48Var, af1Var.b, Math.min(10, this.i)) && b(l48Var, null, this.i)) {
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
                            fx3Var.g(i7, j);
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
                    if (b(l48Var, af1Var.b, 9)) {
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
                l48Var.O(l48Var.a());
            }
            b4 = b;
            i6 = i2;
            i5 = -1;
            b3 = 2;
        }
    }

    public final boolean b(l48 l48Var, byte[] bArr, int i) {
        int min = Math.min(l48Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            l48Var.O(min);
        } else {
            l48Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        if (i2 == i) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(h0c h0cVar, ga4 ga4Var, ydc ydcVar) {
        this.e = h0cVar;
        this.a.h(ga4Var, ydcVar);
    }

    @Override
    public final void d() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.d();
    }

    public final boolean e() {
        af1 af1Var = this.b;
        af1Var.l(0);
        int f = af1Var.f(24);
        if (f != 1) {
            a10.p(f, "Unexpected start code prefix: ", "PesReader");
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
            qnd.f("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }
}
