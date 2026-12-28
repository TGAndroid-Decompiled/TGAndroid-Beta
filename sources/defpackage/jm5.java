package defpackage;

import java.util.List;
public final class jm5 implements wb4 {
    public yb4 b;
    public sd3 c;
    public ti2 d;
    public ko7 e;
    public int g;
    public long h;
    public int i;
    public final z68 a = new z68(16);
    public long j = -1;
    public byte f = 0;

    @Override
    public final int b(xb4 xb4Var, o31 o31Var) {
        while (true) {
            byte b = this.f;
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b == 4) {
                                return -1;
                            }
                            vce.a();
                            return 0;
                        }
                        if (this.d == null || xb4Var != this.c) {
                            sd3 sd3Var = (sd3) xb4Var;
                            this.c = sd3Var;
                            this.d = new ti2(sd3Var, this.j);
                        }
                        ko7 ko7Var = this.e;
                        ko7Var.getClass();
                        int b2 = ko7Var.b(this.d, o31Var);
                        if (b2 == 1) {
                            o31Var.a += this.j;
                        }
                        return b2;
                    }
                    if (this.e == null) {
                        this.e = new ko7(vmb.E, 8);
                    }
                    ti2 ti2Var = new ti2((sd3) xb4Var, this.j);
                    this.d = ti2Var;
                    if (this.e.c(ti2Var)) {
                        ko7 ko7Var2 = this.e;
                        long j = this.j;
                        yb4 yb4Var = this.b;
                        yb4Var.getClass();
                        ko7Var2.f(new ti2(j, yb4Var, (byte) 10));
                        this.f = (byte) 3;
                    } else {
                        yb4 yb4Var2 = this.b;
                        yb4Var2.getClass();
                        yb4Var2.n0();
                        this.b.Z0(new pe0(-9223372036854775807L));
                        this.f = (byte) 4;
                    }
                } else {
                    ((sd3) xb4Var).h((int) (this.h - this.i), false);
                    this.i = 0;
                    this.f = (byte) 0;
                }
            } else {
                int i = this.i;
                z68 z68Var = this.a;
                if (i == 0) {
                    if (!((sd3) xb4Var).g(z68Var.a, 0, 8, true)) {
                        yb4 yb4Var3 = this.b;
                        yb4Var3.getClass();
                        yb4Var3.n0();
                        this.b.Z0(new pe0(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    z68Var.N(0);
                    this.h = z68Var.C();
                    this.g = z68Var.m();
                }
                long j2 = this.h;
                if (j2 == 1) {
                    ((sd3) xb4Var).g(z68Var.a, 8, 8, false);
                    this.i += 8;
                    j2 = z68Var.G();
                    this.h = j2;
                }
                if (this.g == 1836086884) {
                    long j3 = ((sd3) xb4Var).d;
                    this.j = j3;
                    long j4 = this.i;
                    zn7 zn7Var = new zn7(0L, j3 - j4, -9223372036854775807L, j3, j2 - j4);
                    yb4 yb4Var4 = this.b;
                    yb4Var4.getClass();
                    axe X0 = yb4Var4.X0(1024, 4);
                    ct4 ct4Var = new ct4();
                    ct4Var.r = sm7.n("image/heic");
                    ct4Var.l = new jm7(zn7Var);
                    emb.u(ct4Var, X0);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            }
        }
    }

    @Override
    public final boolean c(xb4 xb4Var) {
        return dnh.a((sd3) xb4Var, true);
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
            ko7 ko7Var = this.e;
            ko7Var.getClass();
            ko7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override
    public final void f(yb4 yb4Var) {
        this.b = yb4Var;
    }

    @Override
    public final void release() {
        ko7 ko7Var = this.e;
        if (ko7Var != null) {
            ko7Var.getClass();
            this.e = null;
        }
    }

    @Override
    public final wb4 a() {
        return this;
    }
}
