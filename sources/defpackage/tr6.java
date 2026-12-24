package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class tr6 implements Runnable {
    public final byte a;
    public final ev6 b;

    public tr6(ev6 ev6Var, byte b) {
        this.a = b;
        this.b = ev6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ev6 ev6Var = this.b;
        switch (b) {
            case 0:
                ev6Var.g0 = false;
                return;
            case 1:
                ev6Var.E0 = false;
                ev6Var.e2(true, true);
                return;
            case 2:
                if (ev6Var.getParentActivity() != null && !ev6Var.getParentActivity().isFinishing() && ev6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ev6Var.getParentActivity());
                    String M0 = xo6.M0(2131745629, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = xo6.M0(2131745508, null);
                    alertDialog$Builder.j(xo6.M0(2131747393, null), new vr6(ev6Var, (byte) 1));
                    alertDialog$Builder.o();
                    return;
                }
                return;
            default:
                ev6Var.finishFragment();
                return;
        }
    }
}
