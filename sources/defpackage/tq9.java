package defpackage;

import android.os.SystemClock;
public final class tq9 implements Runnable {
    public final byte a;
    public final wq9 b;

    public tq9(wq9 wq9Var, byte b) {
        this.a = b;
        this.b = wq9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wq9 wq9Var = this.b;
        switch (b) {
            case 0:
                if (wq9Var.A2 >= 0) {
                    long uptimeMillis = (wq9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && wq9Var.isFocused()) {
                        wq9Var.postDelayed(this, uptimeMillis);
                        return;
                    }
                    int i = wq9Var.A2;
                    wq9Var.A2 = -1;
                    wq9Var.setInputType(i);
                    return;
                }
                return;
            default:
                if (p0c.f1()) {
                    wq9Var.postDelayed(this, 100L);
                    return;
                } else {
                    wq9Var.K();
                    return;
                }
        }
    }
}
