package defpackage;

import android.content.Context;
public final class qd9 implements sd9 {
    public final xn1 a;
    public final e31 b;
    public final Context c;
    public final f63 d;
    public final ugc e;

    public qd9(xn1 xn1Var, e31 e31Var, Context context, f63 f63Var, ugc ugcVar) {
        this.a = xn1Var;
        this.b = e31Var;
        this.c = context;
        this.d = f63Var;
        this.e = ugcVar;
    }

    @Override
    public final void d() {
        gl.e3(new od9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override
    public final void f() {
        gl.e3(new v19(this.a, this.b, (byte) 16), 200L);
    }

    @Override
    public final void i() {
        this.e.run();
    }
}
