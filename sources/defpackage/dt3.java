package defpackage;

import android.view.ViewGroup;
public final class dt3 implements Runnable {
    public final byte a;
    public final et3 b;

    public dt3(et3 et3Var, byte b) {
        this.a = b;
        this.b = et3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        et3 et3Var = this.b;
        switch (b) {
            case 0:
                if (et3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) et3Var.getParent()).removeView(et3Var);
                    return;
                }
                return;
            default:
                et3Var.a();
                return;
        }
    }
}
