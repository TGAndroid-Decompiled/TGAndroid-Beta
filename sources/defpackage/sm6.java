package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class sm6 implements vd {
    public final byte a;
    public final ym6 b;

    public sm6(ym6 ym6Var, byte b) {
        this.a = b;
        this.b = ym6Var;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        ym6 ym6Var = this.b;
        switch (b) {
            case 0:
                ym6Var.c(true);
                ym6Var.Q.L1(0, true, null, true);
                ym6Var.n();
                return;
            case 1:
                ym6Var.Q.u0.popup = false;
                ym6Var.h(null);
                return;
            case 2:
                lo6 lo6Var = ym6Var.Q;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lo6Var.getParentActivity());
                String M0 = ii6.M0(2131743754, "TermsOfService");
                de deVar2 = alertDialog$Builder.a;
                deVar2.S = M0;
                deVar2.U = ii6.M0(2131743535, "TosDecline");
                alertDialog$Builder.j(ii6.M0(2131744954, "SignUp"), new sm6(ym6Var, (byte) 3));
                alertDialog$Builder.g(ii6.M0(2131751563, "Decline"), new sm6(ym6Var, (byte) 4));
                lo6Var.showDialog(deVar2);
                return;
            case 3:
                ym6Var.Q.u0.popup = false;
                ym6Var.h(null);
                return;
            default:
                ym6Var.c(true);
                ym6Var.Q.L1(0, true, null, true);
                return;
        }
    }
}
