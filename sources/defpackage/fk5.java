package defpackage;

import java.util.List;
public final class fk5 implements ia4 {
    public ka4 b;
    public hd3 c;
    public ti2 d;
    public sm7 e;
    public int g;
    public long h;
    public int i;
    public final r48 a = new r48(16);
    public long j = -1;
    public byte f = 0;

    @Override
    public final int b(ja4 ja4Var, z21 z21Var) {
        while (true) {
            byte b = this.f;
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b == 4) {
                                return -1;
                            }
                            fpb.b();
                            return 0;
                        }
                        if (this.d == null || ja4Var != this.c) {
                            hd3 hd3Var = (hd3) ja4Var;
                            this.c = hd3Var;
                            this.d = new ti2(hd3Var, this.j);
                        }
                        sm7 sm7Var = this.e;
                        sm7Var.getClass();
                        int b2 = sm7Var.b(this.d, z21Var);
                        if (b2 == 1) {
                            z21Var.a += this.j;
                        }
                        return b2;
                    }
                    if (this.e == null) {
                        this.e = new sm7(hmb.B, 8);
                    }
                    ti2 ti2Var = new ti2((hd3) ja4Var, this.j);
                    this.d = ti2Var;
                    if (this.e.c(ti2Var)) {
                        sm7 sm7Var2 = this.e;
                        long j = this.j;
                        ka4 ka4Var = this.b;
                        ka4Var.getClass();
                        sm7Var2.f(new ti2(j, ka4Var, (byte) 8));
                        this.f = (byte) 3;
                    } else {
                        ka4 ka4Var2 = this.b;
                        ka4Var2.getClass();
                        ka4Var2.B();
                        this.b.l0(new td0(-9223372036854775807L));
                        this.f = (byte) 4;
                    }
                } else {
                    ((hd3) ja4Var).l((int) (this.h - this.i), false);
                    this.i = 0;
                    this.f = (byte) 0;
                }
            } else {
                int i = this.i;
                r48 r48Var = this.a;
                if (i == 0) {
                    if (!((hd3) ja4Var).c(r48Var.a, 0, 8, true)) {
                        ka4 ka4Var3 = this.b;
                        ka4Var3.getClass();
                        ka4Var3.B();
                        this.b.l0(new td0(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    r48Var.N(0);
                    this.h = r48Var.C();
                    this.g = r48Var.m();
                }
                long j2 = this.h;
                if (j2 == 1) {
                    ((hd3) ja4Var).c(r48Var.a, 8, 8, false);
                    this.i += 8;
                    j2 = r48Var.G();
                    this.h = j2;
                }
                if (this.g == 1836086884) {
                    long j3 = ((hd3) ja4Var).d;
                    this.j = j3;
                    long j4 = this.i;
                    hm7 hm7Var = new hm7(0L, j3 - j4, -9223372036854775807L, j3, j2 - j4);
                    ka4 ka4Var4 = this.b;
                    ka4Var4.getClass();
                    p9c a0 = ka4Var4.a0(1024, 4);
                    nr4 nr4Var = new nr4();
                    nr4Var.r = al7.n("image/heic");
                    nr4Var.l = new rk7(hm7Var);
                    pvb.v(nr4Var, a0);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            }
        }
    }

    @Override
    public final boolean c(ja4 ja4Var) {
        return uwe.a((hd3) ja4Var, true);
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
            sm7 sm7Var = this.e;
            sm7Var.getClass();
            sm7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override
    public final void f(ka4 ka4Var) {
        this.b = ka4Var;
    }

    @Override
    public final void release() {
        sm7 sm7Var = this.e;
        if (sm7Var != null) {
            sm7Var.getClass();
            this.e = null;
        }
    }

    @Override
    public final ia4 a() {
        return this;
    }
}
