package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class o81 extends aa1 {
    public final byte L = 0;
    public final Object M;

    public o81(nk3 nk3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.M = nk3Var;
    }

    public final void f(boolean z) {
        c91 c91Var = (c91) this.M;
        if (z) {
            fo0 fo0Var = c91Var.W;
            if (fo0Var != null) {
                fo0Var.a(true, true);
            }
            c91.i0(c91Var).e0();
            return;
        }
        c91.j0(c91Var).J();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((nk3) this.M).p1 - a.getCurrentActionBarHeight()) - cm.m, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public o81(c91 c91Var, Context context, c91 c91Var2, b95 b95Var, e2b e2bVar) {
        super(context, c91Var2, b95Var, e2bVar);
        this.M = c91Var;
    }
}
