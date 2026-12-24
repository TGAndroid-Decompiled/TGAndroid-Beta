package defpackage;

import android.content.Context;
public final class dwb extends fv5 {
    public final lwb a;

    public dwb(lwb lwbVar, Context context) {
        super(context);
        this.a = lwbVar;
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
