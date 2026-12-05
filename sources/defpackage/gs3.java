package defpackage;

import android.view.ViewGroup;
public final class gs3 implements Runnable {
    public final byte a;
    public final hs3 b;

    public gs3(hs3 hs3Var, byte b) {
        this.a = b;
        this.b = hs3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hs3 hs3Var = this.b;
        switch (b) {
            case 0:
                if (hs3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) hs3Var.getParent()).removeView(hs3Var);
                    return;
                }
                return;
            default:
                hs3Var.a();
                return;
        }
    }
}
