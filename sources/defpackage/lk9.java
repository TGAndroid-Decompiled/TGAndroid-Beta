package defpackage;

import android.content.Context;
public final class lk9 implements nk9 {
    public final Runnable a;
    public final m41 b;
    public final Context c;
    public final cyb d;
    public final Runnable e;

    public lk9(Runnable runnable, m41 m41Var, Context context, cyb cybVar, Runnable runnable2) {
        this.a = runnable;
        this.b = m41Var;
        this.c = context;
        this.d = cybVar;
        this.e = runnable2;
    }

    @Override
    public final void d() {
        bm.g3(new jk9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override
    public final void g() {
        bm.g3(new gk9(this.a, this.b, (byte) 2), 200L);
    }

    @Override
    public final void k() {
        this.e.run();
    }
}
