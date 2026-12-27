package defpackage;

import org.telegram.ui.LaunchActivity;
public final class h implements Runnable {
    public final byte a;
    public final x51 b;

    public h(x51 x51Var, byte b) {
        this.a = b;
        this.b = x51Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x51 x51Var = this.b;
        switch (b) {
            case 0:
                new w19(42, x51Var.c, x51Var.X()).show();
                return;
            default:
                if (LaunchActivity.T() != null) {
                    if (x51Var == null) {
                        x51Var = x51.b0(LaunchActivity.T());
                    }
                    if (x51Var != null) {
                        q51 I = x51Var.I(2131624110, qo6.M0(2131745784, null), qo6.M0(2131745747, null));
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
