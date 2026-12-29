package defpackage;

import android.os.Looper;
public final class jk9 implements Runnable {
    public final byte a;
    public final kk9 b;

    public jk9(kk9 kk9Var, byte b) {
        this.a = b;
        this.b = kk9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kk9 kk9Var = this.b;
        switch (b) {
            case 0:
                hw6 hw6Var = kk9Var.x;
                jk9 jk9Var = kk9Var.s;
                if (jk9Var != null) {
                    kk9Var.cancelRunnable(jk9Var);
                    kk9Var.s = null;
                }
                kk9Var.cancelRunnable(hw6Var);
                kk9Var.postRunnable(hw6Var);
                return;
            case 1:
                kk9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            default:
                kk9Var.s = null;
                kk9Var.x.run();
                return;
        }
    }
}
