package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class fl6 implements Runnable {
    public final byte a;
    public final no6 b;

    public fl6(no6 no6Var, byte b) {
        this.a = b;
        this.b = no6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        no6 no6Var = this.b;
        switch (b) {
            case 0:
                no6Var.d0 = false;
                return;
            case 1:
                no6Var.A0 = false;
                no6Var.P1(true, true);
                return;
            default:
                if (no6Var.getParentActivity() != null && !no6Var.getParentActivity().isFinishing() && no6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(no6Var.getParentActivity());
                    String M0 = ki6.M0(2131745710, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = ki6.M0(2131745589, null);
                    alertDialog$Builder.j(ki6.M0(2131747473, null), new hl6(no6Var, (byte) 1));
                    alertDialog$Builder.o();
                    return;
                }
                return;
        }
    }
}
