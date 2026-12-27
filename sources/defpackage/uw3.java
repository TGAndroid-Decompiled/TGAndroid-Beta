package defpackage;

import android.view.ViewGroup;
public final class uw3 implements Runnable {
    public final byte a;
    public final vw3 b;

    public uw3(vw3 vw3Var, byte b) {
        this.a = b;
        this.b = vw3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vw3 vw3Var = this.b;
        switch (b) {
            case 0:
                if (vw3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) vw3Var.getParent()).removeView(vw3Var);
                    return;
                }
                return;
            default:
                vw3Var.a();
                return;
        }
    }
}
