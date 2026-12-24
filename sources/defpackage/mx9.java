package defpackage;

import android.os.SystemClock;
public final class mx9 implements Runnable {
    public final byte a;
    public final px9 b;

    public mx9(px9 px9Var, byte b) {
        this.a = b;
        this.b = px9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        px9 px9Var = this.b;
        switch (b) {
            case 0:
                if (px9Var.D2 >= 0) {
                    long uptimeMillis = (px9Var.C2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && px9Var.isFocused()) {
                        px9Var.postDelayed(this, uptimeMillis);
                        return;
                    }
                    int i = px9Var.D2;
                    px9Var.D2 = -1;
                    px9Var.setInputType(i);
                    return;
                }
                return;
            default:
                if (l8c.g1()) {
                    px9Var.postDelayed(this, 100L);
                    return;
                } else {
                    px9Var.K();
                    return;
                }
        }
    }
}
