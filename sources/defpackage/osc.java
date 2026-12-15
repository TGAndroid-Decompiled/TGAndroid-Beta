package defpackage;

import android.view.View;
public final class osc implements pf9, qf9 {
    public final usc a;

    public osc(usc uscVar) {
        this.a = uscVar;
    }

    @Override
    public final boolean c(int i, View view) {
        kmc kmcVar = this.a.b;
        if (kmcVar == null) {
            return false;
        }
        return ((Boolean) kmcVar.f(Integer.valueOf(((ssc) view).a.a), view)).booleanValue();
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        usc uscVar = this.a;
        tsc tscVar = uscVar.E;
        if (tscVar == null || tscVar.b()) {
            ssc sscVar = (ssc) view;
            if (i == uscVar.G && uscVar.E != null) {
                return;
            }
            kmc kmcVar = uscVar.m0;
            if (kmcVar != null && ((Boolean) kmcVar.f(Integer.valueOf(sscVar.a.a), Integer.valueOf(i))).booleanValue()) {
                return;
            }
            uscVar.f(sscVar.a.a, i);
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
