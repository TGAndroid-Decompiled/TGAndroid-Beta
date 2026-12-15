package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_stories;
public final class nib extends FrameLayout {
    public final TL_stories.MediaArea a;
    public final ck6 b;

    public nib(Context context, ck6 ck6Var, TL_stories.MediaArea mediaArea) {
        super(context);
        this.a = mediaArea;
        this.b = ck6Var;
        addView(ck6Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ck6 ck6Var = this.b;
        ck6Var.measure(i, i2);
        int measuredWidth = (ck6Var.getMeasuredWidth() - ck6Var.getPaddingLeft()) - ck6Var.getPaddingRight();
        int measuredHeight = (ck6Var.getMeasuredHeight() - ck6Var.getPaddingTop()) - ck6Var.getPaddingBottom();
        float f = measuredWidth;
        float f2 = f / 2.0f;
        ck6Var.setPivotX(ck6Var.getPaddingLeft() + f2);
        float f3 = measuredHeight;
        float f4 = f3 / 2.0f;
        ck6Var.setPivotY(ck6Var.getPaddingTop() + f4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f5 = size;
        float f6 = size2;
        float min = Math.min(f5 / f, f6 / f3);
        ck6Var.setTranslationX((f5 / 2.0f) - (f2 + ck6Var.getPaddingLeft()));
        ck6Var.setTranslationY((f6 / 2.0f) - (f4 + ck6Var.getPaddingTop()));
        ck6Var.setScaleX(min);
        ck6Var.setScaleY(min);
    }
}
