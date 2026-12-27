package defpackage;

import android.content.Context;
public final class us9 implements ws9 {
    public final Runnable a;
    public final x51 b;
    public final Context c;
    public final krd d;
    public final Runnable e;

    public us9(Runnable runnable, x51 x51Var, Context context, krd krdVar, Runnable runnable2) {
        this.a = runnable;
        this.b = x51Var;
        this.c = context;
        this.d = krdVar;
        this.e = runnable2;
    }

    @Override
    public final void f() {
        an.i3(new ss9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override
    public final void j() {
        an.i3(new wg9(this.a, this.b, (byte) 19), 200L);
    }

    @Override
    public final void m() {
        this.e.run();
    }
}
