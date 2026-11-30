package defpackage;

import android.os.SystemClock;
public final class qj9 implements Runnable {
    public final byte a;
    public final tj9 b;

    public qj9(tj9 tj9Var, byte b) {
        this.a = b;
        this.b = tj9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tj9 tj9Var = this.b;
        switch (b) {
            case 0:
                if (tj9Var.A2 >= 0) {
                    long uptimeMillis = (tj9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && tj9Var.isFocused()) {
                        tj9Var.postDelayed(this, uptimeMillis);
                        return;
                    }
                    int i = tj9Var.A2;
                    tj9Var.A2 = -1;
                    tj9Var.setInputType(i);
                    return;
                }
                return;
            default:
                if (xrb.f1()) {
                    tj9Var.postDelayed(this, 100L);
                    return;
                } else {
                    tj9Var.J();
                    return;
                }
        }
    }
}
