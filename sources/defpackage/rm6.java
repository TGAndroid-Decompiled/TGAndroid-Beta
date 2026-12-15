package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class rm6 implements vd {
    public final byte a;
    public final xm6 b;

    public rm6(xm6 xm6Var, byte b) {
        this.a = b;
        this.b = xm6Var;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        xm6 xm6Var = this.b;
        switch (b) {
            case 0:
                xm6Var.c(true);
                xm6Var.Q.L1(0, true, null, true);
                xm6Var.n();
                return;
            case 1:
                xm6Var.Q.u0.popup = false;
                xm6Var.h(null);
                return;
            case 2:
                ko6 ko6Var = xm6Var.Q;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ko6Var.getParentActivity());
                String M0 = hi6.M0(2131743754, "TermsOfService");
                de deVar2 = alertDialog$Builder.a;
                deVar2.S = M0;
                deVar2.U = hi6.M0(2131743535, "TosDecline");
                alertDialog$Builder.j(hi6.M0(2131744954, "SignUp"), new rm6(xm6Var, (byte) 3));
                alertDialog$Builder.g(hi6.M0(2131751563, "Decline"), new rm6(xm6Var, (byte) 4));
                ko6Var.showDialog(deVar2);
                return;
            case 3:
                xm6Var.Q.u0.popup = false;
                xm6Var.h(null);
                return;
            default:
                xm6Var.c(true);
                xm6Var.Q.L1(0, true, null, true);
                return;
        }
    }
}
