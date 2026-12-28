package defpackage;

import android.content.Context;
public final class ikb extends hp5 {
    public final qkb a;

    public ikb(qkb qkbVar, Context context) {
        super(context);
        this.a = qkbVar;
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
