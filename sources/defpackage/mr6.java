package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class mr6 implements Runnable {
    public final byte a;
    public final xu6 b;

    public mr6(xu6 xu6Var, byte b) {
        this.a = b;
        this.b = xu6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xu6 xu6Var = this.b;
        switch (b) {
            case 0:
                xu6Var.g0 = false;
                return;
            case 1:
                xu6Var.E0 = false;
                xu6Var.e2(true, true);
                return;
            case 2:
                if (xu6Var.getParentActivity() != null && !xu6Var.getParentActivity().isFinishing() && xu6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xu6Var.getParentActivity());
                    String M0 = qo6.M0(2131745632, null);
                    df dfVar = alertDialog$Builder.a;
                    dfVar.V = M0;
                    dfVar.X = qo6.M0(2131745511, null);
                    alertDialog$Builder.j(qo6.M0(2131747396, null), new or6(xu6Var, (byte) 1));
                    alertDialog$Builder.o();
                    return;
                }
                return;
            default:
                xu6Var.finishFragment();
                return;
        }
    }
}
