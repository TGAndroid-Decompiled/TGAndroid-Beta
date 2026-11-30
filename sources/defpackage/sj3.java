package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
public final class sj3 implements Runnable {
    public final byte a = 1;
    public final uj3 b;
    public final id7 c;
    public final boolean d;

    public sj3(uj3 uj3Var, id7 id7Var, boolean z) {
        this.b = uj3Var;
        this.c = id7Var;
        this.d = z;
    }

    @Override
    public final void run() {
        e kg4Var;
        byte b = this.a;
        boolean z = this.d;
        id7 id7Var = this.c;
        uj3 uj3Var = this.b;
        switch (b) {
            case 0:
                dk3 dk3Var = uj3Var.b;
                if (z) {
                    kg4Var = new FiltersSetupActivity();
                } else {
                    kg4Var = new kg4(id7Var, null);
                }
                dk3Var.presentFragment(kg4Var);
                return;
            default:
                uj3Var.b.getMessagesController().W4(id7Var, !z);
                return;
        }
    }

    public sj3(uj3 uj3Var, boolean z, id7 id7Var) {
        this.b = uj3Var;
        this.d = z;
        this.c = id7Var;
    }
}
