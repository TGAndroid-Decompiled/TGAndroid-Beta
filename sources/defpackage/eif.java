package defpackage;

import android.content.Context;
public final class eif implements mhf {
    public final z76 a;
    public final vgf b;

    public eif(Context context, vgf vgfVar) {
        this.b = vgfVar;
        z61 z61Var = z61.e;
        pdc.b(context);
        mdc c = pdc.a().c(z61Var);
        if (z61.d.contains(new x54("json"))) {
            new z76(new xbf(c, (byte) 4));
        }
        this.a = new z76(new xbf(c, (byte) 5));
    }

    @Override
    public final void a(ny nyVar) {
        xa0 xa0Var;
        this.b.getClass();
        ndc ndcVar = (ndc) this.a.get();
        if (nyVar.b) {
            xa0Var = xa0.a(nyVar.k());
        } else {
            xa0Var = new xa0(null, nyVar.k(), ju8.b, null);
        }
        ndcVar.a(xa0Var, new xpb((byte) 27));
    }
}
