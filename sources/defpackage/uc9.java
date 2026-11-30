package defpackage;

import android.os.Looper;
public final class uc9 implements Runnable {
    public final byte a;
    public final vc9 b;

    public uc9(vc9 vc9Var, byte b) {
        this.a = b;
        this.b = vc9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vc9 vc9Var = this.b;
        switch (b) {
            case 0:
                uj7 uj7Var = vc9Var.x;
                uc9 uc9Var = vc9Var.s;
                if (uc9Var != null) {
                    vc9Var.cancelRunnable(uc9Var);
                    vc9Var.s = null;
                }
                vc9Var.cancelRunnable(uj7Var);
                vc9Var.postRunnable(uj7Var);
                return;
            case 1:
                vc9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            default:
                vc9Var.s = null;
                vc9Var.x.run();
                return;
        }
    }
}
