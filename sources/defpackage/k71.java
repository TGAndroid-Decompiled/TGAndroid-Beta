package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class k71 extends v81 {
    public final byte I = 1;
    public final Object J;

    public k71(bh3 bh3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.J = bh3Var;
    }

    public final void f(boolean z) {
        y71 y71Var = (y71) this.J;
        if (z) {
            dn0 dn0Var = y71Var.T;
            if (dn0Var != null) {
                dn0Var.a(true, true);
            }
            y71.b0(y71Var).f0();
            return;
        }
        y71.c0(y71Var).L();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.I) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((bh3) this.J).m1 - a.getCurrentActionBarHeight()) - pl.m, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public k71(y71 y71Var, Context context, y71 y71Var2, n25 n25Var, tra traVar) {
        super(context, y71Var2, n25Var, traVar);
        this.J = y71Var;
    }
}
