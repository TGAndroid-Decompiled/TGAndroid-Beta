package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
public final class tp3 implements Runnable {
    public final byte a = 1;
    public final vp3 b;
    public final ip7 c;
    public final boolean d;

    public tp3(vp3 vp3Var, ip7 ip7Var, boolean z) {
        this.b = vp3Var;
        this.c = ip7Var;
        this.d = z;
    }

    @Override
    public final void run() {
        e eo4Var;
        byte b = this.a;
        boolean z = this.d;
        ip7 ip7Var = this.c;
        vp3 vp3Var = this.b;
        switch (b) {
            case 0:
                eq3 eq3Var = vp3Var.b;
                if (z) {
                    eo4Var = new FiltersSetupActivity();
                } else {
                    eo4Var = new eo4(ip7Var, null);
                }
                eq3Var.presentFragment(eo4Var);
                return;
            default:
                vp3Var.b.getMessagesController().c5(ip7Var, !z);
                return;
        }
    }

    public tp3(vp3 vp3Var, boolean z, ip7 ip7Var) {
        this.b = vp3Var;
        this.d = z;
        this.c = ip7Var;
    }
}
