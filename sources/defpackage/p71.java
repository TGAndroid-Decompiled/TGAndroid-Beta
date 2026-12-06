package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class p71 extends a91 {
    public final byte I = 0;
    public final Object J;

    public p71(hh3 hh3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.J = hh3Var;
    }

    public final void f(boolean z) {
        d81 d81Var = (d81) this.J;
        if (z) {
            in0 in0Var = d81Var.T;
            if (in0Var != null) {
                in0Var.a(true, true);
            }
            d81.b0(d81Var).g0();
            return;
        }
        d81.c0(d81Var).L();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.I) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((hh3) this.J).m1 - a.getCurrentActionBarHeight()) - ul.m, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public p71(d81 d81Var, Context context, d81 d81Var2, t25 t25Var, gsa gsaVar) {
        super(context, d81Var2, t25Var, gsaVar);
        this.J = d81Var;
    }
}
