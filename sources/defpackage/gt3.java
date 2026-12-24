package defpackage;

import android.view.ViewGroup;
public final class gt3 implements Runnable {
    public final byte a;
    public final ht3 b;

    public gt3(ht3 ht3Var, byte b) {
        this.a = b;
        this.b = ht3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ht3 ht3Var = this.b;
        switch (b) {
            case 0:
                if (ht3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ht3Var.getParent()).removeView(ht3Var);
                    return;
                }
                return;
            default:
                ht3Var.a();
                return;
        }
    }
}
