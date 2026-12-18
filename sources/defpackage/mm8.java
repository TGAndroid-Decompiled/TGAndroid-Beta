package defpackage;
public final class mm8 implements npc {
    public final x04 a;
    public final eg1 b = new eg1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public pbc e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public mm8(x04 x04Var) {
        this.a = x04Var;
    }

    @Override
    public final void a(int i, jd8 jd8Var) {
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
        x04 x04Var = this.a;
        if (i4 != 0) {
            byte b5 = this.c;
            if (b5 != 0 && b5 != 1) {
                if (b5 != 2) {
                    if (b5 == 3) {
                        if (this.j != -1) {
                            v0e.g("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                        }
                        x04Var.e();
                    } else {
                        wzb.a();
                        return;
                    }
                } else {
                    v0e.g("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            if (jd8Var.c == 0) {
                x04Var.f();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i7 = i;
        while (jd8Var.a() > 0) {
            byte b6 = this.c;
            if (b6 != 0) {
                eg1 eg1Var = this.b;
                if (b6 != 1) {
                    if (b6 != b3) {
                        if (b6 == b4) {
                            int a = jd8Var.a();
                            int i8 = this.j;
                            if (i8 == i5) {
                                i3 = i6;
                            } else {
                                i3 = a - i8;
                            }
                            if (i3 > 0) {
                                a -= i3;
                                jd8Var.M(jd8Var.b + a);
                            }
                            x04Var.b(jd8Var);
                            int i9 = this.j;
                            if (i9 != i5) {
                                int i10 = i9 - a;
                                this.j = i10;
                                if (i10 == 0) {
                                    x04Var.e();
                                    this.c = (byte) 1;
                                    this.d = i6;
                                }
                            }
                            i2 = i6;
                            b = b4;
                        } else {
                            wzb.a();
                            return;
                        }
                    } else {
                        if (b(jd8Var, eg1Var.b, Math.min(10, this.i)) && b(jd8Var, null, this.i)) {
                            eg1Var.l(i6);
                            int i11 = 4;
                            if (this.f) {
                                eg1Var.n(4);
                                eg1Var.n(1);
                                eg1Var.n(1);
                                long f = (eg1Var.f(b4) << 30) | (eg1Var.f(15) << 15) | eg1Var.f(15);
                                eg1Var.n(1);
                                if (!this.h && this.g) {
                                    eg1Var.n(4);
                                    eg1Var.n(1);
                                    eg1Var.n(1);
                                    eg1Var.n(1);
                                    this.e.b((eg1Var.f(b4) << 30) | (eg1Var.f(15) << 15) | eg1Var.f(15));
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
                            x04Var.g(i7, j);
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
                    if (b(jd8Var, eg1Var.b, 9)) {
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
                jd8Var.O(jd8Var.a());
            }
            b4 = b;
            i6 = i2;
            i5 = -1;
            b3 = 2;
        }
    }

    public final boolean b(jd8 jd8Var, byte[] bArr, int i) {
        int min = Math.min(jd8Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            jd8Var.O(min);
        } else {
            jd8Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        if (i2 == i) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(pbc pbcVar, re4 re4Var, mpc mpcVar) {
        this.e = pbcVar;
        this.a.h(re4Var, mpcVar);
    }

    @Override
    public final void d() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.d();
    }

    public final boolean e() {
        eg1 eg1Var = this.b;
        eg1Var.l(0);
        int f = eg1Var.f(24);
        if (f != 1) {
            wz8.q(f, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        eg1Var.n(8);
        int f2 = eg1Var.f(16);
        eg1Var.n(5);
        this.k = eg1Var.e();
        eg1Var.n(2);
        this.f = eg1Var.e();
        this.g = eg1Var.e();
        eg1Var.n(6);
        int f3 = eg1Var.f(8);
        this.i = f3;
        if (f2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (f2 - 3) - f3;
        this.j = i;
        if (i < 0) {
            v0e.g("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }
}
