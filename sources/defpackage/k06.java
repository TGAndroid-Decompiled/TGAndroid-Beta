package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class k06 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final s06 U;

    public k06(s06 s06Var, Context context, yxb yxbVar, int i) {
        super(2131232593, i, yxbVar, context);
        this.U = s06Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        s06 s06Var = this.U;
        if (this == s06Var.H && (i3 = s06Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
