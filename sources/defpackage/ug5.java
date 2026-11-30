package defpackage;

import java.util.List;
public final class ug5 implements n84 {
    public p84 b;
    public lb3 c;
    public hh2 d;
    public ij7 e;
    public int g;
    public long h;
    public int i;
    public final b08 a = new b08(16);
    public long j = -1;
    public byte f = 0;

    @Override
    public final int b(o84 o84Var, w11 w11Var) {
        while (true) {
            byte b = this.f;
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b == 4) {
                                return -1;
                            }
                            wtb.g();
                            return 0;
                        }
                        if (this.d == null || o84Var != this.c) {
                            lb3 lb3Var = (lb3) o84Var;
                            this.c = lb3Var;
                            this.d = new hh2(lb3Var, this.j);
                        }
                        ij7 ij7Var = this.e;
                        ij7Var.getClass();
                        int b2 = ij7Var.b(this.d, w11Var);
                        if (b2 == 1) {
                            w11Var.a += this.j;
                        }
                        return b2;
                    }
                    if (this.e == null) {
                        this.e = new ij7(ghb.B, 8);
                    }
                    hh2 hh2Var = new hh2((lb3) o84Var, this.j);
                    this.d = hh2Var;
                    if (this.e.c(hh2Var)) {
                        ij7 ij7Var2 = this.e;
                        long j = this.j;
                        p84 p84Var = this.b;
                        p84Var.getClass();
                        ij7Var2.f(new hh2(j, p84Var, (byte) 8));
                        this.f = (byte) 3;
                    } else {
                        p84 p84Var2 = this.b;
                        p84Var2.getClass();
                        p84Var2.D();
                        this.b.m0(new qc0(-9223372036854775807L));
                        this.f = (byte) 4;
                    }
                } else {
                    ((lb3) o84Var).m((int) (this.h - this.i), false);
                    this.i = 0;
                    this.f = (byte) 0;
                }
            } else {
                int i = this.i;
                b08 b08Var = this.a;
                if (i == 0) {
                    if (!((lb3) o84Var).c(b08Var.a, 0, 8, true)) {
                        p84 p84Var3 = this.b;
                        p84Var3.getClass();
                        p84Var3.D();
                        this.b.m0(new qc0(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    b08Var.N(0);
                    this.h = b08Var.C();
                    this.g = b08Var.m();
                }
                long j2 = this.h;
                if (j2 == 1) {
                    ((lb3) o84Var).c(b08Var.a, 8, 8, false);
                    this.i += 8;
                    j2 = b08Var.G();
                    this.h = j2;
                }
                if (this.g == 1836086884) {
                    long j3 = ((lb3) o84Var).d;
                    this.j = j3;
                    long j4 = this.i;
                    xi7 xi7Var = new xi7(0L, j3 - j4, -9223372036854775807L, j3, j2 - j4);
                    p84 p84Var4 = this.b;
                    p84Var4.getClass();
                    o4c e0 = p84Var4.e0(1024, 4);
                    hp4 hp4Var = new hp4();
                    hp4Var.r = lh7.n("image/heic");
                    hp4Var.l = new ch7(xi7Var);
                    mqb.v(hp4Var, e0);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            }
        }
    }

    @Override
    public final boolean c(o84 o84Var) {
        return yqe.a((lb3) o84Var, true);
    }

    @Override
    public final void d(long j, long j2) {
        if (j == 0) {
            this.f = (byte) 0;
            this.i = 0;
            this.j = -1L;
            if (this.e != null) {
                this.e = null;
            }
        } else if (this.f == 3) {
            ij7 ij7Var = this.e;
            ij7Var.getClass();
            ij7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override
    public final void f(p84 p84Var) {
        this.b = p84Var;
    }

    @Override
    public final void release() {
        ij7 ij7Var = this.e;
        if (ij7Var != null) {
            ij7Var.getClass();
            this.e = null;
        }
    }

    @Override
    public final n84 a() {
        return this;
    }
}
