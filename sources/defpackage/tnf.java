package defpackage;

import android.content.Context;
public final class tnf implements bnf {
    public final m96 a;
    public final kmf b;

    public tnf(Context context, kmf kmfVar) {
        this.b = kmfVar;
        z61 z61Var = z61.e;
        iic.b(context);
        gic c = iic.a().c(z61Var);
        if (z61.d.contains(new m64("json"))) {
            new m96(new mhf(c, (byte) 4));
        }
        this.a = new m96(new mhf(c, (byte) 5));
    }

    @Override
    public final void a(oy oyVar) {
        ya0 ya0Var;
        this.b.getClass();
        hic hicVar = (hic) this.a.get();
        if (oyVar.b) {
            ya0Var = ya0.a(oyVar.k());
        } else {
            ya0Var = new ya0(null, oyVar.k(), fx8.b, null);
        }
        hicVar.a(ya0Var, new xhc((byte) 1));
    }
}
