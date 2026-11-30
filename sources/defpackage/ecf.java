package defpackage;

import android.content.Context;
public final class ecf implements lbf {
    public final k36 a;
    public final vaf b;

    public ecf(Context context, vaf vafVar) {
        this.b = vafVar;
        r51 r51Var = r51.e;
        y7c.b(context);
        w7c c = y7c.a().c(r51Var);
        if (r51.d.contains(new w34("json"))) {
            new k36(new x5f(c, (byte) 4));
        }
        this.a = new k36(new x5f(c, (byte) 5));
    }

    @Override
    public final void a(qx qxVar) {
        p90 p90Var;
        this.b.getClass();
        x7c x7cVar = (x7c) this.a.get();
        if (qxVar.b) {
            p90Var = p90.a(qxVar.k());
        } else {
            p90Var = new p90(null, qxVar.k(), uo8.b, null);
        }
        x7cVar.a(p90Var, new wtb((byte) 10));
    }
}
