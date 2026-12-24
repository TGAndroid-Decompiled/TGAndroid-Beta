package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class rl6 implements Runnable {
    public final byte a;
    public final cp6 b;

    public rl6(cp6 cp6Var, byte b) {
        this.a = b;
        this.b = cp6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cp6 cp6Var = this.b;
        switch (b) {
            case 0:
                cp6Var.d0 = false;
                return;
            case 1:
                cp6Var.B0 = false;
                cp6Var.X1(true, true);
                return;
            case 2:
                if (cp6Var.getParentActivity() != null && !cp6Var.getParentActivity().isFinishing() && cp6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cp6Var.getParentActivity());
                    String M0 = wi6.M0(2131745660, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = wi6.M0(2131745539, null);
                    alertDialog$Builder.j(wi6.M0(2131747424, null), new tl6(cp6Var, (byte) 1));
                    alertDialog$Builder.o();
                    return;
                }
                return;
            default:
                cp6Var.finishFragment();
                return;
        }
    }
}
