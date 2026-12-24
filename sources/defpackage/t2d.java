package defpackage;

import android.view.View;
public final class t2d implements Runnable {
    public final byte a;
    public final x2d b;

    public t2d(x2d x2dVar, byte b) {
        this.a = b;
        this.b = x2dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x2d x2dVar = this.b;
        switch (b) {
            case 0:
                li2 li2Var = x2dVar.a;
                if (li2Var.getParent() instanceof View) {
                    ((View) li2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                x2dVar.v();
                return;
        }
    }
}
