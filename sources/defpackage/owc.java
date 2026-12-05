package defpackage;

import android.view.View;
public final class owc implements Runnable {
    public final byte a;
    public final twc b;

    public owc(twc twcVar, byte b) {
        this.a = b;
        this.b = twcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        twc twcVar = this.b;
        switch (b) {
            case 0:
                em1 em1Var = twcVar.a;
                if (em1Var.getParent() instanceof View) {
                    ((View) em1Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                twcVar.p();
                return;
        }
    }
}
