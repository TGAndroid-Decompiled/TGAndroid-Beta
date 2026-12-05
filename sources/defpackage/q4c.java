package defpackage;

import androidx.appcompat.widget.Toolbar;
public final class q4c implements Runnable {
    public final byte a;
    public final Toolbar b;

    public q4c(Toolbar toolbar, byte b) {
        this.a = b;
        this.b = toolbar;
    }

    @Override
    public final void run() {
        s67 s67Var;
        byte b = this.a;
        Toolbar toolbar = this.b;
        switch (b) {
            case 0:
                s4c s4cVar = toolbar.f0;
                if (s4cVar == null) {
                    s67Var = null;
                } else {
                    s67Var = s4cVar.b;
                }
                if (s67Var != null) {
                    s67Var.collapseActionView();
                    return;
                }
                return;
            default:
                toolbar.m();
                return;
        }
    }
}
