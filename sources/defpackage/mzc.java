package defpackage;

import android.view.View;
public final class mzc implements Runnable {
    public final byte a;
    public final qzc b;

    public mzc(qzc qzcVar, byte b) {
        this.a = b;
        this.b = qzcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qzc qzcVar = this.b;
        switch (b) {
            case 0:
                li2 li2Var = qzcVar.a;
                if (li2Var.getParent() instanceof View) {
                    ((View) li2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                qzcVar.v();
                return;
        }
    }
}
