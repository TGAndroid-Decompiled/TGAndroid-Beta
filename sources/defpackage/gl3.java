package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
public final class gl3 implements Runnable {
    public final byte a = 1;
    public final il3 b;
    public final eg7 c;
    public final boolean d;

    public gl3(il3 il3Var, eg7 eg7Var, boolean z) {
        this.b = il3Var;
        this.c = eg7Var;
        this.d = z;
    }

    @Override
    public final void run() {
        e gi4Var;
        byte b = this.a;
        boolean z = this.d;
        eg7 eg7Var = this.c;
        il3 il3Var = this.b;
        switch (b) {
            case 0:
                rl3 rl3Var = il3Var.b;
                if (z) {
                    gi4Var = new FiltersSetupActivity();
                } else {
                    gi4Var = new gi4(eg7Var, null);
                }
                rl3Var.presentFragment(gi4Var);
                return;
            default:
                il3Var.b.getMessagesController().V4(eg7Var, !z);
                return;
        }
    }

    public gl3(il3 il3Var, boolean z, eg7 eg7Var) {
        this.b = il3Var;
        this.d = z;
        this.c = eg7Var;
    }
}
