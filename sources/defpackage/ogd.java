package defpackage;

import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class ogd implements Runnable {
    public final byte a;
    public final pgd b;

    public ogd(pgd pgdVar, byte b) {
        this.a = b;
        this.b = pgdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pgd pgdVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pgdVar.getResourceProvider(), pgdVar.getParentActivity());
                alertDialog$Builder.a.X = xo6.M0(2131742564, null);
                y50.v(null, 2131747393, alertDialog$Builder, null);
                return;
            default:
                pgdVar.k0();
                return;
        }
    }
}
