package defpackage;

import android.os.SystemClock;
public final class ji9 implements Runnable {
    public final byte a;
    public final mi9 b;

    public ji9(mi9 mi9Var, byte b) {
        this.a = b;
        this.b = mi9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mi9 mi9Var = this.b;
        switch (b) {
            case 0:
                if (mi9Var.A2 >= 0) {
                    long uptimeMillis = (mi9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && mi9Var.isFocused()) {
                        mi9Var.postDelayed(this, uptimeMillis);
                        return;
                    }
                    int i = mi9Var.A2;
                    mi9Var.A2 = -1;
                    mi9Var.setInputType(i);
                    return;
                }
                return;
            default:
                if (pqb.f1()) {
                    mi9Var.postDelayed(this, 100L);
                    return;
                } else {
                    mi9Var.J();
                    return;
                }
        }
    }
}
