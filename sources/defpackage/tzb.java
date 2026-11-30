package defpackage;

import androidx.appcompat.widget.Toolbar;
public final class tzb implements Runnable {
    public final byte a;
    public final Toolbar b;

    public tzb(Toolbar toolbar, byte b) {
        this.a = b;
        this.b = toolbar;
    }

    @Override
    public final void run() {
        n37 n37Var;
        byte b = this.a;
        Toolbar toolbar = this.b;
        switch (b) {
            case 0:
                vzb vzbVar = toolbar.f0;
                if (vzbVar == null) {
                    n37Var = null;
                } else {
                    n37Var = vzbVar.b;
                }
                if (n37Var != null) {
                    n37Var.collapseActionView();
                    return;
                }
                return;
            default:
                toolbar.m();
                return;
        }
    }
}
