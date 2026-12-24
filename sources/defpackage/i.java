package defpackage;

import org.telegram.ui.LaunchActivity;
public final class i implements Runnable {
    public final byte a;
    public final j41 b;

    public i(j41 j41Var, byte b) {
        this.a = b;
        this.b = j41Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j41 j41Var = this.b;
        switch (b) {
            case 0:
                new lv8(42, j41Var.c, j41Var.X()).show();
                return;
            default:
                if (LaunchActivity.T() != null) {
                    if (j41Var == null) {
                        j41Var = j41.b0(LaunchActivity.T());
                    }
                    if (j41Var != null) {
                        b41 I = j41Var.I(2131624094, wi6.M0(2131745812, null), wi6.M0(2131745775, null));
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
