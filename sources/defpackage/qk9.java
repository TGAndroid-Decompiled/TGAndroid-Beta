package defpackage;

import android.os.SystemClock;
public final class qk9 implements Runnable {
    public final byte a;
    public final tk9 b;

    public qk9(tk9 tk9Var, byte b) {
        this.a = b;
        this.b = tk9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tk9 tk9Var = this.b;
        switch (b) {
            case 0:
                if (tk9Var.A2 >= 0) {
                    long uptimeMillis = (tk9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && tk9Var.isFocused()) {
                        tk9Var.postDelayed(this, uptimeMillis);
                        return;
                    }
                    int i = tk9Var.A2;
                    tk9Var.A2 = -1;
                    tk9Var.setInputType(i);
                    return;
                }
                return;
            default:
                if (zsb.f1()) {
                    tk9Var.postDelayed(this, 100L);
                    return;
                } else {
                    tk9Var.J();
                    return;
                }
        }
    }
}
