package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ig6 implements Runnable {
    public final byte a;
    public final rj6 b;

    public ig6(rj6 rj6Var, byte b) {
        this.a = b;
        this.b = rj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rj6 rj6Var = this.b;
        switch (b) {
            case 0:
                rj6Var.d0 = false;
                return;
            case 1:
                rj6Var.y0 = false;
                rj6Var.N1(true, true);
                return;
            default:
                if (rj6Var.getParentActivity() != null && !rj6Var.getParentActivity().isFinishing() && rj6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rj6Var.getParentActivity());
                    String M0 = nd6.M0(2131745766, null);
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.S = M0;
                    ieVar.U = nd6.M0(2131745645, null);
                    alertDialog$Builder.j(nd6.M0(2131747526, null), new kg6(rj6Var, (byte) 1));
                    alertDialog$Builder.o();
                    return;
                }
                return;
        }
    }
}
