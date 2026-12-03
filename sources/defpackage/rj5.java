package defpackage;

import java.util.List;
public final class rj5 implements fa4 {
    public ha4 b;
    public cd3 c;
    public pi2 d;
    public bm7 e;
    public int g;
    public long h;
    public int i;
    public final d38 a = new d38(16);
    public long j = -1;
    public byte f = 0;

    @Override
    public final int b(ga4 ga4Var, u21 u21Var) {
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
                            cd3 cd3Var = (cd3) ga4Var;
                            this.c = cd3Var;
                            this.d = new pi2(cd3Var, this.j);
                        }
                        bm7 bm7Var = this.e;
                        bm7Var.getClass();
                        int b2 = bm7Var.b(this.d, u21Var);
                        if (b2 == 1) {
                            u21Var.a += this.j;
                        }
                        return b2;
                    }
                    if (this.e == null) {
                        this.e = new bm7(mkb.B, 8);
                    }
                    pi2 pi2Var = new pi2((cd3) ga4Var, this.j);
                    this.d = pi2Var;
                    if (this.e.c(pi2Var)) {
                        bm7 bm7Var2 = this.e;
                        long j = this.j;
                        ha4 ha4Var = this.b;
                        ha4Var.getClass();
                        bm7Var2.f(new pi2(j, ha4Var, (byte) 8));
                        this.f = (byte) 3;
                    } else {
                        ha4 ha4Var2 = this.b;
                        ha4Var2.getClass();
                        ha4Var2.B();
                        this.b.m0(new od0(-9223372036854775807L));
                        this.f = (byte) 4;
                    }
                } else {
                    ((cd3) ga4Var).l((int) (this.h - this.i), false);
                    this.i = 0;
                    this.f = (byte) 0;
                }
            } else {
                int i = this.i;
                d38 d38Var = this.a;
                if (i == 0) {
                    if (!((cd3) ga4Var).c(d38Var.a, 0, 8, true)) {
                        ha4 ha4Var3 = this.b;
                        ha4Var3.getClass();
                        ha4Var3.B();
                        this.b.m0(new od0(-9223372036854775807L));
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
                    ((cd3) ga4Var).c(d38Var.a, 8, 8, false);
                    this.i += 8;
                    j2 = d38Var.G();
                    this.h = j2;
                }
                if (this.g == 1836086884) {
                    long j3 = ((cd3) ga4Var).d;
                    this.j = j3;
                    long j4 = this.i;
                    ql7 ql7Var = new ql7(0L, j3 - j4, -9223372036854775807L, j3, j2 - j4);
                    ha4 ha4Var4 = this.b;
                    ha4Var4.getClass();
                    v7c e0 = ha4Var4.e0(1024, 4);
                    dr4 dr4Var = new dr4();
                    dr4Var.r = jk7.n("image/heic");
                    dr4Var.l = new ak7(ql7Var);
                    zzb.v(dr4Var, e0);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            }
        }
    }

    @Override
    public final boolean c(ga4 ga4Var) {
        return zue.a((cd3) ga4Var, true);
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
        is5 is5Var = ks5.b;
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
