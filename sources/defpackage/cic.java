package defpackage;

import androidx.appcompat.widget.Toolbar;
public final class cic implements Runnable {
    public final byte a;
    public final Toolbar b;

    public cic(Toolbar toolbar, byte b) {
        this.a = b;
        this.b = toolbar;
    }

    @Override
    public final void run() {
        uf7 uf7Var;
        byte b = this.a;
        Toolbar toolbar = this.b;
        switch (b) {
            case 0:
                eic eicVar = toolbar.i0;
                if (eicVar == null) {
                    uf7Var = null;
                } else {
                    uf7Var = eicVar.b;
                }
                if (uf7Var != null) {
                    uf7Var.collapseActionView();
                    return;
                }
                return;
            default:
                toolbar.m();
                return;
        }
    }
}
