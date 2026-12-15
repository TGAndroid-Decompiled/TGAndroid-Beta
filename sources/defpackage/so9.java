package defpackage;

import android.os.SystemClock;
public final class so9 implements Runnable {
    public final byte a;
    public final vo9 b;

    public so9(vo9 vo9Var, byte b) {
        this.a = b;
        this.b = vo9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vo9 vo9Var = this.b;
        switch (b) {
            case 0:
                if (vo9Var.A2 >= 0) {
                    long uptimeMillis = (vo9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && vo9Var.isFocused()) {
                        vo9Var.postDelayed(this, uptimeMillis);
                        return;
                    }
                    int i = vo9Var.A2;
                    vo9Var.A2 = -1;
                    vo9Var.setInputType(i);
                    return;
                }
                return;
            default:
                if (vxb.f1()) {
                    vo9Var.postDelayed(this, 100L);
                    return;
                } else {
                    vo9Var.K();
                    return;
                }
        }
    }
}
