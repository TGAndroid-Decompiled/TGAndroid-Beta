package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_stories;
public final class rdb extends FrameLayout {
    public final TL_stories.MediaArea a;
    public final rg6 b;

    public rdb(Context context, rg6 rg6Var, TL_stories.MediaArea mediaArea) {
        super(context);
        this.a = mediaArea;
        this.b = rg6Var;
        addView(rg6Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        rg6 rg6Var = this.b;
        rg6Var.measure(i, i2);
        int measuredWidth = (rg6Var.getMeasuredWidth() - rg6Var.getPaddingLeft()) - rg6Var.getPaddingRight();
        int measuredHeight = (rg6Var.getMeasuredHeight() - rg6Var.getPaddingTop()) - rg6Var.getPaddingBottom();
        float f = measuredWidth;
        float f2 = f / 2.0f;
        rg6Var.setPivotX(rg6Var.getPaddingLeft() + f2);
        float f3 = measuredHeight;
        float f4 = f3 / 2.0f;
        rg6Var.setPivotY(rg6Var.getPaddingTop() + f4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f5 = size;
        float f6 = size2;
        float min = Math.min(f5 / f, f6 / f3);
        rg6Var.setTranslationX((f5 / 2.0f) - (f2 + rg6Var.getPaddingLeft()));
        rg6Var.setTranslationY((f6 / 2.0f) - (f4 + rg6Var.getPaddingTop()));
        rg6Var.setScaleX(min);
        rg6Var.setScaleY(min);
    }
}
