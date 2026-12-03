package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ji6 implements Runnable {
    public final byte a;
    public final rl6 b;

    public ji6(rl6 rl6Var, byte b) {
        this.a = b;
        this.b = rl6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rl6 rl6Var = this.b;
        switch (b) {
            case 0:
                rl6Var.d0 = false;
                return;
            case 1:
                rl6Var.y0 = false;
                rl6Var.N1(true, true);
                return;
            default:
                if (rl6Var.getParentActivity() != null && !rl6Var.getParentActivity().isFinishing() && rl6Var.getParentActivity() != null) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rl6Var.getParentActivity());
                    String M0 = of6.M0(2131745785, null);
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.S = M0;
                    pdVar.U = of6.M0(2131745664, null);
                    alertDialog$Builder.j(of6.M0(2131747545, null), new li6(rl6Var, (byte) 1));
                    alertDialog$Builder.o();
                    return;
                }
                return;
        }
    }
}
