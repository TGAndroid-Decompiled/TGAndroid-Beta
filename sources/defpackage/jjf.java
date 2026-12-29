package defpackage;

import android.view.View;
public final class jjf implements rg9, sg9 {
    public final pjf a;

    public jjf(pjf pjfVar) {
        this.a = pjfVar;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        pjf pjfVar = this.a;
        ojf ojfVar = pjfVar.H;
        if (ojfVar == null || ojfVar.c()) {
            njf njfVar = (njf) view;
            if (i == pjfVar.J && pjfVar.H != null) {
                return;
            }
            obf obfVar = pjfVar.p0;
            if (obfVar != null && ((Boolean) obfVar.h(Integer.valueOf(njfVar.a.a), Integer.valueOf(i))).booleanValue()) {
                return;
            }
            pjfVar.f(njfVar.a.a, i);
        }
    }

    @Override
    public final boolean f(int i, View view) {
        obf obfVar = this.a.b;
        if (obfVar == null) {
            return false;
        }
        return ((Boolean) obfVar.h(Integer.valueOf(((njf) view).a.a), view)).booleanValue();
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
