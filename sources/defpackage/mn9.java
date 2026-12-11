package defpackage;

import android.os.SystemClock;
public final class mn9 implements Runnable {
    public final byte a;
    public final pn9 b;

    public mn9(pn9 pn9Var, byte b) {
        this.a = b;
        this.b = pn9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pn9 pn9Var = this.b;
        switch (b) {
            case 0:
                if (pn9Var.A2 >= 0) {
                    long uptimeMillis = (pn9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && pn9Var.isFocused()) {
                        pn9Var.postDelayed(this, uptimeMillis);
                        return;
                    }
                    int i = pn9Var.A2;
                    pn9Var.A2 = -1;
                    pn9Var.setInputType(i);
                    return;
                }
                return;
            default:
                if (jwb.h1()) {
                    pn9Var.postDelayed(this, 100L);
                    return;
                } else {
                    pn9Var.K();
                    return;
                }
        }
    }
}
