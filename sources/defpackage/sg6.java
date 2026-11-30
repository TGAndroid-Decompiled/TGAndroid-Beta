package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class sg6 implements Runnable {
    public final byte a;
    public final ak6 b;

    public sg6(ak6 ak6Var, byte b) {
        this.a = b;
        this.b = ak6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ak6 ak6Var = this.b;
        switch (b) {
            case 0:
                ak6Var.d0 = false;
                return;
            case 1:
                ak6Var.y0 = false;
                ak6Var.M1(true, true);
                return;
            default:
                if (ak6Var.getParentActivity() != null && !ak6Var.getParentActivity().isFinishing() && ak6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ak6Var.getParentActivity());
                    String M0 = xd6.M0(2131745790, null);
                    id idVar = alertDialog$Builder.a;
                    idVar.S = M0;
                    idVar.U = xd6.M0(2131745669, null);
                    alertDialog$Builder.j(xd6.M0(2131747550, null), new ug6(ak6Var, (byte) 1));
                    alertDialog$Builder.o();
                    return;
                }
                return;
        }
    }
}
