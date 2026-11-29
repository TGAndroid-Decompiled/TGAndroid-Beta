package defpackage;

import android.content.Context;
public final class be9 implements de9 {
    public final vo1 a;
    public final d41 b;
    public final Context c;
    public final e73 d;
    public final fhc e;

    public be9(vo1 vo1Var, d41 d41Var, Context context, e73 e73Var, fhc fhcVar) {
        this.a = vo1Var;
        this.b = d41Var;
        this.c = context;
        this.d = e73Var;
        this.e = fhcVar;
    }

    @Override
    public final void d() {
        hm.d3(new zd9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override
    public final void f() {
        hm.d3(new d29(this.a, this.b, (byte) 14), 200L);
    }

    @Override
    public final void i() {
        this.e.run();
    }
}
