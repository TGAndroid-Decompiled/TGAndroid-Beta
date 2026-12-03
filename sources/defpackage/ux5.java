package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ux5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final by5 U;

    public ux5(by5 by5Var, Context context, rtb rtbVar, int i) {
        super(2131232587, i, rtbVar, context);
        this.U = by5Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        by5 by5Var = this.U;
        if (this == by5Var.F && (i3 = by5Var.i0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
