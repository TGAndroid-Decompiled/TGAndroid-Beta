package defpackage;
public abstract class i74 extends oi0 {
    public long N;
    public sw9 O;
    public gb3 P;
    public boolean Q;
    public qq4 R;
    public qq4 S;
    public final hh2 T;
    public final ry U;
    public final ia3 V;
    public boolean W;
    public boolean X;
    public boolean Y;

    public i74(int i, hh2 hh2Var, ry ryVar) {
        super(i);
        this.T = hh2Var;
        this.U = ryVar;
        this.V = new ia3(0, 0);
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
                        gb3 gb3Var = this.P;
                        ia3 ia3Var = this.V;
                        if (!gb3Var.f(ia3Var) || !R(ia3Var)) {
                            z3 = false;
                        } else {
                            if (!T(ia3Var)) {
                                N(ia3Var);
                                this.P.h(ia3Var);
                            }
                            z3 = true;
                        }
                    } while (z2 | z3);
                } else if (K()) {
                    do {
                        ia3 b = this.O.b();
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
        } catch (b94 e) {
            this.W = false;
            this.U.a(e);
        }
    }

    @Override
    public final int G(qq4 qq4Var) {
        int i;
        if (rj7.h(qq4Var.t) == this.b) {
            i = 4;
        } else {
            i = 0;
        }
        return dd8.b(i, 0, 0, 0);
    }

    public final boolean K() {
        if (this.O != null) {
            return true;
        }
        qq4 qq4Var = this.S;
        if (qq4Var == null) {
            if (this.P != null && qdi.b(this.R.t) == 1) {
                gb3 gb3Var = this.P;
                gb3Var.g(false);
                qq4 qq4Var2 = gb3Var.j;
                if (qq4Var2 != null) {
                    qq4Var = Q(qq4Var2);
                    this.S = qq4Var;
                }
                return false;
            }
            qq4Var = Q(this.R);
            this.S = qq4Var;
        }
        sw9 d = this.U.d(qq4Var);
        if (d != null) {
            this.O = d;
            return true;
        }
        return false;
    }

    public abstract boolean L();

    public abstract void M(qq4 qq4Var);

    public final boolean R(ia3 ia3Var) {
        oj3 oj3Var = this.c;
        oj3Var.j();
        int A = A(oj3Var, ia3Var, 0);
        if (A != -5) {
            if (A != -4) {
                return false;
            }
            ia3Var.c();
            if (!ia3Var.isEndOfStream()) {
                this.T.M(this.b, ia3Var.e);
                return true;
            }
            return true;
        }
        une.b("Format changes are not supported.");
        return false;
    }

    public final boolean S() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i74.S():boolean");
    }

    public boolean T(ia3 ia3Var) {
        if (!ia3Var.isEndOfStream()) {
            long j = ia3Var.e - this.N;
            ia3Var.e = j;
            if (this.P != null && j < 0) {
                ia3Var.clear();
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean U(qq4 qq4Var) {
        return false;
    }

    @Override
    public final mq6 h() {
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
    public final void p(boolean z, boolean z2) {
        this.T.M(this.b, 0L);
    }

    @Override
    public final void v() {
        gb3 gb3Var = this.P;
        if (gb3Var != null) {
            gb3Var.i();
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
    public final void y(qq4[] qq4VarArr, long j, long j2, k37 k37Var) {
        this.N = j;
    }

    public void N(ia3 ia3Var) {
    }

    public void O(qq4 qq4Var) {
    }

    public qq4 P(qq4 qq4Var) {
        return qq4Var;
    }

    public qq4 Q(qq4 qq4Var) {
        return qq4Var;
    }
}
