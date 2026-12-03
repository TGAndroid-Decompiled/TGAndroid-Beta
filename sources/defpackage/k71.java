package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class k71 extends v81 {
    public final byte I = 1;
    public final Object J;

    public k71(ch3 ch3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.J = ch3Var;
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
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((ch3) this.J).m1 - a.getCurrentActionBarHeight()) - pl.m, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public k71(y71 y71Var, Context context, y71 y71Var2, f25 f25Var, nqa nqaVar) {
        super(context, y71Var2, f25Var, nqaVar);
        this.J = y71Var;
    }
}
