package defpackage;

import androidx.appcompat.widget.Toolbar;
public final class e7c implements Runnable {
    public final byte a;
    public final Toolbar b;

    public e7c(Toolbar toolbar, byte b) {
        this.a = b;
        this.b = toolbar;
    }

    @Override
    public final void run() {
        l87 l87Var;
        byte b = this.a;
        Toolbar toolbar = this.b;
        switch (b) {
            case 0:
                g7c g7cVar = toolbar.f0;
                if (g7cVar == null) {
                    l87Var = null;
                } else {
                    l87Var = g7cVar.b;
                }
                if (l87Var != null) {
                    l87Var.collapseActionView();
                    return;
                }
                return;
            default:
                toolbar.m();
                return;
        }
    }
}
