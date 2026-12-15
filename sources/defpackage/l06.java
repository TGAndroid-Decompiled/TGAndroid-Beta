package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class l06 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final t06 U;

    public l06(t06 t06Var, Context context, ayb aybVar, int i) {
        super(2131232593, i, aybVar, context);
        this.U = t06Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        t06 t06Var = this.U;
        if (this == t06Var.H && (i3 = t06Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
