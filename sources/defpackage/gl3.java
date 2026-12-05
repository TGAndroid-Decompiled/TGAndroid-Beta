package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
public final class gl3 implements Runnable {
    public final byte a = 1;
    public final il3 b;
    public final qg7 c;
    public final boolean d;

    public gl3(il3 il3Var, qg7 qg7Var, boolean z) {
        this.b = il3Var;
        this.c = qg7Var;
        this.d = z;
    }

    @Override
    public final void run() {
        e ri4Var;
        byte b = this.a;
        boolean z = this.d;
        qg7 qg7Var = this.c;
        il3 il3Var = this.b;
        switch (b) {
            case 0:
                rl3 rl3Var = il3Var.b;
                if (z) {
                    ri4Var = new FiltersSetupActivity();
                } else {
                    ri4Var = new ri4(qg7Var, null);
                }
                rl3Var.presentFragment(ri4Var);
                return;
            default:
                il3Var.b.getMessagesController().X4(qg7Var, !z);
                return;
        }
    }

    public gl3(il3 il3Var, boolean z, qg7 qg7Var) {
        this.b = il3Var;
        this.d = z;
        this.c = qg7Var;
    }
}
