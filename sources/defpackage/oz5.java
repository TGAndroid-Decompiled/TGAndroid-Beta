package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class oz5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final wz5 U;

    public oz5(wz5 wz5Var, Context context, iwb iwbVar, int i) {
        super(2131232593, i, iwbVar, context);
        this.U = wz5Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        wz5 wz5Var = this.U;
        if (this == wz5Var.H && (i3 = wz5Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
