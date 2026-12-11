package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class u71 extends g91 {
    public final byte I = 0;
    public final Object J;

    public u71(mh3 mh3Var, Context context, e eVar) {
        super(context, eVar, null, null);
        this.J = mh3Var;
    }

    public final void f(boolean z) {
        i81 i81Var = (i81) this.J;
        if (z) {
            on0 on0Var = i81Var.T;
            if (on0Var != null) {
                on0Var.a(true, true);
            }
            i81.c0(i81Var).g0();
            return;
        }
        i81.d0(i81Var).L();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.I) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec((((mh3) this.J).m1 - a.getCurrentActionBarHeight()) - am.m, 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public u71(i81 i81Var, Context context, i81 i81Var2, y35 y35Var, vsa vsaVar) {
        super(context, i81Var2, y35Var, vsaVar);
        this.J = i81Var;
    }
}
