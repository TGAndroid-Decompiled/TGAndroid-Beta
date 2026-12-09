package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class fk6 implements Runnable {
    public final byte a;
    public final nn6 b;

    public fk6(nn6 nn6Var, byte b) {
        this.a = b;
        this.b = nn6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nn6 nn6Var = this.b;
        switch (b) {
            case 0:
                nn6Var.d0 = false;
                return;
            case 1:
                nn6Var.A0 = false;
                nn6Var.O1(true, true);
                return;
            default:
                if (nn6Var.getParentActivity() != null && !nn6Var.getParentActivity().isFinishing() && nn6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nn6Var.getParentActivity());
                    String M0 = kh6.M0(2131745734, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = kh6.M0(2131745613, null);
                    alertDialog$Builder.j(kh6.M0(2131747497, null), new hk6(nn6Var, (byte) 1));
                    alertDialog$Builder.o();
                    return;
                }
                return;
        }
    }
}
