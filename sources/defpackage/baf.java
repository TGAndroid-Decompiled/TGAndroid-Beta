package defpackage;

import android.content.Context;
public final class baf implements x8f {
    public final e66 a;
    public final o7f b;

    public baf(Context context, o7f o7fVar) {
        this.b = o7fVar;
        o61 o61Var = o61.e;
        fbc.b(context);
        dbc c = fbc.a().c(o61Var);
        if (o61.d.contains(new q54("json"))) {
            new e66(new r9f(c, (byte) 0));
        }
        this.a = new e66(new r9f(c, (byte) 1));
    }

    @Override
    public final void a(dy dyVar) {
        ma0 ma0Var;
        this.b.getClass();
        ebc ebcVar = (ebc) this.a.get();
        if (dyVar.b) {
            ma0Var = ma0.a(dyVar.k());
        } else {
            ma0Var = new ma0(null, dyVar.k(), vr8.b, null);
        }
        ebcVar.a(ma0Var, new jnb((byte) 20));
    }
}
