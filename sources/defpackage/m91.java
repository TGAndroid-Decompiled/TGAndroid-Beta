package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class m91 extends ya1 {
    public final byte L = 0;
    public final Object M;

    public m91(pl3 pl3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.M = pl3Var;
    }

    public final void f(boolean z) {
        ba1 ba1Var = (ba1) this.M;
        if (z) {
            ep0 ep0Var = ba1Var.W;
            if (ep0Var != null) {
                ep0Var.a(true, true);
            }
            ba1.i0(ba1Var).g0();
            return;
        }
        ba1.j0(ba1Var).M();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((pl3) this.M).p1 - a.getCurrentActionBarHeight()) - cn.m, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public m91(ba1 ba1Var, Context context, ba1 ba1Var2, ia5 ia5Var, s2b s2bVar) {
        super(context, ba1Var2, ia5Var, s2bVar);
        this.M = ba1Var;
    }
}
