package defpackage;

import java.util.List;
public final class dm5 implements za4 {
    public bb4 b;
    public yd3 c;
    public jj2 d;
    public io7 e;
    public int g;
    public long h;
    public int i;
    public final p68 a = new p68(16);
    public long j = -1;
    public byte f = 0;

    @Override
    public final int b(ab4 ab4Var, e31 e31Var) {
        while (true) {
            byte b = this.f;
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b == 4) {
                                return -1;
                            }
                            irb.a();
                            return 0;
                        }
                        if (this.d == null || ab4Var != this.c) {
                            yd3 yd3Var = (yd3) ab4Var;
                            this.c = yd3Var;
                            this.d = new jj2(yd3Var, this.j);
                        }
                        io7 io7Var = this.e;
                        io7Var.getClass();
                        int b2 = io7Var.b(this.d, e31Var);
                        if (b2 == 1) {
                            e31Var.a += this.j;
                        }
                        return b2;
                    }
                    if (this.e == null) {
                        this.e = new io7(kob.B, 8);
                    }
                    jj2 jj2Var = new jj2((yd3) ab4Var, this.j);
                    this.d = jj2Var;
                    if (this.e.c(jj2Var)) {
                        io7 io7Var2 = this.e;
                        long j = this.j;
                        bb4 bb4Var = this.b;
                        bb4Var.getClass();
                        io7Var2.f(new jj2(j, bb4Var, (byte) 9));
                        this.f = (byte) 3;
                    } else {
                        bb4 bb4Var2 = this.b;
                        bb4Var2.getClass();
                        bb4Var2.C();
                        this.b.w0(new zd0(-9223372036854775807L));
                        this.f = (byte) 4;
                    }
                } else {
                    ((yd3) ab4Var).l((int) (this.h - this.i), false);
                    this.i = 0;
                    this.f = (byte) 0;
                }
            } else {
                int i = this.i;
                p68 p68Var = this.a;
                if (i == 0) {
                    if (!((yd3) ab4Var).d(p68Var.a, 0, 8, true)) {
                        bb4 bb4Var3 = this.b;
                        bb4Var3.getClass();
                        bb4Var3.C();
                        this.b.w0(new zd0(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    p68Var.N(0);
                    this.h = p68Var.C();
                    this.g = p68Var.m();
                }
                long j2 = this.h;
                if (j2 == 1) {
                    ((yd3) ab4Var).d(p68Var.a, 8, 8, false);
                    this.i += 8;
                    j2 = p68Var.G();
                    this.h = j2;
                }
                if (this.g == 1836086884) {
                    long j3 = ((yd3) ab4Var).d;
                    this.j = j3;
                    long j4 = this.i;
                    xn7 xn7Var = new xn7(0L, j3 - j4, -9223372036854775807L, j3, j2 - j4);
                    bb4 bb4Var4 = this.b;
                    bb4Var4.getClass();
                    wbc m0 = bb4Var4.m0(1024, 4);
                    es4 es4Var = new es4();
                    es4Var.r = qm7.n("image/heic");
                    es4Var.l = new hm7(xn7Var);
                    c4c.v(es4Var, m0);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            }
        }
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        return fze.a((yd3) ab4Var, true);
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
            io7 io7Var = this.e;
            io7Var.getClass();
            io7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        this.b = bb4Var;
    }

    @Override
    public final void release() {
        io7 io7Var = this.e;
        if (io7Var != null) {
            io7Var.getClass();
            this.e = null;
        }
    }

    @Override
    public final za4 a() {
        return this;
    }
}
