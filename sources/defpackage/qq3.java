package defpackage;

import android.view.ViewGroup;
public final class qq3 implements Runnable {
    public final byte a;
    public final rq3 b;

    public qq3(rq3 rq3Var, byte b) {
        this.a = b;
        this.b = rq3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rq3 rq3Var = this.b;
        switch (b) {
            case 0:
                if (rq3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) rq3Var.getParent()).removeView(rq3Var);
                    return;
                }
                return;
            default:
                rq3Var.a();
                return;
        }
    }
}
