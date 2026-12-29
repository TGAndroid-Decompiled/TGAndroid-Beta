package defpackage;

import org.telegram.ui.LaunchActivity;
public final class h implements Runnable {
    public final byte a;
    public final v41 b;

    public h(v41 v41Var, byte b) {
        this.a = b;
        this.b = v41Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v41 v41Var = this.b;
        switch (b) {
            case 0:
                new dv8(42, v41Var.c, v41Var.X()).show();
                return;
            default:
                if (LaunchActivity.T() != null) {
                    if (v41Var == null) {
                        v41Var = v41.b0(LaunchActivity.T());
                    }
                    if (v41Var != null) {
                        o41 I = v41Var.I(2131624110, fj6.M0(2131745751, null), fj6.M0(2131745714, null));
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
