package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ej6 implements ed {
    public final byte a;
    public final kj6 b;

    public ej6(kj6 kj6Var, byte b) {
        this.a = b;
        this.b = kj6Var;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        kj6 kj6Var = this.b;
        switch (b) {
            case 0:
                kj6Var.c(true);
                kj6Var.Q.I1(0, true, null, true);
                kj6Var.n();
                return;
            case 1:
                kj6Var.Q.s0.popup = false;
                kj6Var.h(null);
                return;
            case 2:
                yk6 yk6Var = kj6Var.Q;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yk6Var.getParentActivity());
                String M0 = ve6.M0(2131743843, "TermsOfService");
                hd hdVar2 = alertDialog$Builder.a;
                hdVar2.S = M0;
                hdVar2.U = ve6.M0(2131743624, "TosDecline");
                alertDialog$Builder.j(ve6.M0(2131745040, "SignUp"), new ej6(kj6Var, (byte) 3));
                alertDialog$Builder.g(ve6.M0(2131751561, "Decline"), new ej6(kj6Var, (byte) 4));
                yk6Var.showDialog(hdVar2);
                return;
            case 3:
                kj6Var.Q.s0.popup = false;
                kj6Var.h(null);
                return;
            default:
                kj6Var.c(true);
                kj6Var.Q.I1(0, true, null, true);
                return;
        }
    }
}
