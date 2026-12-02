package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
public final class gl3 implements Runnable {
    public final byte a = 1;
    public final il3 b;
    public final fg7 c;
    public final boolean d;

    public gl3(il3 il3Var, fg7 fg7Var, boolean z) {
        this.b = il3Var;
        this.c = fg7Var;
        this.d = z;
    }

    @Override
    public final void run() {
        e hi4Var;
        byte b = this.a;
        boolean z = this.d;
        fg7 fg7Var = this.c;
        il3 il3Var = this.b;
        switch (b) {
            case 0:
                rl3 rl3Var = il3Var.b;
                if (z) {
                    hi4Var = new FiltersSetupActivity();
                } else {
                    hi4Var = new hi4(fg7Var, null);
                }
                rl3Var.presentFragment(hi4Var);
                return;
            default:
                il3Var.b.getMessagesController().V4(fg7Var, !z);
                return;
        }
    }

    public gl3(il3 il3Var, boolean z, fg7 fg7Var) {
        this.b = il3Var;
        this.d = z;
        this.c = fg7Var;
    }
}
