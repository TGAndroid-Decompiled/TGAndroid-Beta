package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class c1d implements Runnable {
    public final byte a;
    public final d1d b;

    public c1d(d1d d1dVar, byte b) {
        this.a = b;
        this.b = d1dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d1d d1dVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, d1dVar.getResourceProvider(), d1dVar.getParentActivity());
                alertDialog$Builder.a.U = fg6.M0(2131742717, null);
                f10.u(null, 2131747506, alertDialog$Builder, null);
                return;
            default:
                d1dVar.d0();
                return;
        }
    }
}
