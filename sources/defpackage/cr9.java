package defpackage;

import android.os.Looper;
public final class cr9 implements Runnable {
    public final byte a;
    public final dr9 b;

    public cr9(dr9 dr9Var, byte b) {
        this.a = b;
        this.b = dr9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dr9 dr9Var = this.b;
        switch (b) {
            case 0:
                vj7 vj7Var = dr9Var.x;
                cr9 cr9Var = dr9Var.s;
                if (cr9Var != null) {
                    dr9Var.cancelRunnable(cr9Var);
                    dr9Var.s = null;
                }
                dr9Var.cancelRunnable(vj7Var);
                dr9Var.postRunnable(vj7Var);
                return;
            case 1:
                dr9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            default:
                dr9Var.s = null;
                dr9Var.x.run();
                return;
        }
    }
}
