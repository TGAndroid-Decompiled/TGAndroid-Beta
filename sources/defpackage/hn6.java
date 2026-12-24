package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class hn6 implements vd {
    public final byte a;
    public final nn6 b;

    public hn6(nn6 nn6Var, byte b) {
        this.a = b;
        this.b = nn6Var;
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        nn6 nn6Var = this.b;
        switch (b) {
            case 0:
                nn6Var.c(true);
                nn6Var.R.T1(0, true, null, true);
                nn6Var.n();
                return;
            case 1:
                nn6Var.R.v0.popup = false;
                nn6Var.h(null);
                return;
            case 2:
                cp6 cp6Var = nn6Var.R;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cp6Var.getParentActivity());
                String M0 = wi6.M0(2131743675, "TermsOfService");
                de deVar2 = alertDialog$Builder.a;
                deVar2.S = M0;
                deVar2.U = wi6.M0(2131743454, "TosDecline");
                alertDialog$Builder.j(wi6.M0(2131744904, "SignUp"), new hn6(nn6Var, (byte) 3));
                alertDialog$Builder.g(wi6.M0(2131751560, "Decline"), new hn6(nn6Var, (byte) 4));
                cp6Var.showDialog(deVar2);
                return;
            case 3:
                nn6Var.R.v0.popup = false;
                nn6Var.h(null);
                return;
            default:
                nn6Var.c(true);
                nn6Var.R.T1(0, true, null, true);
                return;
        }
    }
}
