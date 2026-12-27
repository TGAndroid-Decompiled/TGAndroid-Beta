package defpackage;

import androidx.appcompat.widget.Toolbar;
public final class f1e implements Runnable {
    public final byte a;
    public final Toolbar b;

    public f1e(Toolbar toolbar, byte b) {
        this.a = b;
        this.b = toolbar;
    }

    @Override
    public final void run() {
        lf7 lf7Var;
        byte b = this.a;
        Toolbar toolbar = this.b;
        switch (b) {
            case 0:
                h1e h1eVar = toolbar.i0;
                if (h1eVar == null) {
                    lf7Var = null;
                } else {
                    lf7Var = h1eVar.b;
                }
                if (lf7Var != null) {
                    lf7Var.collapseActionView();
                    return;
                }
                return;
            default:
                toolbar.m();
                return;
        }
    }
}
