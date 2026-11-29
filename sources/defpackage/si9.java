package defpackage;

import android.os.SystemClock;
public final class si9 implements Runnable {
    public final byte a;
    public final vi9 b;

    public si9(vi9 vi9Var, byte b) {
        this.a = b;
        this.b = vi9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vi9 vi9Var = this.b;
        switch (b) {
            case 0:
                if (vi9Var.A2 >= 0) {
                    long uptimeMillis = (vi9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && vi9Var.isFocused()) {
                        vi9Var.postDelayed(this, uptimeMillis);
                        return;
                    }
                    int i = vi9Var.A2;
                    vi9Var.A2 = -1;
                    vi9Var.setInputType(i);
                    return;
                }
                return;
            default:
                if (brb.f1()) {
                    vi9Var.postDelayed(this, 100L);
                    return;
                } else {
                    vi9Var.J();
                    return;
                }
        }
    }
}
