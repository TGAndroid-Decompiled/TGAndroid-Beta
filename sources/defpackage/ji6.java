package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ji6 implements Runnable {
    public final byte a;
    public final tl6 b;

    public ji6(tl6 tl6Var, byte b) {
        this.a = b;
        this.b = tl6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tl6 tl6Var = this.b;
        switch (b) {
            case 0:
                tl6Var.g0 = false;
                return;
            case 1:
                tl6Var.E0 = false;
                tl6Var.e2(true, true);
                return;
            case 2:
                if (tl6Var.getParentActivity() != null && !tl6Var.getParentActivity().isFinishing() && tl6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
                    String M0 = rf6.M0(2131745599, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = rf6.M0(2131745478, null);
                    alertDialog$Builder.j(rf6.M0(2131747363, null), new ni6(tl6Var, (byte) 1));
                    alertDialog$Builder.o();
                    return;
                }
                return;
            default:
                tl6Var.finishFragment();
                return;
        }
    }
}
