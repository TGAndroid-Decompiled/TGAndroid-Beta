package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
public final class nk3 implements Runnable {
    public final byte a = 1;
    public final pk3 b;
    public final lf7 c;
    public final boolean d;

    public nk3(pk3 pk3Var, lf7 lf7Var, boolean z) {
        this.b = pk3Var;
        this.c = lf7Var;
        this.d = z;
    }

    @Override
    public final void run() {
        e mh4Var;
        byte b = this.a;
        boolean z = this.d;
        lf7 lf7Var = this.c;
        pk3 pk3Var = this.b;
        switch (b) {
            case 0:
                yk3 yk3Var = pk3Var.b;
                if (z) {
                    mh4Var = new FiltersSetupActivity();
                } else {
                    mh4Var = new mh4(lf7Var, null);
                }
                yk3Var.presentFragment(mh4Var);
                return;
            default:
                pk3Var.b.getMessagesController().W4(lf7Var, !z);
                return;
        }
    }

    public nk3(pk3 pk3Var, boolean z, lf7 lf7Var) {
        this.b = pk3Var;
        this.d = z;
        this.c = lf7Var;
    }
}
