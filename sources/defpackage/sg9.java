package defpackage;

import android.content.Context;
public final class sg9 implements ug9 {
    public final Runnable a;
    public final b41 b;
    public final Context c;
    public final stb d;
    public final Runnable e;

    public sg9(Runnable runnable, b41 b41Var, Context context, stb stbVar, Runnable runnable2) {
        this.a = runnable;
        this.b = b41Var;
        this.c = context;
        this.d = stbVar;
        this.e = runnable2;
    }

    @Override
    public final void e() {
        ol.e3(new qg9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override
    public final void g() {
        ol.e3(new s49(this.a, this.b, (byte) 18), 200L);
    }

    @Override
    public final void j() {
        this.e.run();
    }
}
