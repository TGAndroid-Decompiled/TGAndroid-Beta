package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ky5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final sy5 U;

    public ky5(sy5 sy5Var, Context context, nvb nvbVar, int i) {
        super(2131232591, i, nvbVar, context);
        this.U = sy5Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        sy5 sy5Var = this.U;
        if (this == sy5Var.H && (i3 = sy5Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
