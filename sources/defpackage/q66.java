package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class q66 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final y66 a0;

    public q66(y66 y66Var, Context context, krd krdVar, int i) {
        super(2131232598, i, krdVar, context);
        this.a0 = y66Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        y66 y66Var = this.a0;
        if (this == y66Var.H && (i3 = y66Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
