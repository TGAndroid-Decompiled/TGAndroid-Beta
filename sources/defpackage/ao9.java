package defpackage;

import android.os.SystemClock;
public final class ao9 implements Runnable {
    public final byte a;
    public final do9 b;

    public ao9(do9 do9Var, byte b) {
        this.a = b;
        this.b = do9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        do9 do9Var = this.b;
        switch (b) {
            case 0:
                if (do9Var.D2 >= 0) {
                    long uptimeMillis = (do9Var.C2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && do9Var.isFocused()) {
                        do9Var.postDelayed(this, uptimeMillis);
                        return;
                    }
                    int i = do9Var.D2;
                    do9Var.D2 = -1;
                    do9Var.setInputType(i);
                    return;
                }
                return;
            default:
                if (aje.g1()) {
                    do9Var.postDelayed(this, 100L);
                    return;
                } else {
                    do9Var.K();
                    return;
                }
        }
    }
}
