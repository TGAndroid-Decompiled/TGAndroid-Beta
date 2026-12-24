package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class u71 extends g91 {
    public final byte I = 0;
    public final Object J;

    public u71(wh3 wh3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.J = wh3Var;
    }

    public final void f(boolean z) {
        i81 i81Var = (i81) this.J;
        if (z) {
            mn0 mn0Var = i81Var.T;
            if (mn0Var != null) {
                mn0Var.a(true, true);
            }
            i81.b0(i81Var).e0();
            return;
        }
        i81.c0(i81Var).K();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.I) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((wh3) this.J).m1 - a.getCurrentActionBarHeight()) - bm.m, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public u71(i81 i81Var, Context context, i81 i81Var2, x45 x45Var, bwa bwaVar) {
        super(context, i81Var2, x45Var, bwaVar);
        this.J = i81Var;
    }
}
