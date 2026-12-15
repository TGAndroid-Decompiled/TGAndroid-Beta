package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
public final class dm3 implements Runnable {
    public final byte a = 1;
    public final fm3 b;
    public final qi7 c;
    public final boolean d;

    public dm3(fm3 fm3Var, qi7 qi7Var, boolean z) {
        this.b = fm3Var;
        this.c = qi7Var;
        this.d = z;
    }

    @Override
    public final void run() {
        e mj4Var;
        byte b = this.a;
        boolean z = this.d;
        qi7 qi7Var = this.c;
        fm3 fm3Var = this.b;
        switch (b) {
            case 0:
                om3 om3Var = fm3Var.b;
                if (z) {
                    mj4Var = new FiltersSetupActivity();
                } else {
                    mj4Var = new mj4(qi7Var, null);
                }
                om3Var.presentFragment(mj4Var);
                return;
            default:
                fm3Var.b.getMessagesController().X4(qi7Var, !z);
                return;
        }
    }

    public dm3(fm3 fm3Var, boolean z, qi7 qi7Var) {
        this.b = fm3Var;
        this.d = z;
        this.c = qi7Var;
    }
}
