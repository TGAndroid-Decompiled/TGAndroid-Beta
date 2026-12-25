package defpackage;

import android.content.Context;
public final class as9 implements cs9 {
    public final Runnable a;
    public final b61 b;
    public final Context c;
    public final z6c d;
    public final Runnable e;

    public as9(Runnable runnable, b61 b61Var, Context context, z6c z6cVar, Runnable runnable2) {
        this.a = runnable;
        this.b = b61Var;
        this.c = context;
        this.d = z6cVar;
        this.e = runnable2;
    }

    @Override
    public final void e() {
        cn.h3(new yr9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override
    public final void f() {
        cn.h3(new jg9(this.a, this.b, (byte) 16), 200L);
    }

    @Override
    public final void l() {
        this.e.run();
    }
}
