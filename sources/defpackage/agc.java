package defpackage;
public final class agc {
    public final jgc a;
    public final mgc b;

    public agc(mgc mgcVar, jgc jgcVar) {
        this.b = mgcVar;
        this.a = jgcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        mgc mgcVar = this.b;
        cgc cgcVar = mgcVar.n;
        if (z) {
            jg9 adapter = cgcVar.getAdapter();
            yeb yebVar = mgcVar.w;
            if (adapter != yebVar) {
                cgcVar.setAdapter(yebVar);
            } else {
                return;
            }
        } else {
            jg9 adapter2 = cgcVar.getAdapter();
            lgc lgcVar = mgcVar.s;
            if (adapter2 != lgcVar) {
                cgcVar.setAdapter(lgcVar);
            } else {
                return;
            }
        }
        if (cgcVar.getAdapter().b() > 0) {
            mgcVar.r.h1(0, bm.M(58.0f) + (-cgcVar.getPaddingTop()) + mgcVar.F, false);
        }
    }
}
