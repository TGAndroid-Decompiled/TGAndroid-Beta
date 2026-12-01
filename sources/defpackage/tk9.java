package defpackage;

import android.os.SystemClock;
public final class tk9 implements Runnable {
    public final byte a;
    public final wk9 b;

    public tk9(wk9 wk9Var, byte b) {
        this.a = b;
        this.b = wk9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wk9 wk9Var = this.b;
        switch (b) {
            case 0:
                if (wk9Var.A2 >= 0) {
                    long uptimeMillis = (wk9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && wk9Var.isFocused()) {
                        wk9Var.postDelayed(this, uptimeMillis);
                        return;
                    }
                    int i = wk9Var.A2;
                    wk9Var.A2 = -1;
                    wk9Var.setInputType(i);
                    return;
                }
                return;
            default:
                if (ctb.f1()) {
                    wk9Var.postDelayed(this, 100L);
                    return;
                } else {
                    wk9Var.J();
                    return;
                }
        }
    }
}
