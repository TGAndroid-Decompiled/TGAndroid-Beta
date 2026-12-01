package defpackage;

import android.os.SystemClock;
public final class uk9 implements Runnable {
    public final byte a;
    public final xk9 b;

    public uk9(xk9 xk9Var, byte b) {
        this.a = b;
        this.b = xk9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xk9 xk9Var = this.b;
        switch (b) {
            case 0:
                if (xk9Var.A2 >= 0) {
                    long uptimeMillis = (xk9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && xk9Var.isFocused()) {
                        xk9Var.postDelayed(this, uptimeMillis);
                        return;
                    }
                    int i = xk9Var.A2;
                    xk9Var.A2 = -1;
                    xk9Var.setInputType(i);
                    return;
                }
                return;
            default:
                if (etb.f1()) {
                    xk9Var.postDelayed(this, 100L);
                    return;
                } else {
                    xk9Var.J();
                    return;
                }
        }
    }
}
