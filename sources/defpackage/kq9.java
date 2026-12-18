package defpackage;

import android.os.Looper;
public final class kq9 implements Runnable {
    public final byte a;
    public final lq9 b;

    public kq9(lq9 lq9Var, byte b) {
        this.a = b;
        this.b = lq9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lq9 lq9Var = this.b;
        switch (b) {
            case 0:
                zi7 zi7Var = lq9Var.x;
                kq9 kq9Var = lq9Var.s;
                if (kq9Var != null) {
                    lq9Var.cancelRunnable(kq9Var);
                    lq9Var.s = null;
                }
                lq9Var.cancelRunnable(zi7Var);
                lq9Var.postRunnable(zi7Var);
                return;
            case 1:
                lq9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            default:
                lq9Var.s = null;
                lq9Var.x.run();
                return;
        }
    }
}
