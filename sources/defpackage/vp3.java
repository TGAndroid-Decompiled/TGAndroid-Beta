package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
public final class vp3 implements Runnable {
    public final byte a = 1;
    public final xp3 b;
    public final vp7 c;
    public final boolean d;

    public vp3(xp3 xp3Var, vp7 vp7Var, boolean z) {
        this.b = xp3Var;
        this.c = vp7Var;
        this.d = z;
    }

    @Override
    public final void run() {
        e go4Var;
        byte b = this.a;
        boolean z = this.d;
        vp7 vp7Var = this.c;
        xp3 xp3Var = this.b;
        switch (b) {
            case 0:
                gq3 gq3Var = xp3Var.b;
                if (z) {
                    go4Var = new FiltersSetupActivity();
                } else {
                    go4Var = new go4(vp7Var, null);
                }
                gq3Var.presentFragment(go4Var);
                return;
            default:
                xp3Var.b.getMessagesController().b5(vp7Var, !z);
                return;
        }
    }

    public vp3(xp3 xp3Var, boolean z, vp7 vp7Var) {
        this.b = xp3Var;
        this.d = z;
        this.c = vp7Var;
    }
}
