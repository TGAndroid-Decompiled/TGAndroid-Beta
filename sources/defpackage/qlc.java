package defpackage;

import android.view.View;
public final class qlc implements j99, k99 {
    public final wlc a;

    public qlc(wlc wlcVar) {
        this.a = wlcVar;
    }

    @Override
    public final boolean d(int i, View view) {
        lfc lfcVar = this.a.b;
        if (lfcVar == null) {
            return false;
        }
        return ((Boolean) lfcVar.i(Integer.valueOf(((ulc) view).a.a), view)).booleanValue();
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        wlc wlcVar = this.a;
        vlc vlcVar = wlcVar.E;
        if (vlcVar == null || vlcVar.b()) {
            ulc ulcVar = (ulc) view;
            if (i == wlcVar.G && wlcVar.E != null) {
                return;
            }
            lfc lfcVar = wlcVar.m0;
            if (lfcVar != null && ((Boolean) lfcVar.i(Integer.valueOf(ulcVar.a.a), Integer.valueOf(i))).booleanValue()) {
                return;
            }
            wlcVar.e(ulcVar.a.a, i);
        }
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
