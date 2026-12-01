package defpackage;

import android.os.Looper;
public final class ff9 implements Runnable {
    public final byte a;
    public final gf9 b;

    public ff9(gf9 gf9Var, byte b) {
        this.a = b;
        this.b = gf9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gf9 gf9Var = this.b;
        switch (b) {
            case 0:
                g87 g87Var = gf9Var.x;
                ff9 ff9Var = gf9Var.s;
                if (ff9Var != null) {
                    gf9Var.cancelRunnable(ff9Var);
                    gf9Var.s = null;
                }
                gf9Var.cancelRunnable(g87Var);
                gf9Var.postRunnable(g87Var);
                return;
            case 1:
                gf9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            default:
                gf9Var.s = null;
                gf9Var.x.run();
                return;
        }
    }
}
