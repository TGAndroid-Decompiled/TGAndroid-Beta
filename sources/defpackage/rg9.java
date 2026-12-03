package defpackage;

import android.content.Context;
public final class rg9 implements tg9 {
    public final Runnable a;
    public final b41 b;
    public final Context c;
    public final rtb d;
    public final Runnable e;

    public rg9(Runnable runnable, b41 b41Var, Context context, rtb rtbVar, Runnable runnable2) {
        this.a = runnable;
        this.b = b41Var;
        this.c = context;
        this.d = rtbVar;
        this.e = runnable2;
    }

    @Override
    public final void e() {
        ol.e3(new pg9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override
    public final void g() {
        ol.e3(new r49(this.a, this.b, (byte) 18), 200L);
    }

    @Override
    public final void j() {
        this.e.run();
    }
}
