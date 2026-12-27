package defpackage;
public final class bae {
    public final kae a;
    public final nae b;

    public bae(nae naeVar, kae kaeVar) {
        this.b = naeVar;
        this.a = kaeVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        nae naeVar = this.b;
        dae daeVar = naeVar.n;
        if (z) {
            to9 adapter = daeVar.getAdapter();
            iob iobVar = naeVar.w;
            if (adapter != iobVar) {
                daeVar.setAdapter(iobVar);
            } else {
                return;
            }
        } else {
            to9 adapter2 = daeVar.getAdapter();
            mae maeVar = naeVar.s;
            if (adapter2 != maeVar) {
                daeVar.setAdapter(maeVar);
            } else {
                return;
            }
        }
        if (daeVar.getAdapter().b() > 0) {
            naeVar.r.h1(0, an.M(58.0f) + (-daeVar.getPaddingTop()) + naeVar.I, false);
        }
    }
}
