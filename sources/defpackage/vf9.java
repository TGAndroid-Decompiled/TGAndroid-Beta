package defpackage;

import android.os.Looper;
public final class vf9 implements Runnable {
    public final byte a;
    public final wf9 b;

    public vf9(wf9 wf9Var, byte b) {
        this.a = b;
        this.b = wf9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wf9 wf9Var = this.b;
        switch (b) {
            case 0:
                y87 y87Var = wf9Var.x;
                vf9 vf9Var = wf9Var.s;
                if (vf9Var != null) {
                    wf9Var.cancelRunnable(vf9Var);
                    wf9Var.s = null;
                }
                wf9Var.cancelRunnable(y87Var);
                wf9Var.postRunnable(y87Var);
                return;
            case 1:
                wf9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            default:
                wf9Var.s = null;
                wf9Var.x.run();
                return;
        }
    }
}
