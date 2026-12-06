package defpackage;

import android.os.SystemClock;
public final class bn9 implements Runnable {
    public final byte a;
    public final en9 b;

    public bn9(en9 en9Var, byte b) {
        this.a = b;
        this.b = en9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        en9 en9Var = this.b;
        switch (b) {
            case 0:
                if (en9Var.A2 >= 0) {
                    long uptimeMillis = (en9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && en9Var.isFocused()) {
                        en9Var.postDelayed(this, uptimeMillis);
                        return;
                    }
                    int i = en9Var.A2;
                    en9Var.A2 = -1;
                    en9Var.setInputType(i);
                    return;
                }
                return;
            default:
                if (svb.h1()) {
                    en9Var.postDelayed(this, 100L);
                    return;
                } else {
                    en9Var.K();
                    return;
                }
        }
    }
}
