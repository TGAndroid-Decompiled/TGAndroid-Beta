package defpackage;

import android.os.Looper;
public final class oj9 implements Runnable {
    public final byte a;
    public final pj9 b;

    public oj9(pj9 pj9Var, byte b) {
        this.a = b;
        this.b = pj9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pj9 pj9Var = this.b;
        switch (b) {
            case 0:
                jd7 jd7Var = pj9Var.x;
                oj9 oj9Var = pj9Var.s;
                if (oj9Var != null) {
                    pj9Var.cancelRunnable(oj9Var);
                    pj9Var.s = null;
                }
                pj9Var.cancelRunnable(jd7Var);
                pj9Var.postRunnable(jd7Var);
                return;
            case 1:
                pj9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            default:
                pj9Var.s = null;
                pj9Var.x.run();
                return;
        }
    }
}
