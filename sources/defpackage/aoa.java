package defpackage;

import android.content.Context;
public final class aoa extends zna {
    public final boa H;

    public aoa(boa boaVar, Context context, int i) {
        super(boaVar.e, context, i, false);
        this.H = boaVar;
    }

    @Override
    public final void f() {
        boolean z;
        super.f();
        boa boaVar = this.H;
        coa coaVar = boaVar.e;
        int i = boaVar.a;
        int[] iArr = coa.t2;
        wma P = coaVar.P(i);
        if (P != null && P.n.getVisibility() == 0) {
            boaVar.d.f();
        }
        if (P != null) {
            sla slaVar = P.w;
            tab tabVar = this.s;
            if (tabVar != null && (tabVar.k() || (coaVar.d0() && this.s.g() > 0))) {
                z = true;
            } else {
                z = false;
            }
            slaVar.e(z, true);
        }
    }
}
