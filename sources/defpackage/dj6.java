package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class dj6 implements ed {
    public final byte a;
    public final jj6 b;

    public dj6(jj6 jj6Var, byte b) {
        this.a = b;
        this.b = jj6Var;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        jj6 jj6Var = this.b;
        switch (b) {
            case 0:
                jj6Var.c(true);
                jj6Var.Q.J1(0, true, null, true);
                jj6Var.n();
                return;
            case 1:
                jj6Var.Q.s0.popup = false;
                jj6Var.h(null);
                return;
            case 2:
                xk6 xk6Var = jj6Var.Q;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xk6Var.getParentActivity());
                String M0 = ue6.M0(2131743841, "TermsOfService");
                hd hdVar2 = alertDialog$Builder.a;
                hdVar2.S = M0;
                hdVar2.U = ue6.M0(2131743622, "TosDecline");
                alertDialog$Builder.j(ue6.M0(2131745038, "SignUp"), new dj6(jj6Var, (byte) 3));
                alertDialog$Builder.g(ue6.M0(2131751561, "Decline"), new dj6(jj6Var, (byte) 4));
                xk6Var.showDialog(hdVar2);
                return;
            case 3:
                jj6Var.Q.s0.popup = false;
                jj6Var.h(null);
                return;
            default:
                jj6Var.c(true);
                jj6Var.Q.J1(0, true, null, true);
                return;
        }
    }
}
