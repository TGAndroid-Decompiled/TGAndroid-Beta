package defpackage;

import org.telegram.ui.LaunchActivity;
public final class h implements Runnable {
    public final byte a;
    public final d61 b;

    public h(d61 d61Var, byte b) {
        this.a = b;
        this.b = d61Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d61 d61Var = this.b;
        switch (b) {
            case 0:
                new z19(42, d61Var.c, d61Var.X()).show();
                return;
            default:
                if (LaunchActivity.T() != null) {
                    if (d61Var == null) {
                        d61Var = d61.b0(LaunchActivity.T());
                    }
                    if (d61Var != null) {
                        w51 I = d61Var.I(2131624110, xo6.M0(2131745781, null), xo6.M0(2131745744, null));
                        I.j = 5000;
                        I.j();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
