package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class cw5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final jw5 U;

    public cw5(jw5 jw5Var, Context context, trb trbVar, int i) {
        super(2131232586, i, trbVar, context);
        this.U = jw5Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        jw5 jw5Var = this.U;
        if (this == jw5Var.F && (i3 = jw5Var.i0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
