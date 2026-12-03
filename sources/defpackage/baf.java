package defpackage;

import android.content.Context;
public final class baf implements x8f {
    public final g66 a;
    public final o7f b;

    public baf(Context context, o7f o7fVar) {
        this.b = o7fVar;
        p61 p61Var = p61.e;
        gbc.b(context);
        ebc c = gbc.a().c(p61Var);
        if (p61.d.contains(new r54("json"))) {
            new g66(new r9f(c, (byte) 0));
        }
        this.a = new g66(new r9f(c, (byte) 1));
    }

    @Override
    public final void a(ey eyVar) {
        na0 na0Var;
        this.b.getClass();
        fbc fbcVar = (fbc) this.a.get();
        if (eyVar.b) {
            na0Var = na0.a(eyVar.l());
        } else {
            na0Var = new na0(null, eyVar.l(), wr8.b, null);
        }
        fbcVar.a(na0Var, new knb((byte) 20));
    }
}
