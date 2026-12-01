package defpackage;

import java.util.List;
public final class vi5 implements k94 {
    public m94 b;
    public ic3 c;
    public bi2 d;
    public ll7 e;
    public int g;
    public long h;
    public int i;
    public final n28 a = new n28(16);
    public long j = -1;
    public byte f = 0;

    @Override
    public final int b(l94 l94Var, h21 h21Var) {
        while (true) {
            byte b = this.f;
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b == 4) {
                                return -1;
                            }
                            rmb.c();
                            return 0;
                        }
                        if (this.d == null || l94Var != this.c) {
                            ic3 ic3Var = (ic3) l94Var;
                            this.c = ic3Var;
                            this.d = new bi2(ic3Var, this.j);
                        }
                        ll7 ll7Var = this.e;
                        ll7Var.getClass();
                        int b2 = ll7Var.b(this.d, h21Var);
                        if (b2 == 1) {
                            h21Var.a += this.j;
                        }
                        return b2;
                    }
                    if (this.e == null) {
                        this.e = new ll7(tjb.B, 8);
                    }
                    bi2 bi2Var = new bi2((ic3) l94Var, this.j);
                    this.d = bi2Var;
                    if (this.e.c(bi2Var)) {
                        ll7 ll7Var2 = this.e;
                        long j = this.j;
                        m94 m94Var = this.b;
                        m94Var.getClass();
                        ll7Var2.f(new bi2(j, m94Var, (byte) 8));
                        this.f = (byte) 3;
                    } else {
                        m94 m94Var2 = this.b;
                        m94Var2.getClass();
                        m94Var2.B();
                        this.b.f0(new ad0(-9223372036854775807L));
                        this.f = (byte) 4;
                    }
                } else {
                    ((ic3) l94Var).l((int) (this.h - this.i), false);
                    this.i = 0;
                    this.f = (byte) 0;
                }
            } else {
                int i = this.i;
                n28 n28Var = this.a;
                if (i == 0) {
                    if (!((ic3) l94Var).c(n28Var.a, 0, 8, true)) {
                        m94 m94Var3 = this.b;
                        m94Var3.getClass();
                        m94Var3.B();
                        this.b.f0(new ad0(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    n28Var.N(0);
                    this.h = n28Var.C();
                    this.g = n28Var.m();
                }
                long j2 = this.h;
                if (j2 == 1) {
                    ((ic3) l94Var).c(n28Var.a, 8, 8, false);
                    this.i += 8;
                    j2 = n28Var.G();
                    this.h = j2;
                }
                if (this.g == 1836086884) {
                    long j3 = ((ic3) l94Var).d;
                    this.j = j3;
                    long j4 = this.i;
                    al7 al7Var = new al7(0L, j3 - j4, -9223372036854775807L, j3, j2 - j4);
                    m94 m94Var4 = this.b;
                    m94Var4.getClass();
                    c7c c0 = m94Var4.c0(1024, 4);
                    iq4 iq4Var = new iq4();
                    iq4Var.r = pj7.n("image/heic");
                    iq4Var.l = new gj7(al7Var);
                    psb.w(iq4Var, c0);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            }
        }
    }

    @Override
    public final boolean c(l94 l94Var) {
        return cue.a((ic3) l94Var, true);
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
            ll7 ll7Var = this.e;
            ll7Var.getClass();
            ll7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override
    public final void f(m94 m94Var) {
        this.b = m94Var;
    }

    @Override
    public final void release() {
        ll7 ll7Var = this.e;
        if (ll7Var != null) {
            ll7Var.getClass();
            this.e = null;
        }
    }

    @Override
    public final k94 a() {
        return this;
    }
}
