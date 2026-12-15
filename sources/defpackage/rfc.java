package defpackage;
public final class rfc {
    public final agc a;
    public final dgc b;

    public rfc(dgc dgcVar, agc agcVar) {
        this.b = dgcVar;
        this.a = agcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        dgc dgcVar = this.b;
        tfc tfcVar = dgcVar.n;
        if (z) {
            fg9 adapter = tfcVar.getAdapter();
            teb tebVar = dgcVar.w;
            if (adapter != tebVar) {
                tfcVar.setAdapter(tebVar);
            } else {
                return;
            }
        } else {
            fg9 adapter2 = tfcVar.getAdapter();
            cgc cgcVar = dgcVar.s;
            if (adapter2 != cgcVar) {
                tfcVar.setAdapter(cgcVar);
            } else {
                return;
            }
        }
        if (tfcVar.getAdapter().b() > 0) {
            dgcVar.r.h1(0, bm.M(58.0f) + (-tfcVar.getPaddingTop()) + dgcVar.F, false);
        }
    }
}
