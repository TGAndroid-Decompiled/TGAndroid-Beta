package defpackage;

import androidx.appcompat.widget.Toolbar;
public final class a1c implements Runnable {
    public final byte a;
    public final Toolbar b;

    public a1c(Toolbar toolbar, byte b) {
        this.a = b;
        this.b = toolbar;
    }

    @Override
    public final void run() {
        p47 p47Var;
        byte b = this.a;
        Toolbar toolbar = this.b;
        switch (b) {
            case 0:
                c1c c1cVar = toolbar.f0;
                if (c1cVar == null) {
                    p47Var = null;
                } else {
                    p47Var = c1cVar.b;
                }
                if (p47Var != null) {
                    p47Var.collapseActionView();
                    return;
                }
                return;
            default:
                toolbar.m();
                return;
        }
    }
}
