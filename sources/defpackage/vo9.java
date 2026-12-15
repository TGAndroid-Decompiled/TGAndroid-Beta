package defpackage;

import android.os.SystemClock;
public final class vo9 implements Runnable {
    public final byte a;
    public final yo9 b;

    public vo9(yo9 yo9Var, byte b) {
        this.a = b;
        this.b = yo9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yo9 yo9Var = this.b;
        switch (b) {
            case 0:
                if (yo9Var.A2 >= 0) {
                    long uptimeMillis = (yo9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && yo9Var.isFocused()) {
                        yo9Var.postDelayed(this, uptimeMillis);
                        return;
                    }
                    int i = yo9Var.A2;
                    yo9Var.A2 = -1;
                    yo9Var.setInputType(i);
                    return;
                }
                return;
            default:
                if (cyb.f1()) {
                    yo9Var.postDelayed(this, 100L);
                    return;
                } else {
                    yo9Var.K();
                    return;
                }
        }
    }
}
