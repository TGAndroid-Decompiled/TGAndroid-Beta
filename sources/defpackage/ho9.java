package defpackage;

import android.view.View;
public final class ho9 implements Runnable {
    public final byte a;
    public final dp9 b;
    public final kl0 c;

    public ho9(dp9 dp9Var, kl0 kl0Var, byte b) {
        this.a = b;
        this.b = dp9Var;
        this.c = kl0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kl0 kl0Var = this.c;
        dp9 dp9Var = this.b;
        switch (b) {
            case 0:
                View I1 = dp9Var.I1(kl0Var);
                if (I1 instanceof zs9) {
                    zs9 zs9Var = (zs9) I1;
                    zs9Var.A();
                    zs9Var.getEditText().setSelection(0);
                    return;
                }
                return;
            case 1:
                dp9Var.f3(kl0Var);
                return;
            case 2:
                dp9Var.f3(kl0Var);
                return;
            case 3:
                dp9Var.g3(kl0Var);
                return;
            case 4:
                dp9Var.f3(kl0Var);
                return;
            default:
                dp9Var.f3(kl0Var);
                return;
        }
    }
}
