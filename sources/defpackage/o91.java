package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class o91 extends ab1 {
    public final byte L = 0;
    public final Object M;

    public o91(rl3 rl3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.M = rl3Var;
    }

    public final void f(boolean z) {
        da1 da1Var = (da1) this.M;
        if (z) {
            fp0 fp0Var = da1Var.W;
            if (fp0Var != null) {
                fp0Var.a(true, true);
            }
            da1.i0(da1Var).f0();
            return;
        }
        da1.j0(da1Var).L();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((rl3) this.M).p1 - a.getCurrentActionBarHeight()) - cn.m, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public o91(da1 da1Var, Context context, da1 da1Var2, ka5 ka5Var, s3b s3bVar) {
        super(context, da1Var2, ka5Var, s3bVar);
        this.M = da1Var;
    }
}
