package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class v1d implements Runnable {
    public final byte a;
    public final w1d b;

    public v1d(w1d w1dVar, byte b) {
        this.a = b;
        this.b = w1dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w1d w1dVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, w1dVar.getResourceProvider(), w1dVar.getParentActivity());
                alertDialog$Builder.a.U = kh6.M0(2131742708, null);
                k10.u(null, 2131747497, alertDialog$Builder, null);
                return;
            default:
                w1dVar.d0();
                return;
        }
    }
}
