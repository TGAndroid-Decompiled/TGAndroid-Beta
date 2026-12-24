package defpackage;

import android.os.Looper;
public final class jl9 implements Runnable {
    public final byte a;
    public final kl9 b;

    public jl9(kl9 kl9Var, byte b) {
        this.a = b;
        this.b = kl9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kl9 kl9Var = this.b;
        switch (b) {
            case 0:
                ke7 ke7Var = kl9Var.x;
                jl9 jl9Var = kl9Var.s;
                if (jl9Var != null) {
                    kl9Var.cancelRunnable(jl9Var);
                    kl9Var.s = null;
                }
                kl9Var.cancelRunnable(ke7Var);
                kl9Var.postRunnable(ke7Var);
                return;
            case 1:
                kl9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            default:
                kl9Var.s = null;
                kl9Var.x.run();
                return;
        }
    }
}
