package defpackage;

import android.os.Looper;
public final class cs9 implements Runnable {
    public final byte a;
    public final ds9 b;

    public cs9(ds9 ds9Var, byte b) {
        this.a = b;
        this.b = ds9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ds9 ds9Var = this.b;
        switch (b) {
            case 0:
                kk7 kk7Var = ds9Var.x;
                cs9 cs9Var = ds9Var.s;
                if (cs9Var != null) {
                    ds9Var.cancelRunnable(cs9Var);
                    ds9Var.s = null;
                }
                ds9Var.cancelRunnable(kk7Var);
                ds9Var.postRunnable(kk7Var);
                return;
            case 1:
                ds9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            default:
                ds9Var.s = null;
                ds9Var.x.run();
                return;
        }
    }
}
