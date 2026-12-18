package defpackage;

import android.content.Context;
public final class ir9 implements kr9 {
    public final Runnable a;
    public final d51 b;
    public final Context c;
    public final f6c d;
    public final Runnable e;

    public ir9(Runnable runnable, d51 d51Var, Context context, f6c f6cVar, Runnable runnable2) {
        this.a = runnable;
        this.b = d51Var;
        this.c = context;
        this.d = f6cVar;
        this.e = runnable2;
    }

    @Override
    public final void b() {
        cm.g3(new gr9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override
    public final void e() {
        cm.g3(new of9(this.a, this.b, (byte) 15), 200L);
    }

    @Override
    public final void o() {
        this.e.run();
    }
}
