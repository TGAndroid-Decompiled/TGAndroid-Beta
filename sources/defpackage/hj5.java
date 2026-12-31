package defpackage;

import java.util.List;
public final class hj5 implements w94 {
    public y94 b;
    public ec3 c;
    public hh2 d;
    public jl7 e;
    public int g;
    public long h;
    public int i;
    public final h48 a = new h48(16);
    public long j = -1;
    public byte f = 0;

    @Override
    public final int b(x94 x94Var, d31 d31Var) {
        while (true) {
            byte b = this.f;
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b == 4) {
                                return -1;
                            }
                            une.a();
                            return 0;
                        }
                        if (this.d == null || x94Var != this.c) {
                            ec3 ec3Var = (ec3) x94Var;
                            this.c = ec3Var;
                            this.d = new hh2(ec3Var, this.j);
                        }
                        jl7 jl7Var = this.e;
                        jl7Var.getClass();
                        int b2 = jl7Var.b(this.d, d31Var);
                        if (b2 == 1) {
                            d31Var.a += this.j;
                        }
                        return b2;
                    }
                    if (this.e == null) {
                        this.e = new jl7(shb.E, 8);
                    }
                    hh2 hh2Var = new hh2((ec3) x94Var, this.j);
                    this.d = hh2Var;
                    if (this.e.c(hh2Var)) {
                        jl7 jl7Var2 = this.e;
                        long j = this.j;
                        y94 y94Var = this.b;
                        y94Var.getClass();
                        jl7Var2.f(new hh2(j, y94Var, (byte) 10));
                        this.f = (byte) 3;
                    } else {
                        y94 y94Var2 = this.b;
                        y94Var2.getClass();
                        y94Var2.O0();
                        this.b.S1(new ke0(-9223372036854775807L));
                        this.f = (byte) 4;
                    }
                } else {
                    ((ec3) x94Var).j((int) (this.h - this.i), false);
                    this.i = 0;
                    this.f = (byte) 0;
                }
            } else {
                int i = this.i;
                h48 h48Var = this.a;
                if (i == 0) {
                    if (!((ec3) x94Var).e(h48Var.a, 0, 8, true)) {
                        y94 y94Var3 = this.b;
                        y94Var3.getClass();
                        y94Var3.O0();
                        this.b.S1(new ke0(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    h48Var.N(0);
                    this.h = h48Var.C();
                    this.g = h48Var.m();
                }
                long j2 = this.h;
                if (j2 == 1) {
                    ((ec3) x94Var).e(h48Var.a, 8, 8, false);
                    this.i += 8;
                    j2 = h48Var.G();
                    this.h = j2;
                }
                if (this.g == 1836086884) {
                    long j3 = ((ec3) x94Var).d;
                    this.j = j3;
                    long j4 = this.i;
                    yk7 yk7Var = new yk7(0L, j3 - j4, -9223372036854775807L, j3, j2 - j4);
                    y94 y94Var4 = this.b;
                    y94Var4.getClass();
                    m8f D1 = y94Var4.D1(1024, 4);
                    pq4 pq4Var = new pq4();
                    pq4Var.r = rj7.n("image/heic");
                    pq4Var.l = new ij7(yk7Var);
                    loa.t(pq4Var, D1);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            }
        }
    }

    @Override
    public final boolean c(x94 x94Var) {
        return wyh.a((ec3) x94Var, true);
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
            jl7 jl7Var = this.e;
            jl7Var.getClass();
            jl7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override
    public final void f(y94 y94Var) {
        this.b = y94Var;
    }

    @Override
    public final void release() {
        jl7 jl7Var = this.e;
        if (jl7Var != null) {
            jl7Var.getClass();
            this.e = null;
        }
    }

    @Override
    public final w94 a() {
        return this;
    }
}
