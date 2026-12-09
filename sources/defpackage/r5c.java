package defpackage;

import androidx.appcompat.widget.Toolbar;
public final class r5c implements Runnable {
    public final byte a;
    public final Toolbar b;

    public r5c(Toolbar toolbar, byte b) {
        this.a = b;
        this.b = toolbar;
    }

    @Override
    public final void run() {
        c87 c87Var;
        byte b = this.a;
        Toolbar toolbar = this.b;
        switch (b) {
            case 0:
                t5c t5cVar = toolbar.f0;
                if (t5cVar == null) {
                    c87Var = null;
                } else {
                    c87Var = t5cVar.b;
                }
                if (c87Var != null) {
                    c87Var.collapseActionView();
                    return;
                }
                return;
            default:
                toolbar.m();
                return;
        }
    }
}
