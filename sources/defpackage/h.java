package defpackage;

import org.telegram.ui.LaunchActivity;
public final class h implements Runnable {
    public final byte a;
    public final u41 b;

    public h(u41 u41Var, byte b) {
        this.a = b;
        this.b = u41Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u41 u41Var = this.b;
        switch (b) {
            case 0:
                new lt8(42, u41Var.c, u41Var.X()).show();
                return;
            default:
                if (LaunchActivity.T() != null) {
                    if (u41Var == null) {
                        u41Var = u41.b0(LaunchActivity.T());
                    }
                    if (u41Var != null) {
                        n41 I = u41Var.I(2131624110, ki6.M0(2131745784, null), ki6.M0(2131745747, null));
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
