package defpackage;
public final class sd8 implements fec {
    public final jx3 a;
    public final ef1 b = new ef1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public o0c e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public sd8(jx3 jx3Var) {
        this.a = jx3Var;
    }

    @Override
    public final void a(int i, r48 r48Var) {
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
        jx3 jx3Var = this.a;
        if (i4 != 0) {
            byte b5 = this.c;
            if (b5 != 0 && b5 != 1) {
                if (b5 != 2) {
                    if (b5 == 3) {
                        if (this.j != -1) {
                            vnd.f("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                        }
                        jx3Var.e();
                    } else {
                        fpb.b();
                        return;
                    }
                } else {
                    vnd.f("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            if (r48Var.c == 0) {
                jx3Var.f();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i7 = i;
        while (r48Var.a() > 0) {
            byte b6 = this.c;
            if (b6 != 0) {
                ef1 ef1Var = this.b;
                if (b6 != 1) {
                    if (b6 != b3) {
                        if (b6 == b4) {
                            int a = r48Var.a();
                            int i8 = this.j;
                            if (i8 == i5) {
                                i3 = i6;
                            } else {
                                i3 = a - i8;
                            }
                            if (i3 > 0) {
                                a -= i3;
                                r48Var.M(r48Var.b + a);
                            }
                            jx3Var.b(r48Var);
                            int i9 = this.j;
                            if (i9 != i5) {
                                int i10 = i9 - a;
                                this.j = i10;
                                if (i10 == 0) {
                                    jx3Var.e();
                                    this.c = (byte) 1;
                                    this.d = i6;
                                }
                            }
                            i2 = i6;
                            b = b4;
                        } else {
                            fpb.b();
                            return;
                        }
                    } else {
                        if (b(r48Var, ef1Var.b, Math.min(10, this.i)) && b(r48Var, null, this.i)) {
                            ef1Var.l(i6);
                            int i11 = 4;
                            if (this.f) {
                                ef1Var.n(4);
                                ef1Var.n(1);
                                ef1Var.n(1);
                                long f = (ef1Var.f(b4) << 30) | (ef1Var.f(15) << 15) | ef1Var.f(15);
                                ef1Var.n(1);
                                if (!this.h && this.g) {
                                    ef1Var.n(4);
                                    ef1Var.n(1);
                                    ef1Var.n(1);
                                    ef1Var.n(1);
                                    this.e.b((ef1Var.f(b4) << 30) | (ef1Var.f(15) << 15) | ef1Var.f(15));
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
                            jx3Var.g(i7, j);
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
                    if (b(r48Var, ef1Var.b, 9)) {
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
                r48Var.O(r48Var.a());
            }
            b4 = b;
            i6 = i2;
            i5 = -1;
            b3 = 2;
        }
    }

    public final boolean b(r48 r48Var, byte[] bArr, int i) {
        int min = Math.min(r48Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            r48Var.O(min);
        } else {
            r48Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        if (i2 == i) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(o0c o0cVar, ka4 ka4Var, eec eecVar) {
        this.e = o0cVar;
        this.a.h(ka4Var, eecVar);
    }

    @Override
    public final void d() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.d();
    }

    public final boolean e() {
        ef1 ef1Var = this.b;
        ef1Var.l(0);
        int f = ef1Var.f(24);
        if (f != 1) {
            f10.p(f, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        ef1Var.n(8);
        int f2 = ef1Var.f(16);
        ef1Var.n(5);
        this.k = ef1Var.e();
        ef1Var.n(2);
        this.f = ef1Var.e();
        this.g = ef1Var.e();
        ef1Var.n(6);
        int f3 = ef1Var.f(8);
        this.i = f3;
        if (f2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (f2 - 3) - f3;
        this.j = i;
        if (i < 0) {
            vnd.f("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }
}
