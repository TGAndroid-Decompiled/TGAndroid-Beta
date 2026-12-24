package defpackage;

import android.view.View;
public final class icd implements Runnable {
    public final byte a;
    public final mcd b;

    public icd(mcd mcdVar, byte b) {
        this.a = b;
        this.b = mcdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mcd mcdVar = this.b;
        switch (b) {
            case 0:
                sk2 sk2Var = mcdVar.a;
                if (sk2Var.getParent() instanceof View) {
                    ((View) sk2Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                mcdVar.v();
                return;
        }
    }
}
