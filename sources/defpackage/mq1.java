package defpackage;

import org.telegram.ui.ActionBar.e;
public final class mq1 extends cl0 {
    public final byte s;
    public final cv1 w;

    public mq1(cv1 cv1Var, kqb kqbVar, int i, byte b) {
        super(i, kqbVar);
        this.s = b;
        this.w = cv1Var;
    }

    @Override
    public final int Q1() {
        int i;
        int i2;
        byte b = this.s;
        cv1 cv1Var = this.w;
        switch (b) {
            case 0:
                i = ((e) cv1Var).currentAccount;
                if (!awd.d(i, cv1Var.Ca)) {
                    return en2.o(cv1Var.getThemedColor(pqb.Je), 255);
                }
                av1 av1Var = cv1Var.Ca;
                if (av1Var != null && !av1Var.a()) {
                    a();
                    return en2.o(this.d, 216);
                }
                a();
                return this.d;
            case 1:
                return cv1Var.x.Q1();
            default:
                i2 = ((e) cv1Var).currentAccount;
                if (!awd.d(i2, cv1Var.Ca)) {
                    return en2.o(cv1Var.getThemedColor(pqb.d6), 255);
                }
                av1 av1Var2 = cv1Var.Ca;
                if (av1Var2 != null && !av1Var2.a()) {
                    a();
                    return en2.o(this.d, 216);
                }
                a();
                return this.d;
        }
    }

    @Override
    public final int X() {
        av1 av1Var;
        switch (this.s) {
            case 0:
                int X = super.X();
                if (X != 0 && (av1Var = this.w.Ca) != null && av1Var.a()) {
                    return 385875967;
                }
                return X;
            case 1:
                return 0;
            default:
                return super.X();
        }
    }

    @Override
    public final int x0() {
        switch (this.s) {
            case 1:
                return 0;
            default:
                return super.x0();
        }
    }
}
