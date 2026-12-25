package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class v66 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final d76 a0;

    public v66(d76 d76Var, Context context, z6c z6cVar, int i) {
        super(2131232598, i, z6cVar, context);
        this.a0 = d76Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        d76 d76Var = this.a0;
        if (this == d76Var.H && (i3 = d76Var.p0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
