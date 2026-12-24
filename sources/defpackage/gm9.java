package defpackage;

import android.content.Context;
public final class gm9 implements im9 {
    public final Runnable a;
    public final j41 b;
    public final Context c;
    public final k0c d;
    public final Runnable e;

    public gm9(Runnable runnable, j41 j41Var, Context context, k0c k0cVar, Runnable runnable2) {
        this.a = runnable;
        this.b = j41Var;
        this.c = context;
        this.d = k0cVar;
        this.e = runnable2;
    }

    @Override
    public final void d() {
        bm.h3(new em9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override
    public final void g() {
        bm.h3(new yc9(this.a, this.b, (byte) 7), 200L);
    }

    @Override
    public final void l() {
        this.e.run();
    }
}
