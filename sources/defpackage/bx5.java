package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class bx5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final ix5 U;

    public bx5(ix5 ix5Var, Context context, ysb ysbVar, int i) {
        super(2131232586, i, ysbVar, context);
        this.U = ix5Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        ix5 ix5Var = this.U;
        if (this == ix5Var.F && (i3 = ix5Var.i0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
