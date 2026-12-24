package defpackage;

import android.content.Context;
public final class exf implements lwf {
    public final nf6 a;
    public final uvf b;

    public exf(Context context, uvf uvfVar) {
        this.b = uvfVar;
        t81 t81Var = t81.e;
        oqc.b(context);
        mqc c = oqc.a().c(t81Var);
        if (t81.d.contains(new ra4("json"))) {
            new nf6(new xqf(c, (byte) 4));
        }
        this.a = new nf6(new xqf(c, (byte) 5));
    }

    @Override
    public final void a(tz tzVar) {
        jc0 jc0Var;
        this.b.getClass();
        nqc nqcVar = (nqc) this.a.get();
        if (tzVar.b) {
            jc0Var = jc0.a(tzVar.l());
        } else {
            jc0Var = new jc0(null, tzVar.l(), v39.b, null);
        }
        nqcVar.a(jc0Var, new w5c((byte) 12));
    }
}
