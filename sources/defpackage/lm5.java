package defpackage;

import java.util.List;
public final class lm5 implements xb4 {
    public zb4 b;
    public td3 c;
    public ui2 d;
    public pp7 e;
    public int g;
    public long h;
    public int i;
    public final r88 a = new r88(16);
    public long j = -1;
    public byte f = 0;

    @Override
    public final int b(yb4 yb4Var, p31 p31Var) {
        while (true) {
            byte b = this.f;
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b == 4) {
                                return -1;
                            }
                            rfe.a();
                            return 0;
                        }
                        if (this.d == null || yb4Var != this.c) {
                            td3 td3Var = (td3) yb4Var;
                            this.c = td3Var;
                            this.d = new ui2(td3Var, this.j);
                        }
                        pp7 pp7Var = this.e;
                        pp7Var.getClass();
                        int b2 = pp7Var.b(this.d, p31Var);
                        if (b2 == 1) {
                            p31Var.a += this.j;
                        }
                        return b2;
                    }
                    if (this.e == null) {
                        this.e = new pp7(dpb.E, 8);
                    }
                    ui2 ui2Var = new ui2((td3) yb4Var, this.j);
                    this.d = ui2Var;
                    if (this.e.c(ui2Var)) {
                        pp7 pp7Var2 = this.e;
                        long j = this.j;
                        zb4 zb4Var = this.b;
                        zb4Var.getClass();
                        pp7Var2.f(new ui2(j, zb4Var, (byte) 10));
                        this.f = (byte) 3;
                    } else {
                        zb4 zb4Var2 = this.b;
                        zb4Var2.getClass();
                        zb4Var2.z0();
                        this.b.h1(new pe0(-9223372036854775807L));
                        this.f = (byte) 4;
                    }
                } else {
                    ((td3) yb4Var).h((int) (this.h - this.i), false);
                    this.i = 0;
                    this.f = (byte) 0;
                }
            } else {
                int i = this.i;
                r88 r88Var = this.a;
                if (i == 0) {
                    if (!((td3) yb4Var).g(r88Var.a, 0, 8, true)) {
                        zb4 zb4Var3 = this.b;
                        zb4Var3.getClass();
                        zb4Var3.z0();
                        this.b.h1(new pe0(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    r88Var.N(0);
                    this.h = r88Var.C();
                    this.g = r88Var.m();
                }
                long j2 = this.h;
                if (j2 == 1) {
                    ((td3) yb4Var).g(r88Var.a, 8, 8, false);
                    this.i += 8;
                    j2 = r88Var.G();
                    this.h = j2;
                }
                if (this.g == 1836086884) {
                    long j3 = ((td3) yb4Var).d;
                    this.j = j3;
                    long j4 = this.i;
                    ep7 ep7Var = new ep7(0L, j3 - j4, -9223372036854775807L, j3, j2 - j4);
                    zb4 zb4Var4 = this.b;
                    zb4Var4.getClass();
                    e0f Z0 = zb4Var4.Z0(1024, 4);
                    dt4 dt4Var = new dt4();
                    dt4Var.r = xn7.n("image/heic");
                    dt4Var.l = new on7(ep7Var);
                    mob.u(dt4Var, Z0);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            }
        }
    }

    @Override
    public final boolean c(yb4 yb4Var) {
        return wqh.a((td3) yb4Var, true);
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
            pp7 pp7Var = this.e;
            pp7Var.getClass();
            pp7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override
    public final void f(zb4 zb4Var) {
        this.b = zb4Var;
    }

    @Override
    public final void release() {
        pp7 pp7Var = this.e;
        if (pp7Var != null) {
            pp7Var.getClass();
            this.e = null;
        }
    }

    @Override
    public final xb4 a() {
        return this;
    }
}
