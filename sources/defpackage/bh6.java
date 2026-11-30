package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class bh6 implements ed {
    public final byte a;
    public final hh6 b;

    public bh6(hh6 hh6Var, byte b) {
        this.a = b;
        this.b = hh6Var;
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        hh6 hh6Var = this.b;
        switch (b) {
            case 0:
                hh6Var.c(true);
                hh6Var.Q.I1(0, true, null, true);
                hh6Var.n();
                return;
            case 1:
                hh6Var.Q.s0.popup = false;
                hh6Var.h(null);
                return;
            case 2:
                vi6 vi6Var = hh6Var.Q;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vi6Var.getParentActivity());
                String M0 = sc6.M0(2131743843, "TermsOfService");
                hd hdVar2 = alertDialog$Builder.a;
                hdVar2.S = M0;
                hdVar2.U = sc6.M0(2131743624, "TosDecline");
                alertDialog$Builder.j(sc6.M0(2131745040, "SignUp"), new bh6(hh6Var, (byte) 3));
                alertDialog$Builder.g(sc6.M0(2131751561, "Decline"), new bh6(hh6Var, (byte) 4));
                vi6Var.showDialog(hdVar2);
                return;
            case 3:
                hh6Var.Q.s0.popup = false;
                hh6Var.h(null);
                return;
            default:
                hh6Var.c(true);
                hh6Var.Q.I1(0, true, null, true);
                return;
        }
    }
}
