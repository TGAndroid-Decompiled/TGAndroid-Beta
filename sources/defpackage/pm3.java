package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
public final class pm3 implements Runnable {
    public final byte a = 1;
    public final rm3 b;
    public final sj7 c;
    public final boolean d;

    public pm3(rm3 rm3Var, sj7 sj7Var, boolean z) {
        this.b = rm3Var;
        this.c = sj7Var;
        this.d = z;
    }

    @Override
    public final void run() {
        e ik4Var;
        byte b = this.a;
        boolean z = this.d;
        sj7 sj7Var = this.c;
        rm3 rm3Var = this.b;
        switch (b) {
            case 0:
                an3 an3Var = rm3Var.b;
                if (z) {
                    ik4Var = new FiltersSetupActivity();
                } else {
                    ik4Var = new ik4(sj7Var, null);
                }
                an3Var.presentFragment(ik4Var);
                return;
            default:
                rm3Var.b.getMessagesController().b5(sj7Var, !z);
                return;
        }
    }

    public pm3(rm3 rm3Var, boolean z, sj7 sj7Var) {
        this.b = rm3Var;
        this.d = z;
        this.c = sj7Var;
    }
}
