package defpackage;

import android.content.Context;
public final class dj9 implements fj9 {
    public final Runnable a;
    public final m41 b;
    public final Context c;
    public final ewb d;
    public final Runnable e;

    public dj9(Runnable runnable, m41 m41Var, Context context, ewb ewbVar, Runnable runnable2) {
        this.a = runnable;
        this.b = m41Var;
        this.c = context;
        this.d = ewbVar;
        this.e = runnable2;
    }

    @Override
    public final void d() {
        am.g3(new bj9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override
    public final void f() {
        am.g3(new yi9(this.a, this.b, (byte) 1), 200L);
    }

    @Override
    public final void j() {
        this.e.run();
    }
}
