package defpackage;

import java.util.List;
public final class qj5 implements fa4 {
    public ha4 b;
    public bd3 c;
    public oi2 d;
    public bm7 e;
    public int g;
    public long h;
    public int i;
    public final d38 a = new d38(16);
    public long j = -1;
    public byte f = 0;

    @Override
    public final int b(ga4 ga4Var, t21 t21Var) {
        while (true) {
            byte b = this.f;
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b == 4) {
                                return -1;
                            }
                            knb.c();
                            return 0;
                        }
                        if (this.d == null || ga4Var != this.c) {
                            bd3 bd3Var = (bd3) ga4Var;
                            this.c = bd3Var;
                            this.d = new oi2(bd3Var, this.j);
                        }
                        bm7 bm7Var = this.e;
                        bm7Var.getClass();
                        int b2 = bm7Var.b(this.d, t21Var);
                        if (b2 == 1) {
                            t21Var.a += this.j;
                        }
                        return b2;
                    }
                    if (this.e == null) {
                        this.e = new bm7(mkb.B, 8);
                    }
                    oi2 oi2Var = new oi2((bd3) ga4Var, this.j);
                    this.d = oi2Var;
                    if (this.e.c(oi2Var)) {
                        bm7 bm7Var2 = this.e;
                        long j = this.j;
                        ha4 ha4Var = this.b;
                        ha4Var.getClass();
                        bm7Var2.f(new oi2(j, ha4Var, (byte) 8));
                        this.f = (byte) 3;
                    } else {
                        ha4 ha4Var2 = this.b;
                        ha4Var2.getClass();
                        ha4Var2.B();
                        this.b.m0(new nd0(-9223372036854775807L));
                        this.f = (byte) 4;
                    }
                } else {
                    ((bd3) ga4Var).l((int) (this.h - this.i), false);
                    this.i = 0;
                    this.f = (byte) 0;
                }
            } else {
                int i = this.i;
                d38 d38Var = this.a;
                if (i == 0) {
                    if (!((bd3) ga4Var).c(d38Var.a, 0, 8, true)) {
                        ha4 ha4Var3 = this.b;
                        ha4Var3.getClass();
                        ha4Var3.B();
                        this.b.m0(new nd0(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    d38Var.N(0);
                    this.h = d38Var.C();
                    this.g = d38Var.m();
                }
                long j2 = this.h;
                if (j2 == 1) {
                    ((bd3) ga4Var).c(d38Var.a, 8, 8, false);
                    this.i += 8;
                    j2 = d38Var.G();
                    this.h = j2;
                }
                if (this.g == 1836086884) {
                    long j3 = ((bd3) ga4Var).d;
                    this.j = j3;
                    long j4 = this.i;
                    ql7 ql7Var = new ql7(0L, j3 - j4, -9223372036854775807L, j3, j2 - j4);
                    ha4 ha4Var4 = this.b;
                    ha4Var4.getClass();
                    v7c e0 = ha4Var4.e0(1024, 4);
                    cr4 cr4Var = new cr4();
                    cr4Var.r = jk7.n("image/heic");
                    cr4Var.l = new ak7(ql7Var);
                    utb.v(cr4Var, e0);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            }
        }
    }

    @Override
    public final boolean c(ga4 ga4Var) {
        return ave.a((bd3) ga4Var, true);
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
            bm7 bm7Var = this.e;
            bm7Var.getClass();
            bm7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        hs5 hs5Var = js5.b;
        return te9.e;
    }

    @Override
    public final void f(ha4 ha4Var) {
        this.b = ha4Var;
    }

    @Override
    public final void release() {
        bm7 bm7Var = this.e;
        if (bm7Var != null) {
            bm7Var.getClass();
            this.e = null;
        }
    }

    @Override
    public final fa4 a() {
        return this;
    }
}
