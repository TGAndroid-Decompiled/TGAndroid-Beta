package defpackage;

import android.view.ViewGroup;
public final class at3 implements Runnable {
    public final byte a;
    public final bt3 b;

    public at3(bt3 bt3Var, byte b) {
        this.a = b;
        this.b = bt3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bt3 bt3Var = this.b;
        switch (b) {
            case 0:
                if (bt3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) bt3Var.getParent()).removeView(bt3Var);
                    return;
                }
                return;
            default:
                bt3Var.a();
                return;
        }
    }
}
