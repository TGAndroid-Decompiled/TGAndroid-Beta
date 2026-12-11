package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
public final class pl3 implements Runnable {
    public final byte a = 1;
    public final rl3 b;
    public final qh7 c;
    public final boolean d;

    public pl3(rl3 rl3Var, qh7 qh7Var, boolean z) {
        this.b = rl3Var;
        this.c = qh7Var;
        this.d = z;
    }

    @Override
    public final void run() {
        e yi4Var;
        byte b = this.a;
        boolean z = this.d;
        qh7 qh7Var = this.c;
        rl3 rl3Var = this.b;
        switch (b) {
            case 0:
                am3 am3Var = rl3Var.b;
                if (z) {
                    yi4Var = new FiltersSetupActivity();
                } else {
                    yi4Var = new yi4(qh7Var, null);
                }
                am3Var.presentFragment(yi4Var);
                return;
            default:
                rl3Var.b.getMessagesController().X4(qh7Var, !z);
                return;
        }
    }

    public pl3(rl3 rl3Var, boolean z, qh7 qh7Var) {
        this.b = rl3Var;
        this.d = z;
        this.c = qh7Var;
    }
}
