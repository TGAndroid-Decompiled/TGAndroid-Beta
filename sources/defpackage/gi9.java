package defpackage;

import android.os.Looper;
public final class gi9 implements Runnable {
    public final byte a;
    public final hi9 b;

    public gi9(hi9 hi9Var, byte b) {
        this.a = b;
        this.b = hi9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hi9 hi9Var = this.b;
        switch (b) {
            case 0:
                ic7 ic7Var = hi9Var.x;
                gi9 gi9Var = hi9Var.s;
                if (gi9Var != null) {
                    hi9Var.cancelRunnable(gi9Var);
                    hi9Var.s = null;
                }
                hi9Var.cancelRunnable(ic7Var);
                hi9Var.postRunnable(ic7Var);
                return;
            case 1:
                hi9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            default:
                hi9Var.s = null;
                hi9Var.x.run();
                return;
        }
    }
}
