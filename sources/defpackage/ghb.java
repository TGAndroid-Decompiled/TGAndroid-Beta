package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_stories;
public final class ghb extends FrameLayout {
    public final TL_stories.MediaArea a;
    public final hj6 b;

    public ghb(Context context, hj6 hj6Var, TL_stories.MediaArea mediaArea) {
        super(context);
        this.a = mediaArea;
        this.b = hj6Var;
        addView(hj6Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        hj6 hj6Var = this.b;
        hj6Var.measure(i, i2);
        int measuredWidth = (hj6Var.getMeasuredWidth() - hj6Var.getPaddingLeft()) - hj6Var.getPaddingRight();
        int measuredHeight = (hj6Var.getMeasuredHeight() - hj6Var.getPaddingTop()) - hj6Var.getPaddingBottom();
        float f = measuredWidth;
        float f2 = f / 2.0f;
        hj6Var.setPivotX(hj6Var.getPaddingLeft() + f2);
        float f3 = measuredHeight;
        float f4 = f3 / 2.0f;
        hj6Var.setPivotY(hj6Var.getPaddingTop() + f4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f5 = size;
        float f6 = size2;
        float min = Math.min(f5 / f, f6 / f3);
        hj6Var.setTranslationX((f5 / 2.0f) - (f2 + hj6Var.getPaddingLeft()));
        hj6Var.setTranslationY((f6 / 2.0f) - (f4 + hj6Var.getPaddingTop()));
        hj6Var.setScaleX(min);
        hj6Var.setScaleY(min);
    }
}
