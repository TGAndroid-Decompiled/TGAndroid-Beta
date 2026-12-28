package defpackage;

import android.os.Looper;
public final class ri9 implements Runnable {
    public final byte a;
    public final si9 b;

    public ri9(si9 si9Var, byte b) {
        this.a = b;
        this.b = si9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        si9 si9Var = this.b;
        switch (b) {
            case 0:
                bv6 bv6Var = si9Var.x;
                ri9 ri9Var = si9Var.s;
                if (ri9Var != null) {
                    si9Var.cancelRunnable(ri9Var);
                    si9Var.s = null;
                }
                si9Var.cancelRunnable(bv6Var);
                si9Var.postRunnable(bv6Var);
                return;
            case 1:
                si9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            default:
                si9Var.s = null;
                si9Var.x.run();
                return;
        }
    }
}
