package defpackage;
public final class obc {
    public final xbc a;
    public final acc b;

    public obc(acc accVar, xbc xbcVar) {
        this.b = accVar;
        this.a = xbcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        acc accVar = this.b;
        qbc qbcVar = accVar.n;
        if (z) {
            rc9 adapter = qbcVar.getAdapter();
            tab tabVar = accVar.w;
            if (adapter != tabVar) {
                qbcVar.setAdapter(tabVar);
            } else {
                return;
            }
        } else {
            rc9 adapter2 = qbcVar.getAdapter();
            zbc zbcVar = accVar.s;
            if (adapter2 != zbcVar) {
                qbcVar.setAdapter(zbcVar);
            } else {
                return;
            }
        }
        if (qbcVar.getAdapter().b() > 0) {
            accVar.r.h1(0, ol.M(58.0f) + (-qbcVar.getPaddingTop()) + accVar.F, false);
        }
    }
}
