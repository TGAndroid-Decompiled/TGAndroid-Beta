package defpackage;

import android.content.Context;
public final class fvb extends bv5 {
    public final nvb a;

    public fvb(nvb nvbVar, Context context) {
        super(context);
        this.a = nvbVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        u50 u50Var = this.a.J0;
        if (u50Var != null) {
            u50Var.m();
        }
    }
}
