package defpackage;
public abstract class ed4 extends qj0 {
    public long N;
    public uaa O;
    public zf3 P;
    public boolean Q;
    public ix4 R;
    public ix4 S;
    public final pl2 T;
    public final mz U;
    public final bf3 V;
    public boolean W;
    public boolean X;
    public boolean Y;

    public ed4(int i, pl2 pl2Var, mz mzVar) {
        super(i);
        this.T = pl2Var;
        this.U = mzVar;
        this.V = new bf3(0, 0);
    }

    @Override
    public final void B(long j, long j2) {
        boolean z;
        boolean z2;
        boolean z3;
        try {
            if (this.W && !this.Q && S()) {
                if (this.P != null) {
                    do {
                        if (K()) {
                            z2 = L();
                        } else {
                            z2 = false;
                        }
                        zf3 zf3Var = this.P;
                        bf3 bf3Var = this.V;
                        if (!zf3Var.f(bf3Var) || !R(bf3Var)) {
                            z3 = false;
                        } else {
                            if (!T(bf3Var)) {
                                N(bf3Var);
                                this.P.h(bf3Var);
                            }
                            z3 = true;
                        }
                    } while (z2 | z3);
                } else if (K()) {
                    do {
                        bf3 b = this.O.b();
                        if (b != null) {
                            if (!this.Y) {
                                if (R(b)) {
                                    if (T(b)) {
                                        z = true;
                                        continue;
                                    } else {
                                        this.Y = true;
                                    }
                                }
                            }
                            boolean isEndOfStream = b.isEndOfStream();
                            if (this.O.g()) {
                                this.Y = false;
                                this.Q = isEndOfStream;
                                z = !isEndOfStream;
                                continue;
                            }
                        }
                        z = false;
                        continue;
                    } while (z);
                }
            }
        } catch (xe4 e) {
            this.W = false;
            this.U.a(e);
        }
    }

    @Override
    public final int G(ix4 ix4Var) {
        int i;
        if (zt7.h(ix4Var.t) == this.b) {
            i = 4;
        } else {
            i = 0;
        }
        return dg9.b(i, 0, 0, 0);
    }

    public final boolean K() {
        if (this.O != null) {
            return true;
        }
        ix4 ix4Var = this.S;
        if (ix4Var == null) {
            if (this.P != null && kqf.b(this.R.t) == 1) {
                zf3 zf3Var = this.P;
                zf3Var.g(false);
                ix4 ix4Var2 = zf3Var.j;
                if (ix4Var2 != null) {
                    ix4Var = Q(ix4Var2);
                    this.S = ix4Var;
                }
                return false;
            }
            ix4Var = Q(this.R);
            this.S = ix4Var;
        }
        uaa d = this.U.d(ix4Var);
        if (d != null) {
            this.O = d;
            return true;
        }
        return false;
    }

    public abstract boolean L();

    public abstract void M(ix4 ix4Var);

    public final boolean R(bf3 bf3Var) {
        aj4 aj4Var = this.c;
        aj4Var.k();
        int A = A(aj4Var, bf3Var, 0);
        if (A != -5) {
            if (A != -4) {
                return false;
            }
            bf3Var.c();
            if (!bf3Var.isEndOfStream()) {
                this.T.L(this.b, bf3Var.e);
                return true;
            }
            return true;
        }
        w5c.h("Format changes are not supported.");
        return false;
    }

    public final boolean S() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ed4.S():boolean");
    }

    public boolean T(bf3 bf3Var) {
        if (!bf3Var.isEndOfStream()) {
            long j = bf3Var.e - this.N;
            bf3Var.e = j;
            if (this.P != null && j < 0) {
                bf3Var.clear();
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean U(ix4 ix4Var) {
        return false;
    }

    @Override
    public final i07 h() {
        return this.T;
    }

    @Override
    public final boolean l() {
        return this.Q;
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final void q(boolean z, boolean z2) {
        this.T.L(this.b, 0L);
    }

    @Override
    public final void v() {
        zf3 zf3Var = this.P;
        if (zf3Var != null) {
            zf3Var.i();
        }
    }

    @Override
    public final void w() {
        this.W = true;
    }

    @Override
    public final void x() {
        this.W = false;
    }

    @Override
    public final void y(ix4[] ix4VarArr, long j, long j2, fd7 fd7Var) {
        this.N = j;
    }

    public void N(bf3 bf3Var) {
    }

    public void O(ix4 ix4Var) {
    }

    public ix4 P(ix4 ix4Var) {
        return ix4Var;
    }

    public ix4 Q(ix4 ix4Var) {
        return ix4Var;
    }
}
