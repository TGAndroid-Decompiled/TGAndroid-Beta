package defpackage;

import android.view.View;
public final class atc implements vf9, wf9 {
    public final gtc a;

    public atc(gtc gtcVar) {
        this.a = gtcVar;
    }

    @Override
    public final boolean c(int i, View view) {
        wmc wmcVar = this.a.b;
        if (wmcVar == null) {
            return false;
        }
        return ((Boolean) wmcVar.f(Integer.valueOf(((etc) view).a.a), view)).booleanValue();
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        gtc gtcVar = this.a;
        ftc ftcVar = gtcVar.E;
        if (ftcVar == null || ftcVar.b()) {
            etc etcVar = (etc) view;
            if (i == gtcVar.G && gtcVar.E != null) {
                return;
            }
            wmc wmcVar = gtcVar.m0;
            if (wmcVar != null && ((Boolean) wmcVar.f(Integer.valueOf(etcVar.a.a), Integer.valueOf(i))).booleanValue()) {
                return;
            }
            gtcVar.f(etcVar.a.a, i);
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
