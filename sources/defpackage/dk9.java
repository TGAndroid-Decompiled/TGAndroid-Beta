package defpackage;

import android.os.SystemClock;
public final class dk9 implements Runnable {
    public final byte a;
    public final gk9 b;

    public dk9(gk9 gk9Var, byte b) {
        this.a = b;
        this.b = gk9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gk9 gk9Var = this.b;
        switch (b) {
            case 0:
                if (gk9Var.D2 >= 0) {
                    long uptimeMillis = (gk9Var.C2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && gk9Var.isFocused()) {
                        gk9Var.postDelayed(this, uptimeMillis);
                        return;
                    }
                    int i = gk9Var.D2;
                    gk9Var.D2 = -1;
                    gk9Var.setInputType(i);
                    return;
                }
                return;
            default:
                if (ave.g1()) {
                    gk9Var.postDelayed(this, 100L);
                    return;
                } else {
                    gk9Var.K();
                    return;
                }
        }
    }
}
