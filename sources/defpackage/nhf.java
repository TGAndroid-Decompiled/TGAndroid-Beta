package defpackage;

import android.content.Context;
public final class nhf implements vgf {
    public final p66 a;
    public final egf b;

    public nhf(Context context, egf egfVar) {
        this.b = egfVar;
        p61 p61Var = p61.e;
        vcc.b(context);
        scc c = vcc.a().c(p61Var);
        if (p61.d.contains(new r54("json"))) {
            new p66(new gbf(c, (byte) 4));
        }
        this.a = new p66(new gbf(c, (byte) 5));
    }

    @Override
    public final void a(ey eyVar) {
        na0 na0Var;
        this.b.getClass();
        tcc tccVar = (tcc) this.a.get();
        if (eyVar.b) {
            na0Var = na0.a(eyVar.k());
        } else {
            na0Var = new na0(null, eyVar.k(), gt8.b, null);
        }
        tccVar.a(na0Var, new xob((byte) 27));
    }
}
