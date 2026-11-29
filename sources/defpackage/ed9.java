package defpackage;

import android.os.Looper;
public final class ed9 implements Runnable {
    public final byte a;
    public final fd9 b;

    public ed9(fd9 fd9Var, byte b) {
        this.a = b;
        this.b = fd9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fd9 fd9Var = this.b;
        switch (b) {
            case 0:
                pk7 pk7Var = fd9Var.x;
                ed9 ed9Var = fd9Var.s;
                if (ed9Var != null) {
                    fd9Var.cancelRunnable(ed9Var);
                    fd9Var.s = null;
                }
                fd9Var.cancelRunnable(pk7Var);
                fd9Var.postRunnable(pk7Var);
                return;
            case 1:
                fd9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            default:
                fd9Var.s = null;
                fd9Var.x.run();
                return;
        }
    }
}
