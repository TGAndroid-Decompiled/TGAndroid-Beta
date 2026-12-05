package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class v0d implements Runnable {
    public final byte a;
    public final w0d b;

    public v0d(w0d w0dVar, byte b) {
        this.a = b;
        this.b = w0dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w0d w0dVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, w0dVar.getResourceProvider(), w0dVar.getParentActivity());
                alertDialog$Builder.a.U = ag6.M0(2131742716, null);
                a10.u(null, 2131747505, alertDialog$Builder, null);
                return;
            default:
                w0dVar.d0();
                return;
        }
    }
}
