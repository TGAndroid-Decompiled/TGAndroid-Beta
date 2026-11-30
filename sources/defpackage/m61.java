package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class m61 extends x71 {
    public final byte I = 0;
    public final Object J;

    public m61(pf3 pf3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.J = pf3Var;
    }

    public final void f(boolean z) {
        a71 a71Var = (a71) this.J;
        if (z) {
            fm0 fm0Var = a71Var.T;
            if (fm0Var != null) {
                fm0Var.a(true, true);
            }
            a71.a0(a71Var).L();
            return;
        }
        a71.b0(a71Var).x();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.I) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((pf3) this.J).q1 - a.getCurrentActionBarHeight()) - hl.m, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public m61(a71 a71Var, Context context, a71 a71Var2, n05 n05Var, poa poaVar) {
        super(context, a71Var2, n05Var, poaVar);
        this.J = a71Var;
    }
}
