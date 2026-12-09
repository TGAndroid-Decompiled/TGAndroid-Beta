package defpackage;

import android.os.SystemClock;
public final class vn9 implements Runnable {
    public final byte a;
    public final yn9 b;

    public vn9(yn9 yn9Var, byte b) {
        this.a = b;
        this.b = yn9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yn9 yn9Var = this.b;
        switch (b) {
            case 0:
                if (yn9Var.A2 >= 0) {
                    long uptimeMillis = (yn9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && yn9Var.isFocused()) {
                        yn9Var.postDelayed(this, uptimeMillis);
                        return;
                    }
                    int i = yn9Var.A2;
                    yn9Var.A2 = -1;
                    yn9Var.setInputType(i);
                    return;
                }
                return;
            default:
                if (nwb.h1()) {
                    yn9Var.postDelayed(this, 100L);
                    return;
                } else {
                    yn9Var.K();
                    return;
                }
        }
    }
}
