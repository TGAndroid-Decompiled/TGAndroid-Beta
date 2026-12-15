package defpackage;

import android.content.Context;
public final class jk9 implements lk9 {
    public final Runnable a;
    public final m41 b;
    public final Context c;
    public final ayb d;
    public final Runnable e;

    public jk9(Runnable runnable, m41 m41Var, Context context, ayb aybVar, Runnable runnable2) {
        this.a = runnable;
        this.b = m41Var;
        this.c = context;
        this.d = aybVar;
        this.e = runnable2;
    }

    @Override
    public final void d() {
        bm.g3(new hk9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override
    public final void g() {
        bm.g3(new ek9(this.a, this.b, (byte) 2), 200L);
    }

    @Override
    public final void k() {
        this.e.run();
    }
}
