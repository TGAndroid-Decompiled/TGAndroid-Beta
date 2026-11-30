package defpackage;

import android.view.View;
public final class nmc implements ga9, ha9 {
    public final tmc a;

    public nmc(tmc tmcVar) {
        this.a = tmcVar;
    }

    @Override
    public final boolean d(int i, View view) {
        hgc hgcVar = this.a.b;
        if (hgcVar == null) {
            return false;
        }
        return ((Boolean) hgcVar.g(Integer.valueOf(((rmc) view).a.a), view)).booleanValue();
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        tmc tmcVar = this.a;
        smc smcVar = tmcVar.E;
        if (smcVar == null || smcVar.b()) {
            rmc rmcVar = (rmc) view;
            if (i == tmcVar.G && tmcVar.E != null) {
                return;
            }
            hgc hgcVar = tmcVar.m0;
            if (hgcVar != null && ((Boolean) hgcVar.g(Integer.valueOf(rmcVar.a.a), Integer.valueOf(i))).booleanValue()) {
                return;
            }
            tmcVar.e(rmcVar.a.a, i);
        }
    }

    @Override
    public final boolean r(View view) {
        return false;
    }

    @Override
    public final void m(View view, float f, float f2) {
    }
}
