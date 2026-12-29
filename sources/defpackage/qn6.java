package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class qn6 implements re {
    public final byte a;
    public final xn6 b;

    public qn6(xn6 xn6Var, byte b) {
        this.a = b;
        this.b = xn6Var;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        xn6 xn6Var = this.b;
        switch (b) {
            case 0:
                xn6Var.c(true);
                xn6Var.U.a2(0, true, null, true);
                xn6Var.n();
                return;
            case 1:
                xn6Var.U.y0.popup = false;
                xn6Var.h(null);
                return;
            case 2:
                kp6 kp6Var = xn6Var.U;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kp6Var.getParentActivity());
                String M0 = fj6.M0(2131743613, "TermsOfService");
                ze zeVar2 = alertDialog$Builder.a;
                zeVar2.V = M0;
                zeVar2.X = fj6.M0(2131743392, "TosDecline");
                alertDialog$Builder.j(fj6.M0(2131744843, "SignUp"), new qn6(xn6Var, (byte) 3));
                alertDialog$Builder.g(fj6.M0(2131751527, "Decline"), new qn6(xn6Var, (byte) 4));
                kp6Var.showDialog(zeVar2);
                return;
            case 3:
                xn6Var.U.y0.popup = false;
                xn6Var.h(null);
                return;
            default:
                xn6Var.c(true);
                xn6Var.U.a2(0, true, null, true);
                return;
        }
    }
}
