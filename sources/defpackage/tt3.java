package defpackage;

import android.view.ViewGroup;
public final class tt3 implements Runnable {
    public final byte a;
    public final ut3 b;

    public tt3(ut3 ut3Var, byte b) {
        this.a = b;
        this.b = ut3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ut3 ut3Var = this.b;
        switch (b) {
            case 0:
                if (ut3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ut3Var.getParent()).removeView(ut3Var);
                    return;
                }
                return;
            default:
                ut3Var.a();
                return;
        }
    }
}
