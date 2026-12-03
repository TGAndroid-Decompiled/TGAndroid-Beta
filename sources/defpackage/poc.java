package defpackage;

import android.view.View;
public final class poc implements bc9, cc9 {
    public final voc a;

    public poc(voc vocVar) {
        this.a = vocVar;
    }

    @Override
    public final boolean c(int i, View view) {
        kic kicVar = this.a.b;
        if (kicVar == null) {
            return false;
        }
        return ((Boolean) kicVar.g(Integer.valueOf(((toc) view).a.a), view)).booleanValue();
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        voc vocVar = this.a;
        uoc uocVar = vocVar.E;
        if (uocVar == null || uocVar.b()) {
            toc tocVar = (toc) view;
            if (i == vocVar.G && vocVar.E != null) {
                return;
            }
            kic kicVar = vocVar.m0;
            if (kicVar != null && ((Boolean) kicVar.g(Integer.valueOf(tocVar.a.a), Integer.valueOf(i))).booleanValue()) {
                return;
            }
            vocVar.e(tocVar.a.a, i);
        }
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
