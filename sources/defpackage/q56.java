package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class q56 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final y56 a0;

    public q56(y56 y56Var, Context context, f6c f6cVar, int i) {
        super(2131232597, i, f6cVar, context);
        this.a0 = y56Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        y56 y56Var = this.a0;
        if (this == y56Var.H && (i3 = y56Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
