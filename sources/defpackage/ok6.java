package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ok6 implements td {
    public final byte a;
    public final uk6 b;

    public ok6(uk6 uk6Var, byte b) {
        this.a = b;
        this.b = uk6Var;
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        uk6 uk6Var = this.b;
        switch (b) {
            case 0:
                uk6Var.c(true);
                uk6Var.Q.J1(0, true, null, true);
                uk6Var.n();
                return;
            case 1:
                uk6Var.Q.s0.popup = false;
                uk6Var.h(null);
                return;
            case 2:
                im6 im6Var = uk6Var.Q;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(im6Var.getParentActivity());
                String M0 = fg6.M0(2131743793, "TermsOfService");
                wd wdVar2 = alertDialog$Builder.a;
                wdVar2.S = M0;
                wdVar2.U = fg6.M0(2131743574, "TosDecline");
                alertDialog$Builder.j(fg6.M0(2131744993, "SignUp"), new ok6(uk6Var, (byte) 3));
                alertDialog$Builder.g(fg6.M0(2131751562, "Decline"), new ok6(uk6Var, (byte) 4));
                im6Var.showDialog(wdVar2);
                return;
            case 3:
                uk6Var.Q.s0.popup = false;
                uk6Var.h(null);
                return;
            default:
                uk6Var.c(true);
                uk6Var.Q.J1(0, true, null, true);
                return;
        }
    }
}
