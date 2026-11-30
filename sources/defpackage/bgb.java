package defpackage;

import android.content.Context;
public final class bgb extends xk5 {
    public final jgb a;

    public bgb(jgb jgbVar, Context context) {
        super(context);
        this.a = jgbVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        c30 c30Var = this.a.G0;
        if (c30Var != null) {
            c30Var.m();
        }
    }
}
