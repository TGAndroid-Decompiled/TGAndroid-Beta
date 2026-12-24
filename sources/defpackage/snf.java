package defpackage;

import android.content.Context;
public final class snf implements anf {
    public final m96 a;
    public final jmf b;

    public snf(Context context, jmf jmfVar) {
        this.b = jmfVar;
        z61 z61Var = z61.e;
        iic.b(context);
        fic c = iic.a().c(z61Var);
        if (z61.d.contains(new m64("json"))) {
            new m96(new lhf(c, (byte) 4));
        }
        this.a = new m96(new lhf(c, (byte) 5));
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
        hicVar.a(ya0Var, new gic((byte) 0));
    }
}
