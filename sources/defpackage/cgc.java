package defpackage;
public final class cgc {
    public final lgc a;
    public final ogc b;

    public cgc(ogc ogcVar, lgc lgcVar) {
        this.b = ogcVar;
        this.a = lgcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        ogc ogcVar = this.b;
        egc egcVar = ogcVar.n;
        if (z) {
            lg9 adapter = egcVar.getAdapter();
            afb afbVar = ogcVar.w;
            if (adapter != afbVar) {
                egcVar.setAdapter(afbVar);
            } else {
                return;
            }
        } else {
            lg9 adapter2 = egcVar.getAdapter();
            ngc ngcVar = ogcVar.s;
            if (adapter2 != ngcVar) {
                egcVar.setAdapter(ngcVar);
            } else {
                return;
            }
        }
        if (egcVar.getAdapter().b() > 0) {
            ogcVar.r.h1(0, bm.M(58.0f) + (-egcVar.getPaddingTop()) + ogcVar.F, false);
        }
    }
}
