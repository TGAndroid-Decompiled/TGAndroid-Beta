package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class cl6 implements Runnable {
    public final byte a;
    public final ko6 b;

    public cl6(ko6 ko6Var, byte b) {
        this.a = b;
        this.b = ko6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ko6 ko6Var = this.b;
        switch (b) {
            case 0:
                ko6Var.d0 = false;
                return;
            case 1:
                ko6Var.A0 = false;
                ko6Var.P1(true, true);
                return;
            default:
                if (ko6Var.getParentActivity() != null && !ko6Var.getParentActivity().isFinishing() && ko6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ko6Var.getParentActivity());
                    String M0 = hi6.M0(2131745710, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = hi6.M0(2131745589, null);
                    alertDialog$Builder.j(hi6.M0(2131747473, null), new el6(ko6Var, (byte) 1));
                    alertDialog$Builder.o();
                    return;
                }
                return;
        }
    }
}
