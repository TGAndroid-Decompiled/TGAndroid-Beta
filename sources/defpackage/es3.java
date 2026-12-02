package defpackage;

import android.view.ViewGroup;
public final class es3 implements Runnable {
    public final byte a;
    public final fs3 b;

    public es3(fs3 fs3Var, byte b) {
        this.a = b;
        this.b = fs3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fs3 fs3Var = this.b;
        switch (b) {
            case 0:
                if (fs3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) fs3Var.getParent()).removeView(fs3Var);
                    return;
                }
                return;
            default:
                fs3Var.a();
                return;
        }
    }
}
