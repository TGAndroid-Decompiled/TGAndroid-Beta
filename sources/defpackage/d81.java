package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class d81 extends p91 {
    public final byte L = 1;
    public final Object M;

    public d81(ni3 ni3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.M = ni3Var;
    }

    public final void f(boolean z) {
        s81 s81Var = (s81) this.M;
        if (z) {
            fo0 fo0Var = s81Var.W;
            if (fo0Var != null) {
                fo0Var.a(true, true);
            }
            s81.j0(s81Var).h0();
            return;
        }
        s81.k0(s81Var).M();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.L) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((ni3) this.M).p1 - a.getCurrentActionBarHeight()) - nm.m, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public d81(s81 s81Var, Context context, s81 s81Var2, c65 c65Var, msa msaVar) {
        super(context, s81Var2, c65Var, msaVar);
        this.M = s81Var;
    }
}
