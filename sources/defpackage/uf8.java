package defpackage;
public final class uf8 implements wgc {
    public final cy3 a;
    public final nf1 b = new nf1(10, new byte[10]);
    public byte c = 0;
    public int d;
    public e3c e;
    public boolean f;
    public boolean g;
    public boolean h;
    public int i;
    public int j;
    public boolean k;

    public uf8(cy3 cy3Var) {
        this.a = cy3Var;
    }

    @Override
    public final void a(int i, t68 t68Var) {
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
        cy3 cy3Var = this.a;
        if (i4 != 0) {
            byte b5 = this.c;
            if (b5 != 0 && b5 != 1) {
                if (b5 != 2) {
                    if (b5 == 3) {
                        if (this.j != -1) {
                            lqd.f("PesReader", "Unexpected start indicator: expected " + this.j + " more bytes");
                        }
                        cy3Var.e();
                    } else {
                        trb.a();
                        return;
                    }
                } else {
                    lqd.f("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            if (t68Var.c == 0) {
                cy3Var.f();
            }
            this.c = (byte) 1;
            this.d = 0;
        }
        int i7 = i;
        while (t68Var.a() > 0) {
            byte b6 = this.c;
            if (b6 != 0) {
                nf1 nf1Var = this.b;
                if (b6 != 1) {
                    if (b6 != b3) {
                        if (b6 == b4) {
                            int a = t68Var.a();
                            int i8 = this.j;
                            if (i8 == i5) {
                                i3 = i6;
                            } else {
                                i3 = a - i8;
                            }
                            if (i3 > 0) {
                                a -= i3;
                                t68Var.M(t68Var.b + a);
                            }
                            cy3Var.b(t68Var);
                            int i9 = this.j;
                            if (i9 != i5) {
                                int i10 = i9 - a;
                                this.j = i10;
                                if (i10 == 0) {
                                    cy3Var.e();
                                    this.c = (byte) 1;
                                    this.d = i6;
                                }
                            }
                            i2 = i6;
                            b = b4;
                        } else {
                            trb.a();
                            return;
                        }
                    } else {
                        if (b(t68Var, nf1Var.b, Math.min(10, this.i)) && b(t68Var, null, this.i)) {
                            nf1Var.l(i6);
                            int i11 = 4;
                            if (this.f) {
                                nf1Var.n(4);
                                nf1Var.n(1);
                                nf1Var.n(1);
                                long f = (nf1Var.f(b4) << 30) | (nf1Var.f(15) << 15) | nf1Var.f(15);
                                nf1Var.n(1);
                                if (!this.h && this.g) {
                                    nf1Var.n(4);
                                    nf1Var.n(1);
                                    nf1Var.n(1);
                                    nf1Var.n(1);
                                    this.e.b((nf1Var.f(b4) << 30) | (nf1Var.f(15) << 15) | nf1Var.f(15));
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
                            cy3Var.g(i7, j);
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
                    if (b(t68Var, nf1Var.b, 9)) {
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
                t68Var.O(t68Var.a());
            }
            b4 = b;
            i6 = i2;
            i5 = -1;
            b3 = 2;
        }
    }

    public final boolean b(t68 t68Var, byte[] bArr, int i) {
        int min = Math.min(t68Var.a(), i - this.d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            t68Var.O(min);
        } else {
            t68Var.k(this.d, min, bArr);
        }
        int i2 = this.d + min;
        this.d = i2;
        if (i2 == i) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(e3c e3cVar, eb4 eb4Var, vgc vgcVar) {
        this.e = e3cVar;
        this.a.h(eb4Var, vgcVar);
    }

    @Override
    public final void d() {
        this.c = (byte) 0;
        this.d = 0;
        this.h = false;
        this.a.d();
    }

    public final boolean e() {
        nf1 nf1Var = this.b;
        nf1Var.l(0);
        int f = nf1Var.f(24);
        if (f != 1) {
            dt8.q(f, "Unexpected start code prefix: ", "PesReader");
            this.j = -1;
            return false;
        }
        nf1Var.n(8);
        int f2 = nf1Var.f(16);
        nf1Var.n(5);
        this.k = nf1Var.e();
        nf1Var.n(2);
        this.f = nf1Var.e();
        this.g = nf1Var.e();
        nf1Var.n(6);
        int f3 = nf1Var.f(8);
        this.i = f3;
        if (f2 == 0) {
            this.j = -1;
            return true;
        }
        int i = (f2 - 3) - f3;
        this.j = i;
        if (i < 0) {
            lqd.f("PesReader", "Found negative packet payload size: " + this.j);
            this.j = -1;
        }
        return true;
    }
}
