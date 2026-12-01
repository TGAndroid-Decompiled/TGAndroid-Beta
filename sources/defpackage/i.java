package defpackage;

import org.telegram.ui.LaunchActivity;
public final class i implements Runnable {
    public final byte a;
    public final p31 b;

    public i(p31 p31Var, byte b) {
        this.a = b;
        this.b = p31Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p31 p31Var = this.b;
        switch (b) {
            case 0:
                new op8(42, p31Var.c, p31Var.X()).show();
                return;
            default:
                if (LaunchActivity.S() != null) {
                    if (p31Var == null) {
                        p31Var = p31.b0(LaunchActivity.S());
                    }
                    if (p31Var != null) {
                        h31 I = p31Var.I(2131624092, ue6.M0(2131745939, null), ue6.M0(2131745902, null));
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
