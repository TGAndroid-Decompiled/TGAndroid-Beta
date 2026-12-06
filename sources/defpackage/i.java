package defpackage;

import org.telegram.ui.LaunchActivity;
public final class i implements Runnable {
    public final byte a;
    public final h41 b;

    public i(h41 h41Var, byte b) {
        this.a = b;
        this.b = h41Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h41 h41Var = this.b;
        switch (b) {
            case 0:
                new tr8(42, h41Var.c, h41Var.X()).show();
                return;
            default:
                if (LaunchActivity.S() != null) {
                    if (h41Var == null) {
                        h41Var = h41.b0(LaunchActivity.S());
                    }
                    if (h41Var != null) {
                        z31 I = h41Var.I(2131624093, fg6.M0(2131745895, null), fg6.M0(2131745858, null));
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
