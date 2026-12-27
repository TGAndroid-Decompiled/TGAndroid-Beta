package defpackage;

import android.content.Context;
public final class qqh implements eqh {
    public final ff6 a;
    public final yph b;

    public qqh(Context context, yph yphVar) {
        this.b = yphVar;
        n81 n81Var = n81.e;
        s9e.b(context);
        q9e c = s9e.a().c(n81Var);
        if (n81.d.contains(new la4("json"))) {
            new ff6(new dah(c, (byte) 6));
        }
        this.a = new ff6(new dah(c, (byte) 7));
    }

    @Override
    public final void a(rz rzVar) {
        hc0 hc0Var;
        this.b.getClass();
        r9e r9eVar = (r9e) this.a.get();
        if (rzVar.b) {
            hc0Var = hc0.a(rzVar.k());
        } else {
            hc0Var = new hc0(null, rzVar.k(), q39.b, null);
        }
        r9eVar.a(hc0Var, new zwd((byte) 8));
    }
}
