package defpackage;

import android.view.ViewGroup;
public final class st3 implements Runnable {
    public final byte a;
    public final tt3 b;

    public st3(tt3 tt3Var, byte b) {
        this.a = b;
        this.b = tt3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tt3 tt3Var = this.b;
        switch (b) {
            case 0:
                if (tt3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) tt3Var.getParent()).removeView(tt3Var);
                    return;
                }
                return;
            default:
                tt3Var.a();
                return;
        }
    }
}
