package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_stories;
public final class neb extends FrameLayout {
    public final TL_stories.MediaArea a;
    public final lh6 b;

    public neb(Context context, lh6 lh6Var, TL_stories.MediaArea mediaArea) {
        super(context);
        this.a = mediaArea;
        this.b = lh6Var;
        addView(lh6Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        lh6 lh6Var = this.b;
        lh6Var.measure(i, i2);
        int measuredWidth = (lh6Var.getMeasuredWidth() - lh6Var.getPaddingLeft()) - lh6Var.getPaddingRight();
        int measuredHeight = (lh6Var.getMeasuredHeight() - lh6Var.getPaddingTop()) - lh6Var.getPaddingBottom();
        float f = measuredWidth;
        float f2 = f / 2.0f;
        lh6Var.setPivotX(lh6Var.getPaddingLeft() + f2);
        float f3 = measuredHeight;
        float f4 = f3 / 2.0f;
        lh6Var.setPivotY(lh6Var.getPaddingTop() + f4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f5 = size;
        float f6 = size2;
        float min = Math.min(f5 / f, f6 / f3);
        lh6Var.setTranslationX((f5 / 2.0f) - (f2 + lh6Var.getPaddingLeft()));
        lh6Var.setTranslationY((f6 / 2.0f) - (f4 + lh6Var.getPaddingTop()));
        lh6Var.setScaleX(min);
        lh6Var.setScaleY(min);
    }
}
