package defpackage;

import android.view.View;
public final class mqc implements rd9, sd9 {
    public final sqc a;

    public mqc(sqc sqcVar) {
        this.a = sqcVar;
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        sqc sqcVar = this.a;
        rqc rqcVar = sqcVar.E;
        if (rqcVar == null || rqcVar.b()) {
            qqc qqcVar = (qqc) view;
            if (i == sqcVar.G && sqcVar.E != null) {
                return;
            }
            gkc gkcVar = sqcVar.m0;
            if (gkcVar != null && ((Boolean) gkcVar.f(Integer.valueOf(qqcVar.a.a), Integer.valueOf(i))).booleanValue()) {
                return;
            }
            sqcVar.e(qqcVar.a.a, i);
        }
    }

    @Override
    public final boolean d(int i, View view) {
        gkc gkcVar = this.a.b;
        if (gkcVar == null) {
            return false;
        }
        return ((Boolean) gkcVar.f(Integer.valueOf(((qqc) view).a.a), view)).booleanValue();
    }

    @Override
    public final boolean o0(View view) {
        return false;
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
