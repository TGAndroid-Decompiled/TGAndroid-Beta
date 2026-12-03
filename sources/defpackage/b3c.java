package defpackage;

import androidx.appcompat.widget.Toolbar;
public final class b3c implements Runnable {
    public final byte a;
    public final Toolbar b;

    public b3c(Toolbar toolbar, byte b) {
        this.a = b;
        this.b = toolbar;
    }

    @Override
    public final void run() {
        g67 g67Var;
        byte b = this.a;
        Toolbar toolbar = this.b;
        switch (b) {
            case 0:
                d3c d3cVar = toolbar.f0;
                if (d3cVar == null) {
                    g67Var = null;
                } else {
                    g67Var = d3cVar.b;
                }
                if (g67Var != null) {
                    g67Var.collapseActionView();
                    return;
                }
                return;
            default:
                toolbar.m();
                return;
        }
    }
}
