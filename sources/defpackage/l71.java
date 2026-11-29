package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class l71 extends x81 {
    public final byte I = 1;
    public final Object J;

    public l71(mg3 mg3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.J = mg3Var;
    }

    public final void f(boolean z) {
        z71 z71Var = (z71) this.J;
        if (z) {
            fn0 fn0Var = z71Var.T;
            if (fn0Var != null) {
                fn0Var.a(true, true);
            }
            z71.b0(z71Var).M();
            return;
        }
        z71.c0(z71Var).y();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.I) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((mg3) this.J).q1 - a.getCurrentActionBarHeight()) - hm.m, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public l71(z71 z71Var, Context context, z71 z71Var2, o05 o05Var, rna rnaVar) {
        super(context, z71Var2, o05Var, rnaVar);
        this.J = z71Var;
    }
}
