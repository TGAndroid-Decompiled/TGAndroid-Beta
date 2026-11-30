package defpackage;

import android.content.Context;
public final class ueb extends tj5 {
    public final cfb a;

    public ueb(cfb cfbVar, Context context) {
        super(context);
        this.a = cfbVar;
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
