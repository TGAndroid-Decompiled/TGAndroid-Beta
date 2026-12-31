package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class a2g implements Runnable {
    public final byte a;
    public final c2g b;

    public a2g(c2g c2gVar, byte b) {
        this.a = b;
        this.b = c2gVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c2g c2gVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, c2gVar.getResourceProvider(), c2gVar.getParentActivity());
                alertDialog$Builder.a.X = rf6.M0(2131742530, null);
                c50.v(null, 2131747363, alertDialog$Builder, null);
                return;
            default:
                c2gVar.k0();
                return;
        }
    }
}
