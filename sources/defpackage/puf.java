package defpackage;

import android.content.Context;
public final class puf implements euf {
    public final y86 a;
    public final ytf b;

    public puf(Context context, ytf ytfVar) {
        this.b = ytfVar;
        c71 c71Var = c71.e;
        rfc.b(context);
        ofc c = rfc.a().c(c71Var);
        if (c71.d.contains(new o64("json"))) {
            new y86(new bef(c, (byte) 6));
        }
        this.a = new y86(new bef(c, (byte) 7));
    }

    @Override
    public final void a(oy oyVar) {
        ya0 ya0Var;
        this.b.getClass();
        qfc qfcVar = (qfc) this.a.get();
        if (oyVar.b) {
            ya0Var = ya0.a(oyVar.k());
        } else {
            ya0Var = new ya0(null, oyVar.k(), nv8.b, null);
        }
        qfcVar.a(ya0Var, new pfc((byte) 0));
    }
}
