package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class m1d implements Runnable {
    public final byte a;
    public final n1d b;

    public m1d(n1d n1dVar, byte b) {
        this.a = b;
        this.b = n1dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n1d n1dVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, n1dVar.getResourceProvider(), n1dVar.getParentActivity());
                alertDialog$Builder.a.U = jh6.M0(2131742694, null);
                j10.u(null, 2131747489, alertDialog$Builder, null);
                return;
            default:
                n1dVar.e0();
                return;
        }
    }
}
