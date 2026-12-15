package defpackage;

import org.telegram.ui.LaunchActivity;
public final class i implements Runnable {
    public final byte a;
    public final m41 b;

    public i(m41 m41Var, byte b) {
        this.a = b;
        this.b = m41Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m41 m41Var = this.b;
        switch (b) {
            case 0:
                new st8(42, m41Var.c, m41Var.X()).show();
                return;
            default:
                if (LaunchActivity.S() != null) {
                    if (m41Var == null) {
                        m41Var = m41.b0(LaunchActivity.S());
                    }
                    if (m41Var != null) {
                        e41 I = m41Var.I(2131624093, ii6.M0(2131745862, null), ii6.M0(2131745825, null));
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
