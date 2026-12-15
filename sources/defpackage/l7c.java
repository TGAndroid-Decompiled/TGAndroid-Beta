package defpackage;

import androidx.appcompat.widget.Toolbar;
public final class l7c implements Runnable {
    public final byte a;
    public final Toolbar b;

    public l7c(Toolbar toolbar, byte b) {
        this.a = b;
        this.b = toolbar;
    }

    @Override
    public final void run() {
        o87 o87Var;
        byte b = this.a;
        Toolbar toolbar = this.b;
        switch (b) {
            case 0:
                n7c n7cVar = toolbar.f0;
                if (n7cVar == null) {
                    o87Var = null;
                } else {
                    o87Var = n7cVar.b;
                }
                if (o87Var != null) {
                    o87Var.collapseActionView();
                    return;
                }
                return;
            default:
                toolbar.m();
                return;
        }
    }
}
