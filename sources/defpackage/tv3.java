package defpackage;

import android.view.ViewGroup;
public final class tv3 implements Runnable {
    public final byte a;
    public final uv3 b;

    public tv3(uv3 uv3Var, byte b) {
        this.a = b;
        this.b = uv3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uv3 uv3Var = this.b;
        switch (b) {
            case 0:
                if (uv3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) uv3Var.getParent()).removeView(uv3Var);
                    return;
                }
                return;
            default:
                uv3Var.a();
                return;
        }
    }
}
