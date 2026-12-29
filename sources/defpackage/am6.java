package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class am6 implements Runnable {
    public final byte a;
    public final kp6 b;

    public am6(kp6 kp6Var, byte b) {
        this.a = b;
        this.b = kp6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kp6 kp6Var = this.b;
        switch (b) {
            case 0:
                kp6Var.g0 = false;
                return;
            case 1:
                kp6Var.E0 = false;
                kp6Var.e2(true, true);
                return;
            case 2:
                if (kp6Var.getParentActivity() != null && !kp6Var.getParentActivity().isFinishing() && kp6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(kp6Var.getParentActivity());
                    String M0 = fj6.M0(2131745599, null);
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = fj6.M0(2131745478, null);
                    alertDialog$Builder.j(fj6.M0(2131747363, null), new em6(kp6Var, (byte) 1));
                    alertDialog$Builder.o();
                    return;
                }
                return;
            default:
                kp6Var.finishFragment();
                return;
        }
    }
}
