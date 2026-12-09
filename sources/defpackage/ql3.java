package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
public final class ql3 implements Runnable {
    public final byte a = 1;
    public final sl3 b;
    public final di7 c;
    public final boolean d;

    public ql3(sl3 sl3Var, di7 di7Var, boolean z) {
        this.b = sl3Var;
        this.c = di7Var;
        this.d = z;
    }

    @Override
    public final void run() {
        e zi4Var;
        byte b = this.a;
        boolean z = this.d;
        di7 di7Var = this.c;
        sl3 sl3Var = this.b;
        switch (b) {
            case 0:
                bm3 bm3Var = sl3Var.b;
                if (z) {
                    zi4Var = new FiltersSetupActivity();
                } else {
                    zi4Var = new zi4(di7Var, null);
                }
                bm3Var.presentFragment(zi4Var);
                return;
            default:
                sl3Var.b.getMessagesController().X4(di7Var, !z);
                return;
        }
    }

    public ql3(sl3 sl3Var, boolean z, di7 di7Var) {
        this.b = sl3Var;
        this.d = z;
        this.c = di7Var;
    }
}
