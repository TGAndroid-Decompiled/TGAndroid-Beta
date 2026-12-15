package defpackage;

import android.content.Context;
public final class ik9 implements kk9 {
    public final Runnable a;
    public final m41 b;
    public final Context c;
    public final yxb d;
    public final Runnable e;

    public ik9(Runnable runnable, m41 m41Var, Context context, yxb yxbVar, Runnable runnable2) {
        this.a = runnable;
        this.b = m41Var;
        this.c = context;
        this.d = yxbVar;
        this.e = runnable2;
    }

    @Override
    public final void d() {
        bm.g3(new gk9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override
    public final void g() {
        bm.g3(new dk9(this.a, this.b, (byte) 2), 200L);
    }

    @Override
    public final void k() {
        this.e.run();
    }
}
