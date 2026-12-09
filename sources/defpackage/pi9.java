package defpackage;

import android.os.Looper;
public final class pi9 implements Runnable {
    public final byte a;
    public final qi9 b;

    public pi9(qi9 qi9Var, byte b) {
        this.a = b;
        this.b = qi9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qi9 qi9Var = this.b;
        switch (b) {
            case 0:
                va7 va7Var = qi9Var.x;
                pi9 pi9Var = qi9Var.s;
                if (pi9Var != null) {
                    qi9Var.cancelRunnable(pi9Var);
                    qi9Var.s = null;
                }
                qi9Var.cancelRunnable(va7Var);
                qi9Var.postRunnable(va7Var);
                return;
            case 1:
                qi9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            default:
                qi9Var.s = null;
                qi9Var.x.run();
                return;
        }
    }
}
