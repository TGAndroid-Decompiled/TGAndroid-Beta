package defpackage;

import android.content.Context;
public final class ut0 implements d8f {
    public final ze a;
    public final Context b;
    public final int c;
    public final long d;
    public final xcd e;
    public final wie f;
    public final sv0 g;
    public final p h;

    public ut0(ze zeVar, Context context, int i, long j, xcd xcdVar, wie wieVar, sv0 sv0Var, p pVar) {
        this.a = zeVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = xcdVar;
        this.f = wieVar;
        this.g = sv0Var;
        this.h = pVar;
    }

    @Override
    public final void a(Object obj) {
        this.a.dismiss();
        new du0(this.b, this.c, this.d, this.e, null, (j2d) obj, this.f, this.g, this.h).show();
    }
}
