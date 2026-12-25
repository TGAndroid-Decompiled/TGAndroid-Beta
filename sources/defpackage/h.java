package defpackage;

import org.telegram.ui.LaunchActivity;
public final class h implements Runnable {
    public final byte a;
    public final b61 b;

    public h(b61 b61Var, byte b) {
        this.a = b;
        this.b = b61Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b61 b61Var = this.b;
        switch (b) {
            case 0:
                new a19(42, b61Var.c, b61Var.X()).show();
                return;
            default:
                if (LaunchActivity.T() != null) {
                    if (b61Var == null) {
                        b61Var = b61.b0(LaunchActivity.T());
                    }
                    if (b61Var != null) {
                        u51 I = b61Var.I(2131624110, uo6.M0(2131745784, null), uo6.M0(2131745747, null));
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
