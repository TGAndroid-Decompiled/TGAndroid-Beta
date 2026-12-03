package defpackage;
public final class pbc {
    public final ybc a;
    public final bcc b;

    public pbc(bcc bccVar, ybc ybcVar) {
        this.b = bccVar;
        this.a = ybcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        bcc bccVar = this.b;
        rbc rbcVar = bccVar.n;
        if (z) {
            sc9 adapter = rbcVar.getAdapter();
            uab uabVar = bccVar.w;
            if (adapter != uabVar) {
                rbcVar.setAdapter(uabVar);
            } else {
                return;
            }
        } else {
            sc9 adapter2 = rbcVar.getAdapter();
            acc accVar = bccVar.s;
            if (adapter2 != accVar) {
                rbcVar.setAdapter(accVar);
            } else {
                return;
            }
        }
        if (rbcVar.getAdapter().b() > 0) {
            bccVar.r.h1(0, pl.M(58.0f) + (-rbcVar.getPaddingTop()) + bccVar.F, false);
        }
    }
}
