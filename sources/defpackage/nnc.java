package defpackage;

import android.view.View;
public final class nnc implements fb9, gb9 {
    public final tnc a;

    public nnc(tnc tncVar) {
        this.a = tncVar;
    }

    @Override
    public final boolean c(int i, View view) {
        jhc jhcVar = this.a.b;
        if (jhcVar == null) {
            return false;
        }
        return ((Boolean) jhcVar.g(Integer.valueOf(((rnc) view).a.a), view)).booleanValue();
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        tnc tncVar = this.a;
        snc sncVar = tncVar.E;
        if (sncVar == null || sncVar.b()) {
            rnc rncVar = (rnc) view;
            if (i == tncVar.G && tncVar.E != null) {
                return;
            }
            jhc jhcVar = tncVar.m0;
            if (jhcVar != null && ((Boolean) jhcVar.g(Integer.valueOf(rncVar.a.a), Integer.valueOf(i))).booleanValue()) {
                return;
            }
            tncVar.e(rncVar.a.a, i);
        }
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
