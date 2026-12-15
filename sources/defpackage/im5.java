package defpackage;

import java.util.List;
public final class im5 implements cb4 {
    public eb4 b;
    public yd3 c;
    public jj2 d;
    public oo7 e;
    public int g;
    public long h;
    public int i;
    public final v68 a = new v68(16);
    public long j = -1;
    public byte f = 0;

    @Override
    public final int b(db4 db4Var, e31 e31Var) {
        while (true) {
            byte b = this.f;
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b == 4) {
                                return -1;
                            }
                            vrb.a();
                            return 0;
                        }
                        if (this.d == null || db4Var != this.c) {
                            yd3 yd3Var = (yd3) db4Var;
                            this.c = yd3Var;
                            this.d = new jj2(yd3Var, this.j);
                        }
                        oo7 oo7Var = this.e;
                        oo7Var.getClass();
                        int b2 = oo7Var.b(this.d, e31Var);
                        if (b2 == 1) {
                            e31Var.a += this.j;
                        }
                        return b2;
                    }
                    if (this.e == null) {
                        this.e = new oo7(wob.B, 8);
                    }
                    jj2 jj2Var = new jj2((yd3) db4Var, this.j);
                    this.d = jj2Var;
                    if (this.e.c(jj2Var)) {
                        oo7 oo7Var2 = this.e;
                        long j = this.j;
                        eb4 eb4Var = this.b;
                        eb4Var.getClass();
                        oo7Var2.f(new jj2(j, eb4Var, (byte) 9));
                        this.f = (byte) 3;
                    } else {
                        eb4 eb4Var2 = this.b;
                        eb4Var2.getClass();
                        eb4Var2.C();
                        this.b.w0(new zd0(-9223372036854775807L));
                        this.f = (byte) 4;
                    }
                } else {
                    ((yd3) db4Var).l((int) (this.h - this.i), false);
                    this.i = 0;
                    this.f = (byte) 0;
                }
            } else {
                int i = this.i;
                v68 v68Var = this.a;
                if (i == 0) {
                    if (!((yd3) db4Var).d(v68Var.a, 0, 8, true)) {
                        eb4 eb4Var3 = this.b;
                        eb4Var3.getClass();
                        eb4Var3.C();
                        this.b.w0(new zd0(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    v68Var.N(0);
                    this.h = v68Var.C();
                    this.g = v68Var.m();
                }
                long j2 = this.h;
                if (j2 == 1) {
                    ((yd3) db4Var).d(v68Var.a, 8, 8, false);
                    this.i += 8;
                    j2 = v68Var.G();
                    this.h = j2;
                }
                if (this.g == 1836086884) {
                    long j3 = ((yd3) db4Var).d;
                    this.j = j3;
                    long j4 = this.i;
                    do7 do7Var = new do7(0L, j3 - j4, -9223372036854775807L, j3, j2 - j4);
                    eb4 eb4Var4 = this.b;
                    eb4Var4.getClass();
                    hcc m0 = eb4Var4.m0(1024, 4);
                    hs4 hs4Var = new hs4();
                    hs4Var.r = wm7.n("image/heic");
                    hs4Var.l = new nm7(do7Var);
                    n4c.v(hs4Var, m0);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            }
        }
    }

    @Override
    public final boolean c(db4 db4Var) {
        return tze.a((yd3) db4Var, true);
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
            oo7 oo7Var = this.e;
            oo7Var.getClass();
            oo7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        zu5 zu5Var = bv5.b;
        return li9.e;
    }

    @Override
    public final void f(eb4 eb4Var) {
        this.b = eb4Var;
    }

    @Override
    public final void release() {
        oo7 oo7Var = this.e;
        if (oo7Var != null) {
            oo7Var.getClass();
            this.e = null;
        }
    }

    @Override
    public final cb4 a() {
        return this;
    }
}
