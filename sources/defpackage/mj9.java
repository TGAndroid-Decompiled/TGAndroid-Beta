package defpackage;

import android.os.Looper;
public final class mj9 implements Runnable {
    public final byte a;
    public final nj9 b;

    public mj9(nj9 nj9Var, byte b) {
        this.a = b;
        this.b = nj9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nj9 nj9Var = this.b;
        switch (b) {
            case 0:
                hd7 hd7Var = nj9Var.x;
                mj9 mj9Var = nj9Var.s;
                if (mj9Var != null) {
                    nj9Var.cancelRunnable(mj9Var);
                    nj9Var.s = null;
                }
                nj9Var.cancelRunnable(hd7Var);
                nj9Var.postRunnable(hd7Var);
                return;
            case 1:
                nj9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            default:
                nj9Var.s = null;
                nj9Var.x.run();
                return;
        }
    }
}
