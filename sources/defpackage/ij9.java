package defpackage;

import android.os.Looper;
public final class ij9 implements Runnable {
    public final byte a;
    public final jj9 b;

    public ij9(jj9 jj9Var, byte b) {
        this.a = b;
        this.b = jj9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jj9 jj9Var = this.b;
        switch (b) {
            case 0:
                dd7 dd7Var = jj9Var.x;
                ij9 ij9Var = jj9Var.s;
                if (ij9Var != null) {
                    jj9Var.cancelRunnable(ij9Var);
                    jj9Var.s = null;
                }
                jj9Var.cancelRunnable(dd7Var);
                jj9Var.postRunnable(dd7Var);
                return;
            case 1:
                jj9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            default:
                jj9Var.s = null;
                jj9Var.x.run();
                return;
        }
    }
}
