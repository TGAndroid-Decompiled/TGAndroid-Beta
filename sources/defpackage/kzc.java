package defpackage;

import android.view.View;
public final class kzc implements Runnable {
    public final byte a;
    public final ozc b;

    public kzc(ozc ozcVar, byte b) {
        this.a = b;
        this.b = ozcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ozc ozcVar = this.b;
        switch (b) {
            case 0:
                li2 li2Var = ozcVar.a;
                if (li2Var.getParent() instanceof View) {
                    ((View) li2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                ozcVar.v();
                return;
        }
    }
}
