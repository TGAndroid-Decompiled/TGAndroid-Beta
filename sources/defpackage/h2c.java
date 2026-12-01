package defpackage;

import androidx.appcompat.widget.Toolbar;
public final class h2c implements Runnable {
    public final byte a;
    public final Toolbar b;

    public h2c(Toolbar toolbar, byte b) {
        this.a = b;
        this.b = toolbar;
    }

    @Override
    public final void run() {
        o57 o57Var;
        byte b = this.a;
        Toolbar toolbar = this.b;
        switch (b) {
            case 0:
                j2c j2cVar = toolbar.f0;
                if (j2cVar == null) {
                    o57Var = null;
                } else {
                    o57Var = j2cVar.b;
                }
                if (o57Var != null) {
                    o57Var.collapseActionView();
                    return;
                }
                return;
            default:
                toolbar.m();
                return;
        }
    }
}
