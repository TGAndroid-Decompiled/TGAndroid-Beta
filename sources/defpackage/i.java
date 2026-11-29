package defpackage;

import org.telegram.ui.LaunchActivity;
public final class i implements Runnable {
    public final byte a;
    public final d41 b;

    public i(d41 d41Var, byte b) {
        this.a = b;
        this.b = d41Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d41 d41Var = this.b;
        switch (b) {
            case 0:
                new jn8(42, d41Var.c, d41Var.X()).show();
                return;
            default:
                if (LaunchActivity.S() != null) {
                    if (d41Var == null) {
                        d41Var = d41.b0(LaunchActivity.S());
                    }
                    if (d41Var != null) {
                        v31 I = d41Var.I(2131624092, nd6.M0(2131745917, null), nd6.M0(2131745880, null));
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
