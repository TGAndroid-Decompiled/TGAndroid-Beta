package defpackage;

import androidx.appcompat.widget.Toolbar;
public final class l5c implements Runnable {
    public final byte a;
    public final Toolbar b;

    public l5c(Toolbar toolbar, byte b) {
        this.a = b;
        this.b = toolbar;
    }

    @Override
    public final void run() {
        q77 q77Var;
        byte b = this.a;
        Toolbar toolbar = this.b;
        switch (b) {
            case 0:
                n5c n5cVar = toolbar.f0;
                if (n5cVar == null) {
                    q77Var = null;
                } else {
                    q77Var = n5cVar.b;
                }
                if (q77Var != null) {
                    q77Var.collapseActionView();
                    return;
                }
                return;
            default:
                toolbar.m();
                return;
        }
    }
}
