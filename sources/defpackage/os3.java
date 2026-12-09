package defpackage;

import android.view.ViewGroup;
public final class os3 implements Runnable {
    public final byte a;
    public final ps3 b;

    public os3(ps3 ps3Var, byte b) {
        this.a = b;
        this.b = ps3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ps3 ps3Var = this.b;
        switch (b) {
            case 0:
                if (ps3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ps3Var.getParent()).removeView(ps3Var);
                    return;
                }
                return;
            default:
                ps3Var.a();
                return;
        }
    }
}
