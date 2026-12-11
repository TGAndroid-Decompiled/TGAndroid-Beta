package defpackage;

import java.util.List;
public final class il5 implements la4 {
    public na4 b;
    public kd3 c;
    public xi2 d;
    public ln7 e;
    public int g;
    public long h;
    public int i;
    public final o58 a = new o58(16);
    public long j = -1;
    public byte f = 0;

    @Override
    public final int b(ma4 ma4Var, e31 e31Var) {
        while (true) {
            byte b = this.f;
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b == 4) {
                                return -1;
                            }
                            xpb.b();
                            return 0;
                        }
                        if (this.d == null || ma4Var != this.c) {
                            kd3 kd3Var = (kd3) ma4Var;
                            this.c = kd3Var;
                            this.d = new xi2(kd3Var, this.j);
                        }
                        ln7 ln7Var = this.e;
                        ln7Var.getClass();
                        int b2 = ln7Var.b(this.d, e31Var);
                        if (b2 == 1) {
                            e31Var.a += this.j;
                        }
                        return b2;
                    }
                    if (this.e == null) {
                        this.e = new ln7(zmb.B, 8);
                    }
                    xi2 xi2Var = new xi2((kd3) ma4Var, this.j);
                    this.d = xi2Var;
                    if (this.e.c(xi2Var)) {
                        ln7 ln7Var2 = this.e;
                        long j = this.j;
                        na4 na4Var = this.b;
                        na4Var.getClass();
                        ln7Var2.f(new xi2(j, na4Var, (byte) 8));
                        this.f = (byte) 3;
                    } else {
                        na4 na4Var2 = this.b;
                        na4Var2.getClass();
                        na4Var2.B();
                        this.b.Q0(new yd0(-9223372036854775807L));
                        this.f = (byte) 4;
                    }
                } else {
                    ((kd3) ma4Var).l((int) (this.h - this.i), false);
                    this.i = 0;
                    this.f = (byte) 0;
                }
            } else {
                int i = this.i;
                o58 o58Var = this.a;
                if (i == 0) {
                    if (!((kd3) ma4Var).c(o58Var.a, 0, 8, true)) {
                        na4 na4Var3 = this.b;
                        na4Var3.getClass();
                        na4Var3.B();
                        this.b.Q0(new yd0(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    o58Var.N(0);
                    this.h = o58Var.C();
                    this.g = o58Var.m();
                }
                long j2 = this.h;
                if (j2 == 1) {
                    ((kd3) ma4Var).c(o58Var.a, 8, 8, false);
                    this.i += 8;
                    j2 = o58Var.G();
                    this.h = j2;
                }
                if (this.g == 1836086884) {
                    long j3 = ((kd3) ma4Var).d;
                    this.j = j3;
                    long j4 = this.i;
                    an7 an7Var = new an7(0L, j3 - j4, -9223372036854775807L, j3, j2 - j4);
                    na4 na4Var4 = this.b;
                    na4Var4.getClass();
                    dac o0 = na4Var4.o0(1024, 4);
                    rr4 rr4Var = new rr4();
                    rr4Var.r = tl7.n("image/heic");
                    rr4Var.l = new kl7(an7Var);
                    gwb.v(rr4Var, o0);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            }
        }
    }

    @Override
    public final boolean c(ma4 ma4Var) {
        return jxe.a((kd3) ma4Var, true);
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
            ln7 ln7Var = this.e;
            ln7Var.getClass();
            ln7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override
    public final void f(na4 na4Var) {
        this.b = na4Var;
    }

    @Override
    public final void release() {
        ln7 ln7Var = this.e;
        if (ln7Var != null) {
            ln7Var.getClass();
            this.e = null;
        }
    }

    @Override
    public final la4 a() {
        return this;
    }
}
