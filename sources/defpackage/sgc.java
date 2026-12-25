package defpackage;

import androidx.appcompat.widget.Toolbar;
public final class sgc implements Runnable {
    public final byte a;
    public final Toolbar b;

    public sgc(Toolbar toolbar, byte b) {
        this.a = b;
        this.b = toolbar;
    }

    @Override
    public final void run() {
        ff7 ff7Var;
        byte b = this.a;
        Toolbar toolbar = this.b;
        switch (b) {
            case 0:
                ugc ugcVar = toolbar.i0;
                if (ugcVar == null) {
                    ff7Var = null;
                } else {
                    ff7Var = ugcVar.b;
                }
                if (ff7Var != null) {
                    ff7Var.collapseActionView();
                    return;
                }
                return;
            default:
                toolbar.m();
                return;
        }
    }
}
