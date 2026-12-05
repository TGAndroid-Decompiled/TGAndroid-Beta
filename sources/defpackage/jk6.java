package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class jk6 implements nd {
    public final byte a;
    public final pk6 b;

    public jk6(pk6 pk6Var, byte b) {
        this.a = b;
        this.b = pk6Var;
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        pk6 pk6Var = this.b;
        switch (b) {
            case 0:
                pk6Var.c(true);
                pk6Var.Q.J1(0, true, null, true);
                pk6Var.n();
                return;
            case 1:
                pk6Var.Q.s0.popup = false;
                pk6Var.h(null);
                return;
            case 2:
                dm6 dm6Var = pk6Var.Q;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dm6Var.getParentActivity());
                String M0 = ag6.M0(2131743792, "TermsOfService");
                qd qdVar2 = alertDialog$Builder.a;
                qdVar2.S = M0;
                qdVar2.U = ag6.M0(2131743573, "TosDecline");
                alertDialog$Builder.j(ag6.M0(2131744992, "SignUp"), new jk6(pk6Var, (byte) 3));
                alertDialog$Builder.g(ag6.M0(2131751561, "Decline"), new jk6(pk6Var, (byte) 4));
                dm6Var.showDialog(qdVar2);
                return;
            case 3:
                pk6Var.Q.s0.popup = false;
                pk6Var.h(null);
                return;
            default:
                pk6Var.c(true);
                pk6Var.Q.J1(0, true, null, true);
                return;
        }
    }
}
