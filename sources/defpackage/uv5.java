package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class uv5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final bw5 U;

    public uv5(bw5 bw5Var, Context context, wqb wqbVar, int i) {
        super(2131232584, i, wqbVar, context);
        this.U = bw5Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        bw5 bw5Var = this.U;
        if (this == bw5Var.A && (i3 = bw5Var.d0) > 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
        }
        super.onMeasure(i, i2);
    }
}
