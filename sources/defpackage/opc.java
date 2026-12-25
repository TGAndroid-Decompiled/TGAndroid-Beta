package defpackage;
public final class opc {
    public final xpc a;
    public final aqc b;

    public opc(aqc aqcVar, xpc xpcVar) {
        this.b = aqcVar;
        this.a = xpcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        aqc aqcVar = this.b;
        qpc qpcVar = aqcVar.n;
        if (z) {
            zn9 adapter = qpcVar.getAdapter();
            qnb qnbVar = aqcVar.w;
            if (adapter != qnbVar) {
                qpcVar.setAdapter(qnbVar);
            } else {
                return;
            }
        } else {
            zn9 adapter2 = qpcVar.getAdapter();
            zpc zpcVar = aqcVar.s;
            if (adapter2 != zpcVar) {
                qpcVar.setAdapter(zpcVar);
            } else {
                return;
            }
        }
        if (qpcVar.getAdapter().b() > 0) {
            aqcVar.r.h1(0, cn.M(58.0f) + (-qpcVar.getPaddingTop()) + aqcVar.I, false);
        }
    }
}
