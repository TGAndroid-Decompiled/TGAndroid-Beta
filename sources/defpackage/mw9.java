package defpackage;

import android.os.SystemClock;
public final class mw9 implements Runnable {
    public final byte a;
    public final pw9 b;

    public mw9(pw9 pw9Var, byte b) {
        this.a = b;
        this.b = pw9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pw9 pw9Var = this.b;
        switch (b) {
            case 0:
                if (pw9Var.D2 >= 0) {
                    long uptimeMillis = (pw9Var.C2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && pw9Var.isFocused()) {
                        pw9Var.postDelayed(this, uptimeMillis);
                        return;
                    }
                    int i = pw9Var.D2;
                    pw9Var.D2 = -1;
                    pw9Var.setInputType(i);
                    return;
                }
                return;
            default:
                if (d7c.g1()) {
                    pw9Var.postDelayed(this, 100L);
                    return;
                } else {
                    pw9Var.K();
                    return;
                }
        }
    }
}
