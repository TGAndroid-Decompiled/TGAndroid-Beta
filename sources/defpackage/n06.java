package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class n06 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final v06 U;

    public n06(v06 v06Var, Context context, cyb cybVar, int i) {
        super(2131232593, i, cybVar, context);
        this.U = v06Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        v06 v06Var = this.U;
        if (this == v06Var.H && (i3 = v06Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
