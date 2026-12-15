package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_stories;
public final class uib extends FrameLayout {
    public final TL_stories.MediaArea a;
    public final ek6 b;

    public uib(Context context, ek6 ek6Var, TL_stories.MediaArea mediaArea) {
        super(context);
        this.a = mediaArea;
        this.b = ek6Var;
        addView(ek6Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ek6 ek6Var = this.b;
        ek6Var.measure(i, i2);
        int measuredWidth = (ek6Var.getMeasuredWidth() - ek6Var.getPaddingLeft()) - ek6Var.getPaddingRight();
        int measuredHeight = (ek6Var.getMeasuredHeight() - ek6Var.getPaddingTop()) - ek6Var.getPaddingBottom();
        float f = measuredWidth;
        float f2 = f / 2.0f;
        ek6Var.setPivotX(ek6Var.getPaddingLeft() + f2);
        float f3 = measuredHeight;
        float f4 = f3 / 2.0f;
        ek6Var.setPivotY(ek6Var.getPaddingTop() + f4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f5 = size;
        float f6 = size2;
        float min = Math.min(f5 / f, f6 / f3);
        ek6Var.setTranslationX((f5 / 2.0f) - (f2 + ek6Var.getPaddingLeft()));
        ek6Var.setTranslationY((f6 / 2.0f) - (f4 + ek6Var.getPaddingTop()));
        ek6Var.setScaleX(min);
        ek6Var.setScaleY(min);
    }
}
