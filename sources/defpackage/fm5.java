package defpackage;

import java.util.List;
public final class fm5 implements bb4 {
    public db4 b;
    public yd3 c;
    public jj2 d;
    public lo7 e;
    public int g;
    public long h;
    public int i;
    public final s68 a = new s68(16);
    public long j = -1;
    public byte f = 0;

    @Override
    public final int b(cb4 cb4Var, e31 e31Var) {
        while (true) {
            byte b = this.f;
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b == 4) {
                                return -1;
                            }
                            prb.a();
                            return 0;
                        }
                        if (this.d == null || cb4Var != this.c) {
                            yd3 yd3Var = (yd3) cb4Var;
                            this.c = yd3Var;
                            this.d = new jj2(yd3Var, this.j);
                        }
                        lo7 lo7Var = this.e;
                        lo7Var.getClass();
                        int b2 = lo7Var.b(this.d, e31Var);
                        if (b2 == 1) {
                            e31Var.a += this.j;
                        }
                        return b2;
                    }
                    if (this.e == null) {
                        this.e = new lo7(rob.B, 8);
                    }
                    jj2 jj2Var = new jj2((yd3) cb4Var, this.j);
                    this.d = jj2Var;
                    if (this.e.c(jj2Var)) {
                        lo7 lo7Var2 = this.e;
                        long j = this.j;
                        db4 db4Var = this.b;
                        db4Var.getClass();
                        lo7Var2.f(new jj2(j, db4Var, (byte) 9));
                        this.f = (byte) 3;
                    } else {
                        db4 db4Var2 = this.b;
                        db4Var2.getClass();
                        db4Var2.C();
                        this.b.w0(new zd0(-9223372036854775807L));
                        this.f = (byte) 4;
                    }
                } else {
                    ((yd3) cb4Var).l((int) (this.h - this.i), false);
                    this.i = 0;
                    this.f = (byte) 0;
                }
            } else {
                int i = this.i;
                s68 s68Var = this.a;
                if (i == 0) {
                    if (!((yd3) cb4Var).d(s68Var.a, 0, 8, true)) {
                        db4 db4Var3 = this.b;
                        db4Var3.getClass();
                        db4Var3.C();
                        this.b.w0(new zd0(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    s68Var.N(0);
                    this.h = s68Var.C();
                    this.g = s68Var.m();
                }
                long j2 = this.h;
                if (j2 == 1) {
                    ((yd3) cb4Var).d(s68Var.a, 8, 8, false);
                    this.i += 8;
                    j2 = s68Var.G();
                    this.h = j2;
                }
                if (this.g == 1836086884) {
                    long j3 = ((yd3) cb4Var).d;
                    this.j = j3;
                    long j4 = this.i;
                    ao7 ao7Var = new ao7(0L, j3 - j4, -9223372036854775807L, j3, j2 - j4);
                    db4 db4Var4 = this.b;
                    db4Var4.getClass();
                    dcc m0 = db4Var4.m0(1024, 4);
                    gs4 gs4Var = new gs4();
                    gs4Var.r = tm7.n("image/heic");
                    gs4Var.l = new km7(ao7Var);
                    j4c.v(gs4Var, m0);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            }
        }
    }

    @Override
    public final boolean c(cb4 cb4Var) {
        return pze.a((yd3) cb4Var, true);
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
            lo7 lo7Var = this.e;
            lo7Var.getClass();
            lo7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override
    public final void f(db4 db4Var) {
        this.b = db4Var;
    }

    @Override
    public final void release() {
        lo7 lo7Var = this.e;
        if (lo7Var != null) {
            lo7Var.getClass();
            this.e = null;
        }
    }

    @Override
    public final bb4 a() {
        return this;
    }
}
