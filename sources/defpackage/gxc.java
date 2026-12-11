package defpackage;

import android.view.View;
public final class gxc implements Runnable {
    public final byte a;
    public final kxc b;

    public gxc(kxc kxcVar, byte b) {
        this.a = b;
        this.b = kxcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kxc kxcVar = this.b;
        switch (b) {
            case 0:
                mm1 mm1Var = kxcVar.a;
                if (mm1Var.getParent() instanceof View) {
                    ((View) mm1Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                kxcVar.p();
                return;
        }
    }
}
