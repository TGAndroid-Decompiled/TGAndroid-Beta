package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class e81 extends q91 {
    public final byte L = 1;
    public final Object M;

    public e81(oi3 oi3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.M = oi3Var;
    }

    public final void f(boolean z) {
        t81 t81Var = (t81) this.M;
        if (z) {
            fo0 fo0Var = t81Var.W;
            if (fo0Var != null) {
                fo0Var.a(true, true);
            }
            t81.j0(t81Var).h0();
            return;
        }
        t81.k0(t81Var).M();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((oi3) this.M).p1 - a.getCurrentActionBarHeight()) - nm.m, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public e81(t81 t81Var, Context context, t81 t81Var2, d65 d65Var, fua fuaVar) {
        super(context, t81Var2, d65Var, fuaVar);
        this.M = t81Var;
    }
}
