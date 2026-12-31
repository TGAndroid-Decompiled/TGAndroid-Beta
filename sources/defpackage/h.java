package defpackage;

import org.telegram.ui.LaunchActivity;
public final class h implements Runnable {
    public final byte a;
    public final j41 b;

    public h(j41 j41Var, byte b) {
        this.a = b;
        this.b = j41Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j41 j41Var = this.b;
        switch (b) {
            case 0:
                new gq8(42, j41Var.c, j41Var.X()).show();
                return;
            default:
                if (LaunchActivity.T() != null) {
                    if (j41Var == null) {
                        j41Var = j41.b0(LaunchActivity.T());
                    }
                    if (j41Var != null) {
                        c41 I = j41Var.I(2131624110, rf6.M0(2131745751, null), rf6.M0(2131745714, null));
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
