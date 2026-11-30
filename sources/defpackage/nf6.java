package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class nf6 implements Runnable {
    public final byte a;
    public final vi6 b;

    public nf6(vi6 vi6Var, byte b) {
        this.a = b;
        this.b = vi6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vi6 vi6Var = this.b;
        switch (b) {
            case 0:
                vi6Var.d0 = false;
                return;
            case 1:
                vi6Var.y0 = false;
                vi6Var.M1(true, true);
                return;
            default:
                if (vi6Var.getParentActivity() != null && !vi6Var.getParentActivity().isFinishing() && vi6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vi6Var.getParentActivity());
                    String M0 = sc6.M0(2131745790, null);
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.S = M0;
                    hdVar.U = sc6.M0(2131745669, null);
                    alertDialog$Builder.j(sc6.M0(2131747550, null), new pf6(vi6Var, (byte) 1));
                    alertDialog$Builder.o();
                    return;
                }
                return;
        }
    }
}
