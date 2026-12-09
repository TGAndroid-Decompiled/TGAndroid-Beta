package defpackage;

import android.content.Context;
public final class pcf implements lbf {
    public final b86 a;
    public final daf b;

    public pcf(Context context, daf dafVar) {
        this.b = dafVar;
        z61 z61Var = z61.e;
        udc.b(context);
        sdc c = udc.a().c(z61Var);
        if (z61.d.contains(new z54("json"))) {
            new b86(new fcf(c, (byte) 0));
        }
        this.a = new b86(new fcf(c, (byte) 1));
    }

    @Override
    public final void a(oy oyVar) {
        xa0 xa0Var;
        this.b.getClass();
        tdc tdcVar = (tdc) this.a.get();
        if (oyVar.b) {
            xa0Var = xa0.a(oyVar.k());
        } else {
            xa0Var = new xa0(null, oyVar.k(), su8.b, null);
        }
        tdcVar.a(xa0Var, new bqb((byte) 26));
    }
}
