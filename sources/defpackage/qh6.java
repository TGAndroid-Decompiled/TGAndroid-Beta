package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class qh6 implements Runnable {
    public final byte a;
    public final yk6 b;

    public qh6(yk6 yk6Var, byte b) {
        this.a = b;
        this.b = yk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yk6 yk6Var = this.b;
        switch (b) {
            case 0:
                yk6Var.d0 = false;
                return;
            case 1:
                yk6Var.y0 = false;
                yk6Var.M1(true, true);
                return;
            default:
                if (yk6Var.getParentActivity() != null && !yk6Var.getParentActivity().isFinishing() && yk6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yk6Var.getParentActivity());
                    String M0 = ve6.M0(2131745790, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = ve6.M0(2131745669, null);
                    alertDialog$Builder.j(ve6.M0(2131747550, null), new sh6(yk6Var, (byte) 1));
                    alertDialog$Builder.o();
                    return;
                }
                return;
        }
    }
}
