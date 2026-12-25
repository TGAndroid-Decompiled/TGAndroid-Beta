package defpackage;
public abstract class cd4 extends qj0 {
    public long N;
    public u9a O;
    public xf3 P;
    public boolean Q;
    public gx4 R;
    public gx4 S;
    public final nl2 T;
    public final mz U;
    public final ze3 V;
    public boolean W;
    public boolean X;
    public boolean Y;

    public cd4(int i, nl2 nl2Var, mz mzVar) {
        super(i);
        this.T = nl2Var;
        this.U = mzVar;
        this.V = new ze3(0, 0);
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
                        xf3 xf3Var = this.P;
                        ze3 ze3Var = this.V;
                        if (!xf3Var.f(ze3Var) || !R(ze3Var)) {
                            z3 = false;
                        } else {
                            if (!T(ze3Var)) {
                                N(ze3Var);
                                this.P.h(ze3Var);
                            }
                            z3 = true;
                        }
                    } while (z2 | z3);
                } else if (K()) {
                    do {
                        ze3 b = this.O.b();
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
        } catch (ve4 e) {
            this.W = false;
            this.U.a(e);
        }
    }

    @Override
    public final int G(gx4 gx4Var) {
        int i;
        if (lt7.h(gx4Var.t) == this.b) {
            i = 4;
        } else {
            i = 0;
        }
        return hd9.b(i, 0, 0, 0);
    }

    public final boolean K() {
        if (this.O != null) {
            return true;
        }
        gx4 gx4Var = this.S;
        if (gx4Var == null) {
            if (this.P != null && cpf.b(this.R.t) == 1) {
                xf3 xf3Var = this.P;
                xf3Var.g(false);
                gx4 gx4Var2 = xf3Var.j;
                if (gx4Var2 != null) {
                    gx4Var = Q(gx4Var2);
                    this.S = gx4Var;
                }
                return false;
            }
            gx4Var = Q(this.R);
            this.S = gx4Var;
        }
        u9a d = this.U.d(gx4Var);
        if (d != null) {
            this.O = d;
            return true;
        }
        return false;
    }

    public abstract boolean L();

    public abstract void M(gx4 gx4Var);

    public final boolean R(ze3 ze3Var) {
        yi4 yi4Var = this.c;
        yi4Var.k();
        int A = A(yi4Var, ze3Var, 0);
        if (A != -5) {
            if (A != -4) {
                return false;
            }
            ze3Var.c();
            if (!ze3Var.isEndOfStream()) {
                this.T.L(this.b, ze3Var.e);
                return true;
            }
            return true;
        }
        qac.g("Format changes are not supported.");
        return false;
    }

    public final boolean S() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cd4.S():boolean");
    }

    public boolean T(ze3 ze3Var) {
        if (!ze3Var.isEndOfStream()) {
            long j = ze3Var.e - this.N;
            ze3Var.e = j;
            if (this.P != null && j < 0) {
                ze3Var.clear();
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean U(gx4 gx4Var) {
        return false;
    }

    @Override
    public final tz6 h() {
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
        xf3 xf3Var = this.P;
        if (xf3Var != null) {
            xf3Var.i();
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
    public final void y(gx4[] gx4VarArr, long j, long j2, qc7 qc7Var) {
        this.N = j;
    }

    public void N(ze3 ze3Var) {
    }

    public void O(gx4 gx4Var) {
    }

    public gx4 P(gx4 gx4Var) {
        return gx4Var;
    }

    public gx4 Q(gx4 gx4Var) {
        return gx4Var;
    }
}
