package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class tl6 implements ud {
    public final byte a;
    public final zl6 b;

    public tl6(zl6 zl6Var, byte b) {
        this.a = b;
        this.b = zl6Var;
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        zl6 zl6Var = this.b;
        switch (b) {
            case 0:
                zl6Var.c(true);
                zl6Var.Q.L1(0, true, null, true);
                zl6Var.n();
                return;
            case 1:
                zl6Var.Q.u0.popup = false;
                zl6Var.h(null);
                return;
            case 2:
                nn6 nn6Var = zl6Var.Q;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nn6Var.getParentActivity());
                String M0 = jh6.M0(2131743770, "TermsOfService");
                ce ceVar2 = alertDialog$Builder.a;
                ceVar2.S = M0;
                ceVar2.U = jh6.M0(2131743551, "TosDecline");
                alertDialog$Builder.j(jh6.M0(2131744970, "SignUp"), new tl6(zl6Var, (byte) 3));
                alertDialog$Builder.g(jh6.M0(2131751563, "Decline"), new tl6(zl6Var, (byte) 4));
                nn6Var.showDialog(ceVar2);
                return;
            case 3:
                zl6Var.Q.u0.popup = false;
                zl6Var.h(null);
                return;
            default:
                zl6Var.c(true);
                zl6Var.Q.L1(0, true, null, true);
                return;
        }
    }
}
