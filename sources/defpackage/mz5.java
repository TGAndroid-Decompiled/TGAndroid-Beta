package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class mz5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final uz5 U;

    public mz5(uz5 uz5Var, Context context, ewb ewbVar, int i) {
        super(2131232593, i, ewbVar, context);
        this.U = uz5Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        uz5 uz5Var = this.U;
        if (this == uz5Var.H && (i3 = uz5Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
