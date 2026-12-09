package defpackage;

import java.util.List;
public final class jl5 implements ma4 {
    public oa4 b;
    public md3 c;
    public xi2 d;
    public yn7 e;
    public int g;
    public long h;
    public int i;
    public final z58 a = new z58(16);
    public long j = -1;
    public byte f = 0;

    @Override
    public final int b(na4 na4Var, e31 e31Var) {
        while (true) {
            byte b = this.f;
            if (b != 0) {
                if (b != 1) {
                    if (b != 2) {
                        if (b != 3) {
                            if (b == 4) {
                                return -1;
                            }
                            bqb.b();
                            return 0;
                        }
                        if (this.d == null || na4Var != this.c) {
                            md3 md3Var = (md3) na4Var;
                            this.c = md3Var;
                            this.d = new xi2(md3Var, this.j);
                        }
                        yn7 yn7Var = this.e;
                        yn7Var.getClass();
                        int b2 = yn7Var.b(this.d, e31Var);
                        if (b2 == 1) {
                            e31Var.a += this.j;
                        }
                        return b2;
                    }
                    if (this.e == null) {
                        this.e = new yn7(dnb.B, 8);
                    }
                    xi2 xi2Var = new xi2((md3) na4Var, this.j);
                    this.d = xi2Var;
                    if (this.e.c(xi2Var)) {
                        yn7 yn7Var2 = this.e;
                        long j = this.j;
                        oa4 oa4Var = this.b;
                        oa4Var.getClass();
                        yn7Var2.f(new xi2(j, oa4Var, (byte) 8));
                        this.f = (byte) 3;
                    } else {
                        oa4 oa4Var2 = this.b;
                        oa4Var2.getClass();
                        oa4Var2.A();
                        this.b.x0(new yd0(-9223372036854775807L));
                        this.f = (byte) 4;
                    }
                } else {
                    ((md3) na4Var).l((int) (this.h - this.i), false);
                    this.i = 0;
                    this.f = (byte) 0;
                }
            } else {
                int i = this.i;
                z58 z58Var = this.a;
                if (i == 0) {
                    if (!((md3) na4Var).c(z58Var.a, 0, 8, true)) {
                        oa4 oa4Var3 = this.b;
                        oa4Var3.getClass();
                        oa4Var3.A();
                        this.b.x0(new yd0(-9223372036854775807L));
                        this.f = (byte) 4;
                        return -1;
                    }
                    this.i = 8;
                    z58Var.N(0);
                    this.h = z58Var.C();
                    this.g = z58Var.m();
                }
                long j2 = this.h;
                if (j2 == 1) {
                    ((md3) na4Var).c(z58Var.a, 8, 8, false);
                    this.i += 8;
                    j2 = z58Var.G();
                    this.h = j2;
                }
                if (this.g == 1836086884) {
                    long j3 = ((md3) na4Var).d;
                    this.j = j3;
                    long j4 = this.i;
                    nn7 nn7Var = new nn7(0L, j3 - j4, -9223372036854775807L, j3, j2 - j4);
                    oa4 oa4Var4 = this.b;
                    oa4Var4.getClass();
                    jac m0 = oa4Var4.m0(1024, 4);
                    tr4 tr4Var = new tr4();
                    tr4Var.r = gm7.n("image/heic");
                    tr4Var.l = new xl7(nn7Var);
                    kwb.v(tr4Var, m0);
                    this.f = (byte) 2;
                } else {
                    this.f = (byte) 1;
                }
            }
        }
    }

    @Override
    public final boolean c(na4 na4Var) {
        return rxe.a((md3) na4Var, true);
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
            yn7 yn7Var = this.e;
            yn7Var.getClass();
            yn7Var.d(j, j2);
        }
    }

    @Override
    public final List e() {
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override
    public final void f(oa4 oa4Var) {
        this.b = oa4Var;
    }

    @Override
    public final void release() {
        yn7 yn7Var = this.e;
        if (yn7Var != null) {
            yn7Var.getClass();
            this.e = null;
        }
    }

    @Override
    public final ma4 a() {
        return this;
    }
}
