package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gi6 implements fd {
    public final byte a;
    public final mi6 b;

    public gi6(mi6 mi6Var, byte b) {
        this.a = b;
        this.b = mi6Var;
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        mi6 mi6Var = this.b;
        switch (b) {
            case 0:
                mi6Var.c(true);
                mi6Var.Q.I1(0, true, null, true);
                mi6Var.n();
                return;
            case 1:
                mi6Var.Q.s0.popup = false;
                mi6Var.h(null);
                return;
            case 2:
                ak6 ak6Var = mi6Var.Q;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ak6Var.getParentActivity());
                String M0 = xd6.M0(2131743843, "TermsOfService");
                id idVar2 = alertDialog$Builder.a;
                idVar2.S = M0;
                idVar2.U = xd6.M0(2131743624, "TosDecline");
                alertDialog$Builder.j(xd6.M0(2131745040, "SignUp"), new gi6(mi6Var, (byte) 3));
                alertDialog$Builder.g(xd6.M0(2131751561, "Decline"), new gi6(mi6Var, (byte) 4));
                ak6Var.showDialog(idVar2);
                return;
            case 3:
                mi6Var.Q.s0.popup = false;
                mi6Var.h(null);
                return;
            default:
                mi6Var.c(true);
                mi6Var.Q.I1(0, true, null, true);
                return;
        }
    }
}
