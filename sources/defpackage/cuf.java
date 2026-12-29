package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class cuf implements Runnable {
    public final byte a;
    public final euf b;

    public cuf(euf eufVar, byte b) {
        this.a = b;
        this.b = eufVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        euf eufVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, eufVar.getResourceProvider(), eufVar.getParentActivity());
                alertDialog$Builder.a.X = fj6.M0(2131742532, null);
                h50.v(null, 2131747363, alertDialog$Builder, null);
                return;
            default:
                eufVar.l0();
                return;
        }
    }
}
