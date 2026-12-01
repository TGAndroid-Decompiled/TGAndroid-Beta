package defpackage;

import android.view.View;
public final class qnc implements ib9, jb9 {
    public final wnc a;

    public qnc(wnc wncVar) {
        this.a = wncVar;
    }

    @Override
    public final boolean c(int i, View view) {
        mhc mhcVar = this.a.b;
        if (mhcVar == null) {
            return false;
        }
        return ((Boolean) mhcVar.g(Integer.valueOf(((unc) view).a.a), view)).booleanValue();
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        wnc wncVar = this.a;
        vnc vncVar = wncVar.E;
        if (vncVar == null || vncVar.b()) {
            unc uncVar = (unc) view;
            if (i == wncVar.G && wncVar.E != null) {
                return;
            }
            mhc mhcVar = wncVar.m0;
            if (mhcVar != null && ((Boolean) mhcVar.g(Integer.valueOf(uncVar.a.a), Integer.valueOf(i))).booleanValue()) {
                return;
            }
            wncVar.e(uncVar.a.a, i);
        }
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
