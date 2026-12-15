package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
public final class cm3 implements Runnable {
    public final byte a = 1;
    public final em3 b;
    public final ni7 c;
    public final boolean d;

    public cm3(em3 em3Var, ni7 ni7Var, boolean z) {
        this.b = em3Var;
        this.c = ni7Var;
        this.d = z;
    }

    @Override
    public final void run() {
        e kj4Var;
        byte b = this.a;
        boolean z = this.d;
        ni7 ni7Var = this.c;
        em3 em3Var = this.b;
        switch (b) {
            case 0:
                nm3 nm3Var = em3Var.b;
                if (z) {
                    kj4Var = new FiltersSetupActivity();
                } else {
                    kj4Var = new kj4(ni7Var, null);
                }
                nm3Var.presentFragment(kj4Var);
                return;
            default:
                em3Var.b.getMessagesController().X4(ni7Var, !z);
                return;
        }
    }

    public cm3(em3 em3Var, boolean z, ni7 ni7Var) {
        this.b = em3Var;
        this.d = z;
        this.c = ni7Var;
    }
}
