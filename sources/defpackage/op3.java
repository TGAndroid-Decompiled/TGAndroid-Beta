package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.FiltersSetupActivity;
public final class op3 implements Runnable {
    public final byte a = 1;
    public final qp3 b;
    public final qp7 c;
    public final boolean d;

    public op3(qp3 qp3Var, qp7 qp7Var, boolean z) {
        this.b = qp3Var;
        this.c = qp7Var;
        this.d = z;
    }

    @Override
    public final void run() {
        e zn4Var;
        byte b = this.a;
        boolean z = this.d;
        qp7 qp7Var = this.c;
        qp3 qp3Var = this.b;
        switch (b) {
            case 0:
                zp3 zp3Var = qp3Var.b;
                if (z) {
                    zn4Var = new FiltersSetupActivity();
                } else {
                    zn4Var = new zn4(qp7Var, null);
                }
                zp3Var.presentFragment(zn4Var);
                return;
            default:
                qp3Var.b.getMessagesController().d5(qp7Var, !z);
                return;
        }
    }

    public op3(qp3 qp3Var, boolean z, qp7 qp7Var) {
        this.b = qp3Var;
        this.d = z;
        this.c = qp7Var;
    }
}
