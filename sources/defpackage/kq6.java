package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class kq6 implements Runnable {
    public final byte a;
    public final ut6 b;

    public kq6(ut6 ut6Var, byte b) {
        this.a = b;
        this.b = ut6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ut6 ut6Var = this.b;
        switch (b) {
            case 0:
                ut6Var.g0 = false;
                return;
            case 1:
                ut6Var.D0 = false;
                ut6Var.W1(true, true);
                return;
            default:
                if (ut6Var.getParentActivity() != null && !ut6Var.getParentActivity().isFinishing() && ut6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ut6Var.getParentActivity());
                    String M0 = on6.M0(2131745674, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M0;
                    eeVar.X = on6.M0(2131745553, null);
                    alertDialog$Builder.j(on6.M0(2131747437, null), new mq6(ut6Var, (byte) 1));
                    alertDialog$Builder.o();
                    return;
                }
                return;
        }
    }
}
