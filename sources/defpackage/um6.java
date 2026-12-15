package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class um6 implements vd {
    public final byte a;
    public final an6 b;

    public um6(an6 an6Var, byte b) {
        this.a = b;
        this.b = an6Var;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        an6 an6Var = this.b;
        switch (b) {
            case 0:
                an6Var.c(true);
                an6Var.Q.L1(0, true, null, true);
                an6Var.n();
                return;
            case 1:
                an6Var.Q.u0.popup = false;
                an6Var.h(null);
                return;
            case 2:
                no6 no6Var = an6Var.Q;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(no6Var.getParentActivity());
                String M0 = ki6.M0(2131743754, "TermsOfService");
                de deVar2 = alertDialog$Builder.a;
                deVar2.S = M0;
                deVar2.U = ki6.M0(2131743535, "TosDecline");
                alertDialog$Builder.j(ki6.M0(2131744954, "SignUp"), new um6(an6Var, (byte) 3));
                alertDialog$Builder.g(ki6.M0(2131751563, "Decline"), new um6(an6Var, (byte) 4));
                no6Var.showDialog(deVar2);
                return;
            case 3:
                an6Var.Q.u0.popup = false;
                an6Var.h(null);
                return;
            default:
                an6Var.c(true);
                an6Var.Q.L1(0, true, null, true);
                return;
        }
    }
}
