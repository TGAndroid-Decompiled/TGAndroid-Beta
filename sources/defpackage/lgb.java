package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_stories;
public final class lgb extends FrameLayout {
    public final TL_stories.MediaArea a;
    public final ci6 b;

    public lgb(Context context, ci6 ci6Var, TL_stories.MediaArea mediaArea) {
        super(context);
        this.a = mediaArea;
        this.b = ci6Var;
        addView(ci6Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ci6 ci6Var = this.b;
        ci6Var.measure(i, i2);
        int measuredWidth = (ci6Var.getMeasuredWidth() - ci6Var.getPaddingLeft()) - ci6Var.getPaddingRight();
        int measuredHeight = (ci6Var.getMeasuredHeight() - ci6Var.getPaddingTop()) - ci6Var.getPaddingBottom();
        float f = measuredWidth;
        float f2 = f / 2.0f;
        ci6Var.setPivotX(ci6Var.getPaddingLeft() + f2);
        float f3 = measuredHeight;
        float f4 = f3 / 2.0f;
        ci6Var.setPivotY(ci6Var.getPaddingTop() + f4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f5 = size;
        float f6 = size2;
        float min = Math.min(f5 / f, f6 / f3);
        ci6Var.setTranslationX((f5 / 2.0f) - (f2 + ci6Var.getPaddingLeft()));
        ci6Var.setTranslationY((f6 / 2.0f) - (f4 + ci6Var.getPaddingTop()));
        ci6Var.setScaleX(min);
        ci6Var.setScaleY(min);
    }
}
