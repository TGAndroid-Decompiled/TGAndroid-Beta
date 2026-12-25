package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ffd implements Runnable {
    public final byte a;
    public final hfd b;

    public ffd(hfd hfdVar, byte b) {
        this.a = b;
        this.b = hfdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hfd hfdVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hfdVar.getResourceProvider(), hfdVar.getParentActivity());
                alertDialog$Builder.a.X = uo6.M0(2131742567, null);
                y50.v(null, 2131747396, alertDialog$Builder, null);
                return;
            default:
                hfdVar.k0();
                return;
        }
    }
}
