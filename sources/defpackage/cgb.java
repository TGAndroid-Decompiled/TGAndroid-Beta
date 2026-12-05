package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_stories;
public final class cgb extends FrameLayout {
    public final TL_stories.MediaArea a;
    public final xh6 b;

    public cgb(Context context, xh6 xh6Var, TL_stories.MediaArea mediaArea) {
        super(context);
        this.a = mediaArea;
        this.b = xh6Var;
        addView(xh6Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        xh6 xh6Var = this.b;
        xh6Var.measure(i, i2);
        int measuredWidth = (xh6Var.getMeasuredWidth() - xh6Var.getPaddingLeft()) - xh6Var.getPaddingRight();
        int measuredHeight = (xh6Var.getMeasuredHeight() - xh6Var.getPaddingTop()) - xh6Var.getPaddingBottom();
        float f = measuredWidth;
        float f2 = f / 2.0f;
        xh6Var.setPivotX(xh6Var.getPaddingLeft() + f2);
        float f3 = measuredHeight;
        float f4 = f3 / 2.0f;
        xh6Var.setPivotY(xh6Var.getPaddingTop() + f4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f5 = size;
        float f6 = size2;
        float min = Math.min(f5 / f, f6 / f3);
        xh6Var.setTranslationX((f5 / 2.0f) - (f2 + xh6Var.getPaddingLeft()));
        xh6Var.setTranslationY((f6 / 2.0f) - (f4 + xh6Var.getPaddingTop()));
        xh6Var.setScaleX(min);
        xh6Var.setScaleY(min);
    }
}
