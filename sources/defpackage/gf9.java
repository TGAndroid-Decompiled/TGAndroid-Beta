package defpackage;

import android.os.Looper;
public final class gf9 implements Runnable {
    public final byte a;
    public final hf9 b;

    public gf9(hf9 hf9Var, byte b) {
        this.a = b;
        this.b = hf9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hf9 hf9Var = this.b;
        switch (b) {
            case 0:
                f87 f87Var = hf9Var.x;
                gf9 gf9Var = hf9Var.s;
                if (gf9Var != null) {
                    hf9Var.cancelRunnable(gf9Var);
                    hf9Var.s = null;
                }
                hf9Var.cancelRunnable(f87Var);
                hf9Var.postRunnable(f87Var);
                return;
            case 1:
                hf9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            default:
                hf9Var.s = null;
                hf9Var.x.run();
                return;
        }
    }
}
