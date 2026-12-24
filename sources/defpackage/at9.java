package defpackage;

import android.content.Context;
public final class at9 implements ct9 {
    public final Runnable a;
    public final d61 b;
    public final Context c;
    public final h8c d;
    public final Runnable e;

    public at9(Runnable runnable, d61 d61Var, Context context, h8c h8cVar, Runnable runnable2) {
        this.a = runnable;
        this.b = d61Var;
        this.c = context;
        this.d = h8cVar;
        this.e = runnable2;
    }

    @Override
    public final void e() {
        cn.h3(new ys9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override
    public final void f() {
        cn.h3(new bh9(this.a, this.b, (byte) 19), 200L);
    }

    @Override
    public final void l() {
        this.e.run();
    }
}
