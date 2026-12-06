package defpackage;

import android.view.ViewGroup;
public final class ks3 implements Runnable {
    public final byte a;
    public final ls3 b;

    public ks3(ls3 ls3Var, byte b) {
        this.a = b;
        this.b = ls3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ls3 ls3Var = this.b;
        switch (b) {
            case 0:
                if (ls3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ls3Var.getParent()).removeView(ls3Var);
                    return;
                }
                return;
            default:
                ls3Var.a();
                return;
        }
    }
}
