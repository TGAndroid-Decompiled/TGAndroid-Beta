package defpackage;

import android.os.Looper;
public final class lj9 implements Runnable {
    public final byte a;
    public final mj9 b;

    public lj9(mj9 mj9Var, byte b) {
        this.a = b;
        this.b = mj9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mj9 mj9Var = this.b;
        switch (b) {
            case 0:
                gd7 gd7Var = mj9Var.x;
                lj9 lj9Var = mj9Var.s;
                if (lj9Var != null) {
                    mj9Var.cancelRunnable(lj9Var);
                    mj9Var.s = null;
                }
                mj9Var.cancelRunnable(gd7Var);
                mj9Var.postRunnable(gd7Var);
                return;
            case 1:
                mj9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            default:
                mj9Var.s = null;
                mj9Var.x.run();
                return;
        }
    }
}
