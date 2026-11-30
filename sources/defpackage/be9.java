package defpackage;

import android.os.Looper;
public final class be9 implements Runnable {
    public final byte a;
    public final ce9 b;

    public be9(ce9 ce9Var, byte b) {
        this.a = b;
        this.b = ce9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ce9 ce9Var = this.b;
        switch (b) {
            case 0:
                wk7 wk7Var = ce9Var.x;
                be9 be9Var = ce9Var.s;
                if (be9Var != null) {
                    ce9Var.cancelRunnable(be9Var);
                    ce9Var.s = null;
                }
                ce9Var.cancelRunnable(wk7Var);
                ce9Var.postRunnable(wk7Var);
                return;
            case 1:
                ce9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            default:
                ce9Var.s = null;
                ce9Var.x.run();
                return;
        }
    }
}
