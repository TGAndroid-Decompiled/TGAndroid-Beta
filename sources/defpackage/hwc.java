package defpackage;

import android.view.View;
public final class hwc implements qh9, rh9 {
    public final nwc a;

    public hwc(nwc nwcVar) {
        this.a = nwcVar;
    }

    @Override
    public final boolean e(int i, View view) {
        wpc wpcVar = this.a.b;
        if (wpcVar == null) {
            return false;
        }
        return ((Boolean) wpcVar.i(Integer.valueOf(((lwc) view).a.a), view)).booleanValue();
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        nwc nwcVar = this.a;
        mwc mwcVar = nwcVar.E;
        if (mwcVar == null || mwcVar.b()) {
            lwc lwcVar = (lwc) view;
            if (i == nwcVar.G && nwcVar.E != null) {
                return;
            }
            wpc wpcVar = nwcVar.m0;
            if (wpcVar != null && ((Boolean) wpcVar.i(Integer.valueOf(lwcVar.a.a), Integer.valueOf(i))).booleanValue()) {
                return;
            }
            nwcVar.f(lwcVar.a.a, i);
        }
    }

    @Override
    public final boolean v(View view) {
        return false;
    }

    @Override
    public final void s(View view, float f, float f2) {
    }
}
