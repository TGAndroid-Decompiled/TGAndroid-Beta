package defpackage;
public final class mb8 implements obc {
    public final kw3 a;
    public final ne1 b = new ne1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public xxb e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public mb8(kw3 kw3Var) {
        this.a = kw3Var;
    }

    @Override
    public final void a(int i, m28 m28Var) {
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
        kw3 kw3Var = this.a;
        if (i4 != 0) {
            byte b5 = this.c;
            if (b5 != 0 && b5 != 1) {
                if (b5 != 2) {
                    if (b5 == 3) {
                        if (this.j != -1) {
                            ald.f("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                        }
                        kw3Var.e();
                    } else {
                        qmb.c();
                        return;
                    }
                } else {
                    ald.f("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            if (m28Var.c == 0) {
                kw3Var.f();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i7 = i;
        while (m28Var.a() > 0) {
            byte b6 = this.c;
            if (b6 != 0) {
                ne1 ne1Var = this.b;
                if (b6 != 1) {
                    if (b6 != b3) {
                        if (b6 == b4) {
                            int a = m28Var.a();
                            int i8 = this.j;
                            if (i8 == i5) {
                                i3 = i6;
                            } else {
                                i3 = a - i8;
                            }
                            if (i3 > 0) {
                                a -= i3;
                                m28Var.M(m28Var.b + a);
                            }
                            kw3Var.b(m28Var);
                            int i9 = this.j;
                            if (i9 != i5) {
                                int i10 = i9 - a;
                                this.j = i10;
                                if (i10 == 0) {
                                    kw3Var.e();
                                    this.c = (byte) 1;
                                    this.d = i6;
                                }
                            }
                            i2 = i6;
                            b = b4;
                        } else {
                            qmb.c();
                            return;
                        }
                    } else {
                        if (b(m28Var, ne1Var.b, Math.min(10, this.i)) && b(m28Var, null, this.i)) {
                            ne1Var.l(i6);
                            int i11 = 4;
                            if (this.f) {
                                ne1Var.n(4);
                                ne1Var.n(1);
                                ne1Var.n(1);
                                long f = (ne1Var.f(b4) << 30) | (ne1Var.f(15) << 15) | ne1Var.f(15);
                                ne1Var.n(1);
                                if (!this.h && this.g) {
                                    ne1Var.n(4);
                                    ne1Var.n(1);
                                    ne1Var.n(1);
                                    ne1Var.n(1);
                                    this.e.b((ne1Var.f(b4) << 30) | (ne1Var.f(15) << 15) | ne1Var.f(15));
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
                            kw3Var.g(i7, j);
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
                    if (b(m28Var, ne1Var.b, 9)) {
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
                m28Var.O(m28Var.a());
            }
            b4 = b;
            i6 = i2;
            i5 = -1;
            b3 = 2;
        }
    }

    public final boolean b(m28 m28Var, byte[] bArr, int i) {
        int min = Math.min(m28Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            m28Var.O(min);
        } else {
            m28Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        if (i2 == i) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(xxb xxbVar, n94 n94Var, nbc nbcVar) {
        this.e = xxbVar;
        this.a.h(n94Var, nbcVar);
    }

    @Override
    public final void d() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.d();
    }

    public final boolean e() {
        ne1 ne1Var = this.b;
        ne1Var.l(0);
        int f = ne1Var.f(24);
        if (f != 1) {
            m00.p(f, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        ne1Var.n(8);
        int f2 = ne1Var.f(16);
        ne1Var.n(5);
        this.k = ne1Var.e();
        ne1Var.n(2);
        this.f = ne1Var.e();
        this.g = ne1Var.e();
        ne1Var.n(6);
        int f3 = ne1Var.f(8);
        this.i = f3;
        if (f2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (f2 - 3) - f3;
        this.j = i;
        if (i < 0) {
            ald.f("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }
}
