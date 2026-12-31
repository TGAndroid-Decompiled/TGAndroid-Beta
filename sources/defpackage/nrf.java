package defpackage;

import android.view.View;
public final class nrf implements gb9, hb9 {
    public final trf a;

    public nrf(trf trfVar) {
        this.a = trfVar;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        trf trfVar = this.a;
        srf srfVar = trfVar.H;
        if (srfVar == null || srfVar.c()) {
            rrf rrfVar = (rrf) view;
            if (i == trfVar.J && trfVar.H != null) {
                return;
            }
            sjf sjfVar = trfVar.p0;
            if (sjfVar != null && ((Boolean) sjfVar.h(Integer.valueOf(rrfVar.a.a), Integer.valueOf(i))).booleanValue()) {
                return;
            }
            trfVar.f(rrfVar.a.a, i);
        }
    }

    @Override
    public final boolean f(int i, View view) {
        sjf sjfVar = this.a.b;
        if (sjfVar == null) {
            return false;
        }
        return ((Boolean) sjfVar.h(Integer.valueOf(((rrf) view).a.a), view)).booleanValue();
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void o(View view, float f, float f2) {
    }
}
