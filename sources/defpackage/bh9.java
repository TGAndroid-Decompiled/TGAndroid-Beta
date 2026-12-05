package defpackage;

import android.os.Looper;
public final class bh9 implements Runnable {
    public final byte a;
    public final ch9 b;

    public bh9(ch9 ch9Var, byte b) {
        this.a = b;
        this.b = ch9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ch9 ch9Var = this.b;
        switch (b) {
            case 0:
                k97 k97Var = ch9Var.x;
                bh9 bh9Var = ch9Var.s;
                if (bh9Var != null) {
                    ch9Var.cancelRunnable(bh9Var);
                    ch9Var.s = null;
                }
                ch9Var.cancelRunnable(k97Var);
                ch9Var.postRunnable(k97Var);
                return;
            case 1:
                ch9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            default:
                ch9Var.s = null;
                ch9Var.x.run();
                return;
        }
    }
}
