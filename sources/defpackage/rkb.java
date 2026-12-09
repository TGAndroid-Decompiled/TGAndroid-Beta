package defpackage;

import android.content.Context;
public final class rkb extends ho5 {
    public final zkb a;

    public rkb(zkb zkbVar, Context context) {
        super(context);
        this.a = zkbVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        k40 k40Var = this.a.G0;
        if (k40Var != null) {
            k40Var.m();
        }
    }
}
