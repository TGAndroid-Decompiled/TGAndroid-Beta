package defpackage;

import android.view.View;
public final class fqc implements id9, jd9 {
    public final lqc a;

    public fqc(lqc lqcVar) {
        this.a = lqcVar;
    }

    @Override
    public final boolean c(int i, View view) {
        zjc zjcVar = this.a.b;
        if (zjcVar == null) {
            return false;
        }
        return ((Boolean) zjcVar.g(Integer.valueOf(((jqc) view).a.a), view)).booleanValue();
    }

    @Override
    public final boolean e0(View view) {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        lqc lqcVar = this.a;
        kqc kqcVar = lqcVar.E;
        if (kqcVar == null || kqcVar.b()) {
            jqc jqcVar = (jqc) view;
            if (i == lqcVar.G && lqcVar.E != null) {
                return;
            }
            zjc zjcVar = lqcVar.m0;
            if (zjcVar != null && ((Boolean) zjcVar.g(Integer.valueOf(jqcVar.a.a), Integer.valueOf(i))).booleanValue()) {
                return;
            }
            lqcVar.e(jqcVar.a.a, i);
        }
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
