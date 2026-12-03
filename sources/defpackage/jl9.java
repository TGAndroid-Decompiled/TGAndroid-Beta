package defpackage;

import android.os.SystemClock;
public final class jl9 implements Runnable {
    public final byte a;
    public final ml9 b;

    public jl9(ml9 ml9Var, byte b) {
        this.a = b;
        this.b = ml9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ml9 ml9Var = this.b;
        switch (b) {
            case 0:
                if (ml9Var.A2 >= 0) {
                    long uptimeMillis = (ml9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && ml9Var.isFocused()) {
                        ml9Var.postDelayed(this, uptimeMillis);
                        return;
                    }
                    int i = ml9Var.A2;
                    ml9Var.A2 = -1;
                    ml9Var.setInputType(i);
                    return;
                }
                return;
            default:
                if (wtb.f1()) {
                    ml9Var.postDelayed(this, 100L);
                    return;
                } else {
                    ml9Var.K();
                    return;
                }
        }
    }
}
