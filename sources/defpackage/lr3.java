package defpackage;

import android.view.ViewGroup;
public final class lr3 implements Runnable {
    public final byte a;
    public final mr3 b;

    public lr3(mr3 mr3Var, byte b) {
        this.a = b;
        this.b = mr3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mr3 mr3Var = this.b;
        switch (b) {
            case 0:
                if (mr3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) mr3Var.getParent()).removeView(mr3Var);
                    return;
                }
                return;
            default:
                mr3Var.a();
                return;
        }
    }
}
