package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class aj6 implements Runnable {
    public final byte a;
    public final im6 b;

    public aj6(im6 im6Var, byte b) {
        this.a = b;
        this.b = im6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        im6 im6Var = this.b;
        switch (b) {
            case 0:
                im6Var.d0 = false;
                return;
            case 1:
                im6Var.y0 = false;
                im6Var.N1(true, true);
                return;
            default:
                if (im6Var.getParentActivity() != null && !im6Var.getParentActivity().isFinishing() && im6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(im6Var.getParentActivity());
                    String M0 = fg6.M0(2131745743, null);
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.S = M0;
                    wdVar.U = fg6.M0(2131745622, null);
                    alertDialog$Builder.j(fg6.M0(2131747506, null), new cj6(im6Var, (byte) 1));
                    alertDialog$Builder.o();
                    return;
                }
                return;
        }
    }
}
