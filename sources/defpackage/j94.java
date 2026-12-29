package defpackage;
public abstract class j94 extends ui0 {
    public long N;
    public q2a O;
    public vc3 P;
    public boolean Q;
    public et4 R;
    public et4 S;
    public final ui2 T;
    public final vy U;
    public final xb3 V;
    public boolean W;
    public boolean X;
    public boolean Y;

    public j94(int i, ui2 ui2Var, vy vyVar) {
        super(i);
        this.T = ui2Var;
        this.U = vyVar;
        this.V = new xb3(0, 0);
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
                        vc3 vc3Var = this.P;
                        xb3 xb3Var = this.V;
                        if (!vc3Var.f(xb3Var) || !R(xb3Var)) {
                            z3 = false;
                        } else {
                            if (!T(xb3Var)) {
                                N(xb3Var);
                                this.P.h(xb3Var);
                            }
                            z3 = true;
                        }
                    } while (z2 | z3);
                } else if (K()) {
                    do {
                        xb3 b = this.O.b();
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
        } catch (cb4 e) {
            this.W = false;
            this.U.a(e);
        }
    }

    @Override
    public final int G(et4 et4Var) {
        int i;
        if (xn7.h(et4Var.t) == this.b) {
            i = 4;
        } else {
            i = 0;
        }
        return y69.b(i, 0, 0, 0);
    }

    public final boolean K() {
        if (this.O != null) {
            return true;
        }
        et4 et4Var = this.S;
        if (et4Var == null) {
            if (this.P != null && l4i.b(this.R.t) == 1) {
                vc3 vc3Var = this.P;
                vc3Var.g(false);
                et4 et4Var2 = vc3Var.j;
                if (et4Var2 != null) {
                    et4Var = Q(et4Var2);
                    this.S = et4Var;
                }
                return false;
            }
            et4Var = Q(this.R);
            this.S = et4Var;
        }
        q2a d = this.U.d(et4Var);
        if (d != null) {
            this.O = d;
            return true;
        }
        return false;
    }

    public abstract boolean L();

    public abstract void M(et4 et4Var);

    public final boolean R(xb3 xb3Var) {
        ey3 ey3Var = this.c;
        ey3Var.b();
        int A = A(ey3Var, xb3Var, 0);
        if (A != -5) {
            if (A != -4) {
                return false;
            }
            xb3Var.c();
            if (!xb3Var.isEndOfStream()) {
                this.T.L(this.b, xb3Var.e);
                return true;
            }
            return true;
        }
        rfe.b("Format changes are not supported.");
        return false;
    }

    public final boolean S() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j94.S():boolean");
    }

    public boolean T(xb3 xb3Var) {
        if (!xb3Var.isEndOfStream()) {
            long j = xb3Var.e - this.N;
            xb3Var.e = j;
            if (this.P != null && j < 0) {
                xb3Var.clear();
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean U(et4 et4Var) {
        return false;
    }

    @Override
    public final ju6 h() {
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
        vc3 vc3Var = this.P;
        if (vc3Var != null) {
            vc3Var.i();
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
    public final void y(et4[] et4VarArr, long j, long j2, h77 h77Var) {
        this.N = j;
    }

    public void N(xb3 xb3Var) {
    }

    public void O(et4 et4Var) {
    }

    public et4 P(et4 et4Var) {
        return et4Var;
    }

    public et4 Q(et4 et4Var) {
        return et4Var;
    }
}
