package defpackage;

import android.view.ViewGroup;
public final class nq3 implements Runnable {
    public final byte a;
    public final oq3 b;

    public nq3(oq3 oq3Var, byte b) {
        this.a = b;
        this.b = oq3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oq3 oq3Var = this.b;
        switch (b) {
            case 0:
                if (oq3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) oq3Var.getParent()).removeView(oq3Var);
                    return;
                }
                return;
            default:
                oq3Var.a();
                return;
        }
    }
}
