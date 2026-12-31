package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class s71 extends e91 {
    public final byte L = 0;
    public final Object M;

    public s71(xg3 xg3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.M = xg3Var;
    }

    public final void f(boolean z) {
        h81 h81Var = (h81) this.M;
        if (z) {
            zn0 zn0Var = h81Var.W;
            if (zn0Var != null) {
                zn0Var.a(true, true);
            }
            h81.i0(h81Var).g0();
            return;
        }
        h81.j0(h81Var).L();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((xg3) this.M).p1 - a.getCurrentActionBarHeight()) - pm.m, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public s71(h81 h81Var, Context context, h81 h81Var2, j35 j35Var, ona onaVar) {
        super(context, h81Var2, j35Var, onaVar);
        this.M = h81Var;
    }
}
