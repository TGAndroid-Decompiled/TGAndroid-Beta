package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
public final class uj3 implements Runnable {
    public final byte a = 1;
    public final wj3 b;
    public final ke7 c;
    public final boolean d;

    public uj3(wj3 wj3Var, ke7 ke7Var, boolean z) {
        this.b = wj3Var;
        this.c = ke7Var;
        this.d = z;
    }

    @Override
    public final void run() {
        e qg4Var;
        byte b = this.a;
        boolean z = this.d;
        ke7 ke7Var = this.c;
        wj3 wj3Var = this.b;
        switch (b) {
            case 0:
                gk3 gk3Var = wj3Var.b;
                if (z) {
                    qg4Var = new FiltersSetupActivity();
                } else {
                    qg4Var = new qg4(ke7Var, null);
                }
                gk3Var.presentFragment(qg4Var);
                return;
            default:
                wj3Var.b.getMessagesController().W4(ke7Var, !z);
                return;
        }
    }

    public uj3(wj3 wj3Var, boolean z, ke7 ke7Var) {
        this.b = wj3Var;
        this.d = z;
        this.c = ke7Var;
    }
}
