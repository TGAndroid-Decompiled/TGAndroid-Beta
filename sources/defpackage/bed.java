package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class bed implements Runnable {
    public final byte a;
    public final ced b;

    public bed(ced cedVar, byte b) {
        this.a = b;
        this.b = cedVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ced cedVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cedVar.getResourceProvider(), cedVar.getParentActivity());
                alertDialog$Builder.a.X = on6.M0(2131742640, null);
                y40.v(null, 2131747437, alertDialog$Builder, null);
                return;
            default:
                cedVar.k0();
                return;
        }
    }
}
