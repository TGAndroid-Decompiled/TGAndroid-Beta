package defpackage;

import java.util.List;
public final class hs5 implements tf4 {
    public vf4 b;
    public xg3 c;
    public pl2 d;
    public rv7 e;
    public int g;
    public long h;
    public int i;
    public final ye8 a = new ye8(16);
    public long j = -1;
    public byte f = 0;

    @Override
    public final int b(uf4 uf4Var, w41 w41Var) {
        while (true) {
            byte b = this.f;
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b == 4) {
                                return -1;
                            }
                            w5c.e();
                            return 0;
                        }
                        if (this.d == null || uf4Var != this.c) {
                            xg3 xg3Var = (xg3) uf4Var;
                            this.c = xg3Var;
                            this.d = new pl2(xg3Var, this.j);
                        }
                        rv7 rv7Var = this.e;
                        rv7Var.getClass();
                        int b2 = rv7Var.b(this.d, w41Var);
                        if (b2 == 1) {
                            w41Var.a += this.j;
                        }
                        return b2;
                    }
                    if (this.e == null) {
                        this.e = new rv7(yyb.E, 8);
                    }
                    pl2 pl2Var = new pl2((xg3) uf4Var, this.j);
                    this.d = pl2Var;
                    if (this.e.c(pl2Var)) {
                        rv7 rv7Var2 = this.e;
                        long j = this.j;
                        vf4 vf4Var = this.b;
                        vf4Var.getClass();
                        rv7Var2.f(new pl2(j, vf4Var, (byte) 10));
                        this.f = (byte) 3;
                    } else {
                        vf4 vf4Var2 = this.b;
                        vf4Var2.getClass();
                        vf4Var2.a0();
                        this.b.A1(new kf0(-9223372036854775807L));
                        this.f = (byte) 4;
                    }
                } else {
                    ((xg3) uf4Var).i((int) (this.h - this.i), false);
                    this.i = 0;
                    this.f = (byte) 0;
                }
            } else {
                int i = this.i;
                ye8 ye8Var = this.a;
                if (i == 0) {
                    if (!((xg3) uf4Var).f(ye8Var.a, 0, 8, true)) {
                        vf4 vf4Var3 = this.b;
                        vf4Var3.getClass();
                        vf4Var3.a0();
                        this.b.A1(new kf0(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    ye8Var.N(0);
                    this.h = ye8Var.C();
                    this.g = ye8Var.m();
                }
                long j2 = this.h;
                if (j2 == 1) {
                    ((xg3) uf4Var).f(ye8Var.a, 8, 8, false);
                    this.i += 8;
                    j2 = ye8Var.G();
                    this.h = j2;
                }
                if (this.g == 1836086884) {
                    long j3 = ((xg3) uf4Var).d;
                    this.j = j3;
                    long j4 = this.i;
                    gv7 gv7Var = new gv7(0L, j3 - j4, -9223372036854775807L, j3, j2 - j4);
                    vf4 vf4Var4 = this.b;
                    vf4Var4.getClass();
                    vmc n1 = vf4Var4.n1(1024, 4);
                    hx4 hx4Var = new hx4();
                    hx4Var.r = zt7.n("image/heic");
                    hx4Var.l = new qt7(gv7Var);
                    xyb.t(hx4Var, n1);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            }
        }
    }

    @Override
    public final boolean c(uf4 uf4Var) {
        return ucf.a((xg3) uf4Var, true);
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
            rv7 rv7Var = this.e;
            rv7Var.getClass();
            rv7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override
    public final void f(vf4 vf4Var) {
        this.b = vf4Var;
    }

    @Override
    public final void release() {
        rv7 rv7Var = this.e;
        if (rv7Var != null) {
            rv7Var.getClass();
            this.e = null;
        }
    }

    @Override
    public final tf4 a() {
        return this;
    }
}
