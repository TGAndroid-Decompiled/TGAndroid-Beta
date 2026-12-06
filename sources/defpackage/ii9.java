package defpackage;

import android.content.Context;
public final class ii9 implements ki9 {
    public final Runnable a;
    public final h41 b;
    public final Context c;
    public final nvb d;
    public final Runnable e;

    public ii9(Runnable runnable, h41 h41Var, Context context, nvb nvbVar, Runnable runnable2) {
        this.a = runnable;
        this.b = h41Var;
        this.c = context;
        this.d = nvbVar;
        this.e = runnable2;
    }

    @Override
    public final void d() {
        ul.f3(new gi9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override
    public final void f() {
        ul.f3(new zy8(this.a, this.b, (byte) 28), 200L);
    }

    @Override
    public final void j() {
        this.e.run();
    }
}
