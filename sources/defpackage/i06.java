package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class i06 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final q06 U;

    public i06(q06 q06Var, Context context, rxb rxbVar, int i) {
        super(2131232593, i, rxbVar, context);
        this.U = q06Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        q06 q06Var = this.U;
        if (this == q06Var.H && (i3 = q06Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
