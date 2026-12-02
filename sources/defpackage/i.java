package defpackage;

import org.telegram.ui.LaunchActivity;
public final class i implements Runnable {
    public final byte a;
    public final b41 b;

    public i(b41 b41Var, byte b) {
        this.a = b;
        this.b = b41Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b41 b41Var = this.b;
        switch (b) {
            case 0:
                new dq8(42, b41Var.c, b41Var.X()).show();
                return;
            default:
                if (LaunchActivity.S() != null) {
                    if (b41Var == null) {
                        b41Var = b41.b0(LaunchActivity.S());
                    }
                    if (b41Var != null) {
                        t31 I = b41Var.I(2131624092, pf6.M0(2131745936, null), pf6.M0(2131745899, null));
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
