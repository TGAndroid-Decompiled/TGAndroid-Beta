package defpackage;

import android.view.ViewGroup;
public final class fs3 implements Runnable {
    public final byte a;
    public final gs3 b;

    public fs3(gs3 gs3Var, byte b) {
        this.a = b;
        this.b = gs3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gs3 gs3Var = this.b;
        switch (b) {
            case 0:
                if (gs3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) gs3Var.getParent()).removeView(gs3Var);
                    return;
                }
                return;
            default:
                gs3Var.a();
                return;
        }
    }
}
