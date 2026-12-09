package defpackage;

import android.content.Context;
public final class mj9 implements oj9 {
    public final Runnable a;
    public final m41 b;
    public final Context c;
    public final iwb d;
    public final Runnable e;

    public mj9(Runnable runnable, m41 m41Var, Context context, iwb iwbVar, Runnable runnable2) {
        this.a = runnable;
        this.b = m41Var;
        this.c = context;
        this.d = iwbVar;
        this.e = runnable2;
    }

    @Override
    public final void d() {
        bm.g3(new kj9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override
    public final void f() {
        bm.g3(new hj9(this.a, this.b, (byte) 1), 200L);
    }

    @Override
    public final void j() {
        this.e.run();
    }
}
