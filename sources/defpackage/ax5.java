package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ax5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final hx5 U;

    public ax5(hx5 hx5Var, Context context, atb atbVar, int i) {
        super(2131232587, i, atbVar, context);
        this.U = hx5Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        hx5 hx5Var = this.U;
        if (this == hx5Var.F && (i3 = hx5Var.i0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
