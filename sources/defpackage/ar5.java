package defpackage;

import java.util.List;
public final class ar5 implements pe4 {
    public re4 b;
    public tf3 c;
    public mk2 d;
    public fu7 e;
    public int g;
    public long h;
    public int i;
    public final jd8 a = new jd8(16);
    public long j = -1;
    public byte f = 0;

    @Override
    public final int b(qe4 qe4Var, w31 w31Var) {
        while (true) {
            byte b = this.f;
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b == 4) {
                                return -1;
                            }
                            wzb.a();
                            return 0;
                        }
                        if (this.d == null || qe4Var != this.c) {
                            tf3 tf3Var = (tf3) qe4Var;
                            this.c = tf3Var;
                            this.d = new mk2(tf3Var, this.j);
                        }
                        fu7 fu7Var = this.e;
                        fu7Var.getClass();
                        int b2 = fu7Var.b(this.d, w31Var);
                        if (b2 == 1) {
                            w31Var.a += this.j;
                        }
                        return b2;
                    }
                    if (this.e == null) {
                        this.e = new fu7(wwb.E, 8);
                    }
                    mk2 mk2Var = new mk2((tf3) qe4Var, this.j);
                    this.d = mk2Var;
                    if (this.e.c(mk2Var)) {
                        fu7 fu7Var2 = this.e;
                        long j = this.j;
                        re4 re4Var = this.b;
                        re4Var.getClass();
                        fu7Var2.f(new mk2(j, re4Var, (byte) 10));
                        this.f = (byte) 3;
                    } else {
                        re4 re4Var2 = this.b;
                        re4Var2.getClass();
                        re4Var2.E0();
                        this.b.S1(new ke0(-9223372036854775807L));
                        this.f = (byte) 4;
                    }
                } else {
                    ((tf3) qe4Var).h((int) (this.h - this.i), false);
                    this.i = 0;
                    this.f = (byte) 0;
                }
            } else {
                int i = this.i;
                jd8 jd8Var = this.a;
                if (i == 0) {
                    if (!((tf3) qe4Var).f(jd8Var.a, 0, 8, true)) {
                        re4 re4Var3 = this.b;
                        re4Var3.getClass();
                        re4Var3.E0();
                        this.b.S1(new ke0(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    jd8Var.N(0);
                    this.h = jd8Var.C();
                    this.g = jd8Var.m();
                }
                long j2 = this.h;
                if (j2 == 1) {
                    ((tf3) qe4Var).f(jd8Var.a, 8, 8, false);
                    this.i += 8;
                    j2 = jd8Var.G();
                    this.h = j2;
                }
                if (this.g == 1836086884) {
                    long j3 = ((tf3) qe4Var).d;
                    this.j = j3;
                    long j4 = this.i;
                    ut7 ut7Var = new ut7(0L, j3 - j4, -9223372036854775807L, j3, j2 - j4);
                    re4 re4Var4 = this.b;
                    re4Var4.getClass();
                    rkc I1 = re4Var4.I1(1024, 4);
                    dw4 dw4Var = new dw4();
                    dw4Var.r = ns7.n("image/heic");
                    dw4Var.l = new es7(ut7Var);
                    cyb.t(dw4Var, I1);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            }
        }
    }

    @Override
    public final boolean c(qe4 qe4Var) {
        return haf.a((tf3) qe4Var, true);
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
            fu7 fu7Var = this.e;
            fu7Var.getClass();
            fu7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override
    public final void f(re4 re4Var) {
        this.b = re4Var;
    }

    @Override
    public final void release() {
        fu7 fu7Var = this.e;
        if (fu7Var != null) {
            fu7Var.getClass();
            this.e = null;
        }
    }

    @Override
    public final pe4 a() {
        return this;
    }
}
