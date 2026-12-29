package defpackage;

import android.content.Context;
public final class dmb extends jp5 {
    public final lmb a;

    public dmb(lmb lmbVar, Context context) {
        super(context);
        this.a = lmbVar;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        d50 d50Var = this.a.J0;
        if (d50Var != null) {
            d50Var.m();
        }
    }
}
