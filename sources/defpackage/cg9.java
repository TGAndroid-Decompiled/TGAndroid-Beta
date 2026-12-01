package defpackage;

import android.content.Context;
public final class cg9 implements eg9 {
    public final Runnable a;
    public final p31 b;
    public final Context c;
    public final atb d;
    public final Runnable e;

    public cg9(Runnable runnable, p31 p31Var, Context context, atb atbVar, Runnable runnable2) {
        this.a = runnable;
        this.b = p31Var;
        this.c = context;
        this.d = atbVar;
        this.e = runnable2;
    }

    @Override
    public final void e() {
        gl.e3(new ag9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override
    public final void g() {
        gl.e3(new b49(this.a, this.b, (byte) 18), 200L);
    }

    @Override
    public final void m() {
        this.e.run();
    }
}
