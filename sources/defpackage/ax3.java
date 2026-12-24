package defpackage;

import android.view.ViewGroup;
public final class ax3 implements Runnable {
    public final byte a;
    public final bx3 b;

    public ax3(bx3 bx3Var, byte b) {
        this.a = b;
        this.b = bx3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bx3 bx3Var = this.b;
        switch (b) {
            case 0:
                if (bx3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) bx3Var.getParent()).removeView(bx3Var);
                    return;
                }
                return;
            default:
                bx3Var.a();
                return;
        }
    }
}
