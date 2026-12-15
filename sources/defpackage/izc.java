package defpackage;

import android.view.View;
public final class izc implements Runnable {
    public final byte a;
    public final mzc b;

    public izc(mzc mzcVar, byte b) {
        this.a = b;
        this.b = mzcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mzc mzcVar = this.b;
        switch (b) {
            case 0:
                li2 li2Var = mzcVar.a;
                if (li2Var.getParent() instanceof View) {
                    ((View) li2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                mzcVar.v();
                return;
        }
    }
}
