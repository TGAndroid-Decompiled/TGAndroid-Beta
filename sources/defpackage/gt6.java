package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gt6 implements we {
    public final byte a;
    public final nt6 b;

    public gt6(nt6 nt6Var, byte b) {
        this.a = b;
        this.b = nt6Var;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        nt6 nt6Var = this.b;
        switch (b) {
            case 0:
                nt6Var.c(true);
                nt6Var.U.a2(0, true, null, true);
                nt6Var.n();
                return;
            case 1:
                nt6Var.U.y0.popup = false;
                nt6Var.h(null);
                return;
            case 2:
                bv6 bv6Var = nt6Var.U;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bv6Var.getParentActivity());
                String M0 = uo6.M0(2131743647, "TermsOfService");
                ef efVar2 = alertDialog$Builder.a;
                efVar2.V = M0;
                efVar2.X = uo6.M0(2131743426, "TosDecline");
                alertDialog$Builder.j(uo6.M0(2131744876, "SignUp"), new gt6(nt6Var, (byte) 3));
                alertDialog$Builder.g(uo6.M0(2131751527, "Decline"), new gt6(nt6Var, (byte) 4));
                bv6Var.showDialog(efVar2);
                return;
            case 3:
                nt6Var.U.y0.popup = false;
                nt6Var.h(null);
                return;
            default:
                nt6Var.c(true);
                nt6Var.U.a2(0, true, null, true);
                return;
        }
    }
}
