package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class pm6 implements vd {
    public final byte a;
    public final vm6 b;

    public pm6(vm6 vm6Var, byte b) {
        this.a = b;
        this.b = vm6Var;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        vm6 vm6Var = this.b;
        switch (b) {
            case 0:
                vm6Var.c(true);
                vm6Var.Q.L1(0, true, null, true);
                vm6Var.n();
                return;
            case 1:
                vm6Var.Q.u0.popup = false;
                vm6Var.h(null);
                return;
            case 2:
                io6 io6Var = vm6Var.Q;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(io6Var.getParentActivity());
                String M0 = fi6.M0(2131743754, "TermsOfService");
                de deVar2 = alertDialog$Builder.a;
                deVar2.S = M0;
                deVar2.U = fi6.M0(2131743535, "TosDecline");
                alertDialog$Builder.j(fi6.M0(2131744954, "SignUp"), new pm6(vm6Var, (byte) 3));
                alertDialog$Builder.g(fi6.M0(2131751563, "Decline"), new pm6(vm6Var, (byte) 4));
                io6Var.showDialog(deVar2);
                return;
            case 3:
                vm6Var.Q.u0.popup = false;
                vm6Var.h(null);
                return;
            default:
                vm6Var.c(true);
                vm6Var.Q.L1(0, true, null, true);
                return;
        }
    }
}
