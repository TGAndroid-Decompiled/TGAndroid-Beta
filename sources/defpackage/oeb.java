package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_stories;
public final class oeb extends FrameLayout {
    public final TL_stories.MediaArea a;
    public final nh6 b;

    public oeb(Context context, nh6 nh6Var, TL_stories.MediaArea mediaArea) {
        super(context);
        this.a = mediaArea;
        this.b = nh6Var;
        addView(nh6Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        nh6 nh6Var = this.b;
        nh6Var.measure(i, i2);
        int measuredWidth = (nh6Var.getMeasuredWidth() - nh6Var.getPaddingLeft()) - nh6Var.getPaddingRight();
        int measuredHeight = (nh6Var.getMeasuredHeight() - nh6Var.getPaddingTop()) - nh6Var.getPaddingBottom();
        float f = measuredWidth;
        float f2 = f / 2.0f;
        nh6Var.setPivotX(nh6Var.getPaddingLeft() + f2);
        float f3 = measuredHeight;
        float f4 = f3 / 2.0f;
        nh6Var.setPivotY(nh6Var.getPaddingTop() + f4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f5 = size;
        float f6 = size2;
        float min = Math.min(f5 / f, f6 / f3);
        nh6Var.setTranslationX((f5 / 2.0f) - (f2 + nh6Var.getPaddingLeft()));
        nh6Var.setTranslationY((f6 / 2.0f) - (f4 + nh6Var.getPaddingTop()));
        nh6Var.setScaleX(min);
        nh6Var.setScaleY(min);
    }
}
