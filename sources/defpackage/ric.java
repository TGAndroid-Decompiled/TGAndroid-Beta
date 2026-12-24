package defpackage;
public final class ric {
    public final ajc a;
    public final djc b;

    public ric(djc djcVar, ajc ajcVar) {
        this.b = djcVar;
        this.a = ajcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        djc djcVar = this.b;
        tic ticVar = djcVar.n;
        if (z) {
            gi9 adapter = ticVar.getAdapter();
            ugb ugbVar = djcVar.w;
            if (adapter != ugbVar) {
                ticVar.setAdapter(ugbVar);
            } else {
                return;
            }
        } else {
            gi9 adapter2 = ticVar.getAdapter();
            cjc cjcVar = djcVar.s;
            if (adapter2 != cjcVar) {
                ticVar.setAdapter(cjcVar);
            } else {
                return;
            }
        }
        if (ticVar.getAdapter().b() > 0) {
            djcVar.r.h1(0, bm.M(58.0f) + (-ticVar.getPaddingTop()) + djcVar.F, false);
        }
    }
}
