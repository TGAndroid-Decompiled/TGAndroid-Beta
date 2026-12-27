package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class i91 extends ua1 {
    public final byte L = 1;
    public final Object M;

    public i91(kl3 kl3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.M = kl3Var;
    }

    public final void f(boolean z) {
        x91 x91Var = (x91) this.M;
        if (z) {
            bp0 bp0Var = x91Var.W;
            if (bp0Var != null) {
                bp0Var.a(true, true);
            }
            x91.j0(x91Var).h0();
            return;
        }
        x91.k0(x91Var).L();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((kl3) this.M).p1 - a.getCurrentActionBarHeight()) - an.m, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public i91(x91 x91Var, Context context, x91 x91Var2, ea5 ea5Var, k3b k3bVar) {
        super(context, x91Var2, ea5Var, k3bVar);
        this.M = x91Var;
    }
}
