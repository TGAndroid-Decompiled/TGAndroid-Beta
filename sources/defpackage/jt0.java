package defpackage;

import android.content.Context;
public final class jt0 implements yjf {
    public final bf a;
    public final Context b;
    public final int c;
    public final long d;
    public final aod e;
    public final wue f;
    public final hv0 g;
    public final p h;

    public jt0(bf bfVar, Context context, int i, long j, aod aodVar, wue wueVar, hv0 hv0Var, p pVar) {
        this.a = bfVar;
        this.b = context;
        this.c = i;
        this.d = j;
        this.e = aodVar;
        this.f = wueVar;
        this.g = hv0Var;
        this.h = pVar;
    }

    @Override
    public final void a(Object obj) {
        this.a.dismiss();
        new st0(this.b, this.c, this.d, this.e, null, (tcd) obj, this.f, this.g, this.h).show();
    }
}
