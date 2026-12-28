package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
public final class om3 implements Runnable {
    public final byte a = 1;
    public final qm3 b;
    public final ni7 c;
    public final boolean d;

    public om3(qm3 qm3Var, ni7 ni7Var, boolean z) {
        this.b = qm3Var;
        this.c = ni7Var;
        this.d = z;
    }

    @Override
    public final void run() {
        e hk4Var;
        byte b = this.a;
        boolean z = this.d;
        ni7 ni7Var = this.c;
        qm3 qm3Var = this.b;
        switch (b) {
            case 0:
                zm3 zm3Var = qm3Var.b;
                if (z) {
                    hk4Var = new FiltersSetupActivity();
                } else {
                    hk4Var = new hk4(ni7Var, null);
                }
                zm3Var.presentFragment(hk4Var);
                return;
            default:
                qm3Var.b.getMessagesController().d5(ni7Var, !z);
                return;
        }
    }

    public om3(qm3 qm3Var, boolean z, ni7 ni7Var) {
        this.b = qm3Var;
        this.d = z;
        this.c = ni7Var;
    }
}
