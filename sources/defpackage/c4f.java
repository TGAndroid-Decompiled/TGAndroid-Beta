package defpackage;

import androidx.appcompat.widget.Toolbar;
public final class c4f implements Runnable {
    public final byte a;
    public final Toolbar b;

    public c4f(Toolbar toolbar, byte b) {
        this.a = b;
        this.b = toolbar;
    }

    @Override
    public final void run() {
        t57 t57Var;
        byte b = this.a;
        Toolbar toolbar = this.b;
        switch (b) {
            case 0:
                e4f e4fVar = toolbar.i0;
                if (e4fVar == null) {
                    t57Var = null;
                } else {
                    t57Var = e4fVar.b;
                }
                if (t57Var != null) {
                    t57Var.collapseActionView();
                    return;
                }
                return;
            default:
                toolbar.m();
                return;
        }
    }
}
