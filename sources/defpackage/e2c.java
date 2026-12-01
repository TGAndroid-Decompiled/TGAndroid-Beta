package defpackage;

import androidx.appcompat.widget.Toolbar;
public final class e2c implements Runnable {
    public final byte a;
    public final Toolbar b;

    public e2c(Toolbar toolbar, byte b) {
        this.a = b;
        this.b = toolbar;
    }

    @Override
    public final void run() {
        n57 n57Var;
        byte b = this.a;
        Toolbar toolbar = this.b;
        switch (b) {
            case 0:
                g2c g2cVar = toolbar.f0;
                if (g2cVar == null) {
                    n57Var = null;
                } else {
                    n57Var = g2cVar.b;
                }
                if (n57Var != null) {
                    n57Var.collapseActionView();
                    return;
                }
                return;
            default:
                toolbar.m();
                return;
        }
    }
}
