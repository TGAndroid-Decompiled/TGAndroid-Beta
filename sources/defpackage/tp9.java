package defpackage;

import android.os.SystemClock;
public final class tp9 implements Runnable {
    public final byte a;
    public final wp9 b;

    public tp9(wp9 wp9Var, byte b) {
        this.a = b;
        this.b = wp9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wp9 wp9Var = this.b;
        switch (b) {
            case 0:
                if (wp9Var.D2 >= 0) {
                    long uptimeMillis = (wp9Var.C2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && wp9Var.isFocused()) {
                        wp9Var.postDelayed(this, uptimeMillis);
                        return;
                    }
                    int i = wp9Var.D2;
                    wp9Var.D2 = -1;
                    wp9Var.setInputType(i);
                    return;
                }
                return;
            default:
                if (yle.g1()) {
                    wp9Var.postDelayed(this, 100L);
                    return;
                } else {
                    wp9Var.K();
                    return;
                }
        }
    }
}
