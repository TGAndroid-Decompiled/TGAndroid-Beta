package defpackage;

import org.telegram.ui.LaunchActivity;
public final class h implements Runnable {
    public final byte a;
    public final d51 b;

    public h(d51 d51Var, byte b) {
        this.a = b;
        this.b = d51Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d51 d51Var = this.b;
        switch (b) {
            case 0:
                new m09(42, d51Var.c, d51Var.X()).show();
                return;
            default:
                if (LaunchActivity.S() != null) {
                    if (d51Var == null) {
                        d51Var = d51.b0(LaunchActivity.S());
                    }
                    if (d51Var != null) {
                        w41 I = d51Var.I(2131624109, on6.M0(2131745826, null), on6.M0(2131745789, null));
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
