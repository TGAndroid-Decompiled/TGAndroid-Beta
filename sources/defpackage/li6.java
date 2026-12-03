package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class li6 implements Runnable {
    public final byte a;
    public final tl6 b;

    public li6(tl6 tl6Var, byte b) {
        this.a = b;
        this.b = tl6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tl6 tl6Var = this.b;
        switch (b) {
            case 0:
                tl6Var.d0 = false;
                return;
            case 1:
                tl6Var.y0 = false;
                tl6Var.N1(true, true);
                return;
            default:
                if (tl6Var.getParentActivity() != null && !tl6Var.getParentActivity().isFinishing() && tl6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
                    String M0 = qf6.M0(2131745783, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    qdVar.U = qf6.M0(2131745662, null);
                    alertDialog$Builder.j(qf6.M0(2131747545, null), new ni6(tl6Var, (byte) 1));
                    alertDialog$Builder.o();
                    return;
                }
                return;
        }
    }
}
