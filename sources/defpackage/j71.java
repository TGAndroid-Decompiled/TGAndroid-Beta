package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class j71 extends u81 {
    public final byte I = 1;
    public final Object J;

    public j71(bh3 bh3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.J = bh3Var;
    }

    public final void f(boolean z) {
        x71 x71Var = (x71) this.J;
        if (z) {
            cn0 cn0Var = x71Var.T;
            if (cn0Var != null) {
                cn0Var.a(true, true);
            }
            x71.b0(x71Var).g0();
            return;
        }
        x71.c0(x71Var).M();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.I) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((bh3) this.J).m1 - a.getCurrentActionBarHeight()) - ol.m, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public j71(x71 x71Var, Context context, x71 x71Var2, e25 e25Var, nqa nqaVar) {
        super(context, x71Var2, e25Var, nqaVar);
        this.J = x71Var;
    }
}
