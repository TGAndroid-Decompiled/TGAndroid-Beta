package defpackage;

import android.view.View;
public final class vqc implements ne9, oe9 {
    public final brc a;

    public vqc(brc brcVar) {
        this.a = brcVar;
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        brc brcVar = this.a;
        arc arcVar = brcVar.E;
        if (arcVar == null || arcVar.b()) {
            zqc zqcVar = (zqc) view;
            if (i == brcVar.G && brcVar.E != null) {
                return;
            }
            rkc rkcVar = brcVar.m0;
            if (rkcVar != null && ((Boolean) rkcVar.g(Integer.valueOf(zqcVar.a.a), Integer.valueOf(i))).booleanValue()) {
                return;
            }
            brcVar.f(zqcVar.a.a, i);
        }
    }

    @Override
    public final boolean d(int i, View view) {
        rkc rkcVar = this.a.b;
        if (rkcVar == null) {
            return false;
        }
        return ((Boolean) rkcVar.g(Integer.valueOf(((zqc) view).a.a), view)).booleanValue();
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void O(View view, float f, float f2) {
    }
}
