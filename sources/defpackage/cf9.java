package defpackage;

import android.os.Looper;
public final class cf9 implements Runnable {
    public final byte a;
    public final df9 b;

    public cf9(df9 df9Var, byte b) {
        this.a = b;
        this.b = df9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        df9 df9Var = this.b;
        switch (b) {
            case 0:
                f87 f87Var = df9Var.x;
                cf9 cf9Var = df9Var.s;
                if (cf9Var != null) {
                    df9Var.cancelRunnable(cf9Var);
                    df9Var.s = null;
                }
                df9Var.cancelRunnable(f87Var);
                df9Var.postRunnable(f87Var);
                return;
            case 1:
                df9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            default:
                df9Var.s = null;
                df9Var.x.run();
                return;
        }
    }
}
