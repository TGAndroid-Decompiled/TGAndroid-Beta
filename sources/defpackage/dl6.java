package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class dl6 implements Runnable {
    public final byte a;
    public final lo6 b;

    public dl6(lo6 lo6Var, byte b) {
        this.a = b;
        this.b = lo6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lo6 lo6Var = this.b;
        switch (b) {
            case 0:
                lo6Var.d0 = false;
                return;
            case 1:
                lo6Var.A0 = false;
                lo6Var.P1(true, true);
                return;
            default:
                if (lo6Var.getParentActivity() != null && !lo6Var.getParentActivity().isFinishing() && lo6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lo6Var.getParentActivity());
                    String M0 = ii6.M0(2131745710, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = ii6.M0(2131745589, null);
                    alertDialog$Builder.j(ii6.M0(2131747473, null), new fl6(lo6Var, (byte) 1));
                    alertDialog$Builder.o();
                    return;
                }
                return;
        }
    }
}
