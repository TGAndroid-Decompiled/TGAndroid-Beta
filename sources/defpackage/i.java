package defpackage;

import org.telegram.ui.LaunchActivity;
public final class i implements Runnable {
    public final byte a;
    public final e31 b;

    public i(e31 e31Var, byte b) {
        this.a = b;
        this.b = e31Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e31 e31Var = this.b;
        switch (b) {
            case 0:
                new io8(42, e31Var.c, e31Var.X()).show();
                return;
            default:
                if (LaunchActivity.S() != null) {
                    if (e31Var == null) {
                        e31Var = e31.b0(LaunchActivity.S());
                    }
                    if (e31Var != null) {
                        w21 I = e31Var.I(2131624092, xd6.M0(2131745941, null), xd6.M0(2131745904, null));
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
