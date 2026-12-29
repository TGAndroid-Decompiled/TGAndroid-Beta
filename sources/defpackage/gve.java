package defpackage;

import androidx.appcompat.widget.Toolbar;
public final class gve implements Runnable {
    public final byte a;
    public final Toolbar b;

    public gve(Toolbar toolbar, byte b) {
        this.a = b;
        this.b = toolbar;
    }

    @Override
    public final void run() {
        t97 t97Var;
        byte b = this.a;
        Toolbar toolbar = this.b;
        switch (b) {
            case 0:
                ive iveVar = toolbar.i0;
                if (iveVar == null) {
                    t97Var = null;
                } else {
                    t97Var = iveVar.b;
                }
                if (t97Var != null) {
                    t97Var.collapseActionView();
                    return;
                }
                return;
            default:
                toolbar.m();
                return;
        }
    }
}
