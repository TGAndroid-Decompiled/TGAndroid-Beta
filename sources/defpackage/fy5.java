package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class fy5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final ny5 U;

    public fy5(ny5 ny5Var, Context context, hvb hvbVar, int i) {
        super(2131232591, i, hvbVar, context);
        this.U = ny5Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        ny5 ny5Var = this.U;
        if (this == ny5Var.G && (i3 = ny5Var.o0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
