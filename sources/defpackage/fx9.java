package defpackage;

import android.os.SystemClock;
public final class fx9 implements Runnable {
    public final byte a;
    public final ix9 b;

    public fx9(ix9 ix9Var, byte b) {
        this.a = b;
        this.b = ix9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ix9 ix9Var = this.b;
        switch (b) {
            case 0:
                if (ix9Var.D2 >= 0) {
                    long uptimeMillis = (ix9Var.C2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && ix9Var.isFocused()) {
                        ix9Var.postDelayed(this, uptimeMillis);
                        return;
                    }
                    int i = ix9Var.D2;
                    ix9Var.D2 = -1;
                    ix9Var.setInputType(i);
                    return;
                }
                return;
            default:
                if (ord.g1()) {
                    ix9Var.postDelayed(this, 100L);
                    return;
                } else {
                    ix9Var.K();
                    return;
                }
        }
    }
}
