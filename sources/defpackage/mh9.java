package defpackage;

import android.os.Looper;
public final class mh9 implements Runnable {
    public final byte a;
    public final nh9 b;

    public mh9(nh9 nh9Var, byte b) {
        this.a = b;
        this.b = nh9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nh9 nh9Var = this.b;
        switch (b) {
            case 0:
                q97 q97Var = nh9Var.x;
                mh9 mh9Var = nh9Var.s;
                if (mh9Var != null) {
                    nh9Var.cancelRunnable(mh9Var);
                    nh9Var.s = null;
                }
                nh9Var.cancelRunnable(q97Var);
                nh9Var.postRunnable(q97Var);
                return;
            case 1:
                nh9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            default:
                nh9Var.s = null;
                nh9Var.x.run();
                return;
        }
    }
}
