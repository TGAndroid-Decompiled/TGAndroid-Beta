package defpackage;

import androidx.appcompat.widget.Toolbar;
public final class n7c implements Runnable {
    public final byte a;
    public final Toolbar b;

    public n7c(Toolbar toolbar, byte b) {
        this.a = b;
        this.b = toolbar;
    }

    @Override
    public final void run() {
        p87 p87Var;
        byte b = this.a;
        Toolbar toolbar = this.b;
        switch (b) {
            case 0:
                p7c p7cVar = toolbar.f0;
                if (p7cVar == null) {
                    p87Var = null;
                } else {
                    p87Var = p7cVar.b;
                }
                if (p87Var != null) {
                    p87Var.collapseActionView();
                    return;
                }
                return;
            default:
                toolbar.m();
                return;
        }
    }
}
