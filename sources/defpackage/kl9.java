package defpackage;

import android.os.SystemClock;
public final class kl9 implements Runnable {
    public final byte a;
    public final nl9 b;

    public kl9(nl9 nl9Var, byte b) {
        this.a = b;
        this.b = nl9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nl9 nl9Var = this.b;
        switch (b) {
            case 0:
                if (nl9Var.A2 >= 0) {
                    long uptimeMillis = (nl9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && nl9Var.isFocused()) {
                        nl9Var.postDelayed(this, uptimeMillis);
                        return;
                    }
                    int i = nl9Var.A2;
                    nl9Var.A2 = -1;
                    nl9Var.setInputType(i);
                    return;
                }
                return;
            default:
                if (wtb.f1()) {
                    nl9Var.postDelayed(this, 100L);
                    return;
                } else {
                    nl9Var.K();
                    return;
                }
        }
    }
}
