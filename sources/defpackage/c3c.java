package defpackage;

import androidx.appcompat.widget.Toolbar;
public final class c3c implements Runnable {
    public final byte a;
    public final Toolbar b;

    public c3c(Toolbar toolbar, byte b) {
        this.a = b;
        this.b = toolbar;
    }

    @Override
    public final void run() {
        i67 i67Var;
        byte b = this.a;
        Toolbar toolbar = this.b;
        switch (b) {
            case 0:
                e3c e3cVar = toolbar.f0;
                if (e3cVar == null) {
                    i67Var = null;
                } else {
                    i67Var = e3cVar.b;
                }
                if (i67Var != null) {
                    i67Var.collapseActionView();
                    return;
                }
                return;
            default:
                toolbar.m();
                return;
        }
    }
}
