package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
public final class dm3 implements Runnable {
    public final byte a = 1;
    public final fm3 b;
    public final ti7 c;
    public final boolean d;

    public dm3(fm3 fm3Var, ti7 ti7Var, boolean z) {
        this.b = fm3Var;
        this.c = ti7Var;
        this.d = z;
    }

    @Override
    public final void run() {
        e nj4Var;
        byte b = this.a;
        boolean z = this.d;
        ti7 ti7Var = this.c;
        fm3 fm3Var = this.b;
        switch (b) {
            case 0:
                om3 om3Var = fm3Var.b;
                if (z) {
                    nj4Var = new FiltersSetupActivity();
                } else {
                    nj4Var = new nj4(ti7Var, null);
                }
                om3Var.presentFragment(nj4Var);
                return;
            default:
                fm3Var.b.getMessagesController().X4(ti7Var, !z);
                return;
        }
    }

    public dm3(fm3 fm3Var, boolean z, ti7 ti7Var) {
        this.b = fm3Var;
        this.d = z;
        this.c = ti7Var;
    }
}
