package defpackage;

import android.content.Context;
public final class kkf implements sjf {
    public final a96 a;
    public final bjf b;

    public kkf(Context context, bjf bjfVar) {
        this.b = bjfVar;
        c71 c71Var = c71.e;
        tfc.b(context);
        qfc c = tfc.a().c(c71Var);
        if (c71.d.contains(new o64("json"))) {
            new a96(new def(c, (byte) 4));
        }
        this.a = new a96(new def(c, (byte) 5));
    }

    @Override
    public final void a(oy oyVar) {
        ya0 ya0Var;
        this.b.getClass();
        sfc sfcVar = (sfc) this.a.get();
        if (oyVar.b) {
            ya0Var = ya0.a(oyVar.k());
        } else {
            ya0Var = new ya0(null, oyVar.k(), pv8.b, null);
        }
        sfcVar.a(ya0Var, new rfc((byte) 0));
    }
}
