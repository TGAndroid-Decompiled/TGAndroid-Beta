package defpackage;

import androidx.appcompat.widget.Toolbar;
public final class fse implements Runnable {
    public final byte a;
    public final Toolbar b;

    public fse(Toolbar toolbar, byte b) {
        this.a = b;
        this.b = toolbar;
    }

    @Override
    public final void run() {
        n87 n87Var;
        byte b = this.a;
        Toolbar toolbar = this.b;
        switch (b) {
            case 0:
                hse hseVar = toolbar.i0;
                if (hseVar == null) {
                    n87Var = null;
                } else {
                    n87Var = hseVar.b;
                }
                if (n87Var != null) {
                    n87Var.collapseActionView();
                    return;
                }
                return;
            default:
                toolbar.m();
                return;
        }
    }
}
