package defpackage;

import android.view.ViewGroup;
public final class ct3 implements Runnable {
    public final byte a;
    public final dt3 b;

    public ct3(dt3 dt3Var, byte b) {
        this.a = b;
        this.b = dt3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dt3 dt3Var = this.b;
        switch (b) {
            case 0:
                if (dt3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) dt3Var.getParent()).removeView(dt3Var);
                    return;
                }
                return;
            default:
                dt3Var.a();
                return;
        }
    }
}
