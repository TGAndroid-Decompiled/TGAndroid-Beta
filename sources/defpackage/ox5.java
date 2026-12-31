package defpackage;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ox5 extends ActionBarPopupWindow$ActionBarPopupWindowLayout {
    public final byte a0 = 1;
    public final Object b0;

    public ox5(wx5 wx5Var, Context context, wue wueVar, int i) {
        super(2131232598, i, wueVar, context);
        this.b0 = wx5Var;
    }

    @Override
    public final void onAttachedToWindow() {
        switch (this.a0) {
            case 1:
                super.onAttachedToWindow();
                cf6.a((u8f) ((rlf) this.b0).k);
                return;
            default:
                super.onAttachedToWindow();
                return;
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        switch (this.a0) {
            case 1:
                super.onDetachedFromWindow();
                cf6.m.remove((u8f) ((rlf) this.b0).k);
                return;
            default:
                super.onDetachedFromWindow();
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        switch (this.a0) {
            case 0:
                wx5 wx5Var = (wx5) this.b0;
                if (this == wx5Var.H && (i3 = wx5Var.p0) > 0) {
                    i2 = View.MeasureSpec.makeMeasureSpec(Math.min(i3, View.MeasureSpec.getSize(i2)), View.MeasureSpec.getMode(i2));
                }
                super.onMeasure(i, i2);
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    public ox5(rlf rlfVar, ContextThemeWrapper contextThemeWrapper) {
        super(0, 0, null, contextThemeWrapper);
        this.b0 = rlfVar;
    }
}
