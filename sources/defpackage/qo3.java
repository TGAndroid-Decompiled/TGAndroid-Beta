package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
public final class qo3 implements Runnable {
    public final byte a = 1;
    public final so3 b;
    public final ko7 c;
    public final boolean d;

    public qo3(so3 so3Var, ko7 ko7Var, boolean z) {
        this.b = so3Var;
        this.c = ko7Var;
        this.d = z;
    }

    @Override
    public final void run() {
        e bn4Var;
        byte b = this.a;
        boolean z = this.d;
        ko7 ko7Var = this.c;
        so3 so3Var = this.b;
        switch (b) {
            case 0:
                bp3 bp3Var = so3Var.b;
                if (z) {
                    bn4Var = new FiltersSetupActivity();
                } else {
                    bn4Var = new bn4(ko7Var, null);
                }
                bp3Var.presentFragment(bn4Var);
                return;
            default:
                so3Var.b.getMessagesController().X4(ko7Var, !z);
                return;
        }
    }

    public qo3(so3 so3Var, boolean z, ko7 ko7Var) {
        this.b = so3Var;
        this.d = z;
        this.c = ko7Var;
    }
}
