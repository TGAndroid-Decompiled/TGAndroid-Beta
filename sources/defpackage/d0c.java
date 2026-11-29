package defpackage;

import androidx.appcompat.widget.Toolbar;
public final class d0c implements Runnable {
    public final byte a;
    public final Toolbar b;

    public d0c(Toolbar toolbar, byte b) {
        this.a = b;
        this.b = toolbar;
    }

    @Override
    public final void run() {
        h47 h47Var;
        byte b = this.a;
        Toolbar toolbar = this.b;
        switch (b) {
            case 0:
                f0c f0cVar = toolbar.f0;
                if (f0cVar == null) {
                    h47Var = null;
                } else {
                    h47Var = f0cVar.b;
                }
                if (h47Var != null) {
                    h47Var.collapseActionView();
                    return;
                }
                return;
            default:
                toolbar.m();
                return;
        }
    }
}
