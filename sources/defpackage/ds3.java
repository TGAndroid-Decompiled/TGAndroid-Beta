package defpackage;

import android.view.ViewGroup;
public final class ds3 implements Runnable {
    public final byte a;
    public final es3 b;

    public ds3(es3 es3Var, byte b) {
        this.a = b;
        this.b = es3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        es3 es3Var = this.b;
        switch (b) {
            case 0:
                if (es3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) es3Var.getParent()).removeView(es3Var);
                    return;
                }
                return;
            default:
                es3Var.a();
                return;
        }
    }
}
