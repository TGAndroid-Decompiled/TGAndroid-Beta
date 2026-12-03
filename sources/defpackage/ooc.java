package defpackage;

import android.view.View;
public final class ooc implements ac9, bc9 {
    public final uoc a;

    public ooc(uoc uocVar) {
        this.a = uocVar;
    }

    @Override
    public final boolean c(int i, View view) {
        jic jicVar = this.a.b;
        if (jicVar == null) {
            return false;
        }
        return ((Boolean) jicVar.g(Integer.valueOf(((soc) view).a.a), view)).booleanValue();
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        uoc uocVar = this.a;
        toc tocVar = uocVar.E;
        if (tocVar == null || tocVar.b()) {
            soc socVar = (soc) view;
            if (i == uocVar.G && uocVar.E != null) {
                return;
            }
            jic jicVar = uocVar.m0;
            if (jicVar != null && ((Boolean) jicVar.g(Integer.valueOf(socVar.a.a), Integer.valueOf(i))).booleanValue()) {
                return;
            }
            uocVar.e(socVar.a.a, i);
        }
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
