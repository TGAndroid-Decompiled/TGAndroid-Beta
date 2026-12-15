package defpackage;

import androidx.appcompat.widget.Toolbar;
public final class p7c implements Runnable {
    public final byte a;
    public final Toolbar b;

    public p7c(Toolbar toolbar, byte b) {
        this.a = b;
        this.b = toolbar;
    }

    @Override
    public final void run() {
        r87 r87Var;
        byte b = this.a;
        Toolbar toolbar = this.b;
        switch (b) {
            case 0:
                r7c r7cVar = toolbar.f0;
                if (r7cVar == null) {
                    r87Var = null;
                } else {
                    r87Var = r7cVar.b;
                }
                if (r87Var != null) {
                    r87Var.collapseActionView();
                    return;
                }
                return;
            default:
                toolbar.m();
                return;
        }
    }
}
