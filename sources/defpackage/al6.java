package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class al6 implements Runnable {
    public final byte a;
    public final io6 b;

    public al6(io6 io6Var, byte b) {
        this.a = b;
        this.b = io6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        io6 io6Var = this.b;
        switch (b) {
            case 0:
                io6Var.d0 = false;
                return;
            case 1:
                io6Var.A0 = false;
                io6Var.P1(true, true);
                return;
            default:
                if (io6Var.getParentActivity() != null && !io6Var.getParentActivity().isFinishing() && io6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(io6Var.getParentActivity());
                    String M0 = fi6.M0(2131745710, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = fi6.M0(2131745589, null);
                    alertDialog$Builder.j(fi6.M0(2131747473, null), new cl6(io6Var, (byte) 1));
                    alertDialog$Builder.o();
                    return;
                }
                return;
        }
    }
}
