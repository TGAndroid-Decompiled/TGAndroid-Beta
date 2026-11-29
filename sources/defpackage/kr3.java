package defpackage;

import android.view.ViewGroup;
public final class kr3 implements Runnable {
    public final byte a;
    public final lr3 b;

    public kr3(lr3 lr3Var, byte b) {
        this.a = b;
        this.b = lr3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lr3 lr3Var = this.b;
        switch (b) {
            case 0:
                if (lr3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) lr3Var.getParent()).removeView(lr3Var);
                    return;
                }
                return;
            default:
                lr3Var.a();
                return;
        }
    }
}
