package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
public final class pk3 implements Runnable {
    public final byte a = 1;
    public final rk3 b;
    public final ee7 c;
    public final boolean d;

    public pk3(rk3 rk3Var, ee7 ee7Var, boolean z) {
        this.b = rk3Var;
        this.c = ee7Var;
        this.d = z;
    }

    @Override
    public final void run() {
        e rg4Var;
        byte b = this.a;
        boolean z = this.d;
        ee7 ee7Var = this.c;
        rk3 rk3Var = this.b;
        switch (b) {
            case 0:
                bl3 bl3Var = rk3Var.b;
                if (z) {
                    rg4Var = new FiltersSetupActivity();
                } else {
                    rg4Var = new rg4(ee7Var, null);
                }
                bl3Var.presentFragment(rg4Var);
                return;
            default:
                rk3Var.b.getMessagesController().X4(ee7Var, !z);
                return;
        }
    }

    public pk3(rk3 rk3Var, boolean z, ee7 ee7Var) {
        this.b = rk3Var;
        this.d = z;
        this.c = ee7Var;
    }
}
