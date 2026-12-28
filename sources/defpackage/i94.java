package defpackage;
public abstract class i94 extends ui0 {
    public long N;
    public x0a O;
    public uc3 P;
    public boolean Q;
    public dt4 R;
    public dt4 S;
    public final ti2 T;
    public final vy U;
    public final wb3 V;
    public boolean W;
    public boolean X;
    public boolean Y;

    public i94(int i, ti2 ti2Var, vy vyVar) {
        super(i);
        this.T = ti2Var;
        this.U = vyVar;
        this.V = new wb3(0, 0);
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
                        uc3 uc3Var = this.P;
                        wb3 wb3Var = this.V;
                        if (!uc3Var.f(wb3Var) || !R(wb3Var)) {
                            z3 = false;
                        } else {
                            if (!T(wb3Var)) {
                                N(wb3Var);
                                this.P.h(wb3Var);
                            }
                            z3 = true;
                        }
                    } while (z2 | z3);
                } else if (K()) {
                    do {
                        wb3 b = this.O.b();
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
        } catch (bb4 e) {
            this.W = false;
            this.U.a(e);
        }
    }

    @Override
    public final int G(dt4 dt4Var) {
        int i;
        if (sm7.h(dt4Var.t) == this.b) {
            i = 4;
        } else {
            i = 0;
        }
        return g59.b(i, 0, 0, 0);
    }

    public final boolean K() {
        if (this.O != null) {
            return true;
        }
        dt4 dt4Var = this.S;
        if (dt4Var == null) {
            if (this.P != null && t0i.b(this.R.t) == 1) {
                uc3 uc3Var = this.P;
                uc3Var.g(false);
                dt4 dt4Var2 = uc3Var.j;
                if (dt4Var2 != null) {
                    dt4Var = Q(dt4Var2);
                    this.S = dt4Var;
                }
                return false;
            }
            dt4Var = Q(this.R);
            this.S = dt4Var;
        }
        x0a d = this.U.d(dt4Var);
        if (d != null) {
            this.O = d;
            return true;
        }
        return false;
    }

    public abstract boolean L();

    public abstract void M(dt4 dt4Var);

    public final boolean R(wb3 wb3Var) {
        dy3 dy3Var = this.c;
        dy3Var.b();
        int A = A(dy3Var, wb3Var, 0);
        if (A != -5) {
            if (A != -4) {
                return false;
            }
            wb3Var.c();
            if (!wb3Var.isEndOfStream()) {
                this.T.L(this.b, wb3Var.e);
                return true;
            }
            return true;
        }
        vce.b("Format changes are not supported.");
        return false;
    }

    public final boolean S() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i94.S():boolean");
    }

    public boolean T(wb3 wb3Var) {
        if (!wb3Var.isEndOfStream()) {
            long j = wb3Var.e - this.N;
            wb3Var.e = j;
            if (this.P != null && j < 0) {
                wb3Var.clear();
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean U(dt4 dt4Var) {
        return false;
    }

    @Override
    public final ct6 h() {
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
        uc3 uc3Var = this.P;
        if (uc3Var != null) {
            uc3Var.i();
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
    public final void y(dt4[] dt4VarArr, long j, long j2, a67 a67Var) {
        this.N = j;
    }

    public void N(wb3 wb3Var) {
    }

    public void O(dt4 dt4Var) {
    }

    public dt4 P(dt4 dt4Var) {
        return dt4Var;
    }

    public dt4 Q(dt4 dt4Var) {
        return dt4Var;
    }
}
