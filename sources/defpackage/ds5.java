package defpackage;

import java.util.List;
public final class ds5 implements rf4 {
    public tf4 b;
    public vg3 c;
    public nl2 d;
    public dv7 e;
    public int g;
    public long h;
    public int i;
    public final yd8 a = new yd8(16);
    public long j = -1;
    public byte f = 0;

    @Override
    public final int b(sf4 sf4Var, u41 u41Var) {
        while (true) {
            byte b = this.f;
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b == 4) {
                                return -1;
                            }
                            qac.e();
                            return 0;
                        }
                        if (this.d == null || sf4Var != this.c) {
                            vg3 vg3Var = (vg3) sf4Var;
                            this.c = vg3Var;
                            this.d = new nl2(vg3Var, this.j);
                        }
                        dv7 dv7Var = this.e;
                        dv7Var.getClass();
                        int b2 = dv7Var.b(this.d, u41Var);
                        if (b2 == 1) {
                            u41Var.a += this.j;
                        }
                        return b2;
                    }
                    if (this.e == null) {
                        this.e = new dv7(sxb.E, 8);
                    }
                    nl2 nl2Var = new nl2((vg3) sf4Var, this.j);
                    this.d = nl2Var;
                    if (this.e.c(nl2Var)) {
                        dv7 dv7Var2 = this.e;
                        long j = this.j;
                        tf4 tf4Var = this.b;
                        tf4Var.getClass();
                        dv7Var2.f(new nl2(j, tf4Var, (byte) 10));
                        this.f = (byte) 3;
                    } else {
                        tf4 tf4Var2 = this.b;
                        tf4Var2.getClass();
                        tf4Var2.Z();
                        this.b.z1(new kf0(-9223372036854775807L));
                        this.f = (byte) 4;
                    }
                } else {
                    ((vg3) sf4Var).i((int) (this.h - this.i), false);
                    this.i = 0;
                    this.f = (byte) 0;
                }
            } else {
                int i = this.i;
                yd8 yd8Var = this.a;
                if (i == 0) {
                    if (!((vg3) sf4Var).f(yd8Var.a, 0, 8, true)) {
                        tf4 tf4Var3 = this.b;
                        tf4Var3.getClass();
                        tf4Var3.Z();
                        this.b.z1(new kf0(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    yd8Var.N(0);
                    this.h = yd8Var.C();
                    this.g = yd8Var.m();
                }
                long j2 = this.h;
                if (j2 == 1) {
                    ((vg3) sf4Var).f(yd8Var.a, 8, 8, false);
                    this.i += 8;
                    j2 = yd8Var.G();
                    this.h = j2;
                }
                if (this.g == 1836086884) {
                    long j3 = ((vg3) sf4Var).d;
                    this.j = j3;
                    long j4 = this.i;
                    su7 su7Var = new su7(0L, j3 - j4, -9223372036854775807L, j3, j2 - j4);
                    tf4 tf4Var4 = this.b;
                    tf4Var4.getClass();
                    llc m1 = tf4Var4.m1(1024, 4);
                    fx4 fx4Var = new fx4();
                    fx4Var.r = lt7.n("image/heic");
                    fx4Var.l = new ct7(su7Var);
                    bxb.t(fx4Var, m1);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            }
        }
    }

    @Override
    public final boolean c(sf4 sf4Var) {
        return sbf.a((vg3) sf4Var, true);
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
            dv7 dv7Var = this.e;
            dv7Var.getClass();
            dv7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override
    public final void f(tf4 tf4Var) {
        this.b = tf4Var;
    }

    @Override
    public final void release() {
        dv7 dv7Var = this.e;
        if (dv7Var != null) {
            dv7Var.getClass();
            this.e = null;
        }
    }

    @Override
    public final rf4 a() {
        return this;
    }
}
