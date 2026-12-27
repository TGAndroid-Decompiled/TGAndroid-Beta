package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_stories;
public final class msb extends FrameLayout {
    public final TL_stories.MediaArea a;
    public final oq6 b;

    public msb(Context context, oq6 oq6Var, TL_stories.MediaArea mediaArea) {
        super(context);
        this.a = mediaArea;
        this.b = oq6Var;
        addView(oq6Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        oq6 oq6Var = this.b;
        oq6Var.measure(i, i2);
        int measuredWidth = (oq6Var.getMeasuredWidth() - oq6Var.getPaddingLeft()) - oq6Var.getPaddingRight();
        int measuredHeight = (oq6Var.getMeasuredHeight() - oq6Var.getPaddingTop()) - oq6Var.getPaddingBottom();
        float f = measuredWidth;
        float f2 = f / 2.0f;
        oq6Var.setPivotX(oq6Var.getPaddingLeft() + f2);
        float f3 = measuredHeight;
        float f4 = f3 / 2.0f;
        oq6Var.setPivotY(oq6Var.getPaddingTop() + f4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f5 = size;
        float f6 = size2;
        float min = Math.min(f5 / f, f6 / f3);
        oq6Var.setTranslationX((f5 / 2.0f) - (f2 + oq6Var.getPaddingLeft()));
        oq6Var.setTranslationY((f6 / 2.0f) - (f4 + oq6Var.getPaddingTop()));
        oq6Var.setScaleX(min);
        oq6Var.setScaleY(min);
    }
}
