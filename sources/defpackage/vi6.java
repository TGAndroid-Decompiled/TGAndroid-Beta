package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class vi6 implements Runnable {
    public final byte a;
    public final dm6 b;

    public vi6(dm6 dm6Var, byte b) {
        this.a = b;
        this.b = dm6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dm6 dm6Var = this.b;
        switch (b) {
            case 0:
                dm6Var.d0 = false;
                return;
            case 1:
                dm6Var.y0 = false;
                dm6Var.N1(true, true);
                return;
            default:
                if (dm6Var.getParentActivity() != null && !dm6Var.getParentActivity().isFinishing() && dm6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dm6Var.getParentActivity());
                    String M0 = ag6.M0(2131745742, null);
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.S = M0;
                    qdVar.U = ag6.M0(2131745621, null);
                    alertDialog$Builder.j(ag6.M0(2131747505, null), new xi6(dm6Var, (byte) 1));
                    alertDialog$Builder.o();
                    return;
                }
                return;
        }
    }
}
