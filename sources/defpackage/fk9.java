package defpackage;

import android.content.Context;
public final class fk9 implements hk9 {
    public final Runnable a;
    public final m41 b;
    public final Context c;
    public final rxb d;
    public final Runnable e;

    public fk9(Runnable runnable, m41 m41Var, Context context, rxb rxbVar, Runnable runnable2) {
        this.a = runnable;
        this.b = m41Var;
        this.c = context;
        this.d = rxbVar;
        this.e = runnable2;
    }

    @Override
    public final void d() {
        bm.g3(new dk9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override
    public final void g() {
        bm.g3(new ak9(this.a, this.b, (byte) 1), 200L);
    }

    @Override
    public final void j() {
        this.e.run();
    }
}
