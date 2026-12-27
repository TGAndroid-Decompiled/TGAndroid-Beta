package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ct6 implements ve {
    public final byte a;
    public final jt6 b;

    public ct6(jt6 jt6Var, byte b) {
        this.a = b;
        this.b = jt6Var;
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        jt6 jt6Var = this.b;
        switch (b) {
            case 0:
                jt6Var.c(true);
                jt6Var.U.a2(0, true, null, true);
                jt6Var.n();
                return;
            case 1:
                jt6Var.U.y0.popup = false;
                jt6Var.h(null);
                return;
            case 2:
                xu6 xu6Var = jt6Var.U;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xu6Var.getParentActivity());
                String M0 = qo6.M0(2131743647, "TermsOfService");
                df dfVar2 = alertDialog$Builder.a;
                dfVar2.V = M0;
                dfVar2.X = qo6.M0(2131743426, "TosDecline");
                alertDialog$Builder.j(qo6.M0(2131744876, "SignUp"), new ct6(jt6Var, (byte) 3));
                alertDialog$Builder.g(qo6.M0(2131751527, "Decline"), new ct6(jt6Var, (byte) 4));
                xu6Var.showDialog(dfVar2);
                return;
            case 3:
                jt6Var.U.y0.popup = false;
                jt6Var.h(null);
                return;
            default:
                jt6Var.c(true);
                jt6Var.U.a2(0, true, null, true);
                return;
        }
    }
}
