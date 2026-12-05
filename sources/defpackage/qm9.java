package defpackage;

import android.os.SystemClock;
public final class qm9 implements Runnable {
    public final byte a;
    public final tm9 b;

    public qm9(tm9 tm9Var, byte b) {
        this.a = b;
        this.b = tm9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tm9 tm9Var = this.b;
        switch (b) {
            case 0:
                if (tm9Var.A2 >= 0) {
                    long uptimeMillis = (tm9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && tm9Var.isFocused()) {
                        tm9Var.postDelayed(this, uptimeMillis);
                        return;
                    }
                    int i = tm9Var.A2;
                    tm9Var.A2 = -1;
                    tm9Var.setInputType(i);
                    return;
                }
                return;
            default:
                if (lvb.f1()) {
                    tm9Var.postDelayed(this, 100L);
                    return;
                } else {
                    tm9Var.K();
                    return;
                }
        }
    }
}
