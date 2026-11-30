package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_stories;
public final class rcb extends FrameLayout {
    public final TL_stories.MediaArea a;
    public final uf6 b;

    public rcb(Context context, uf6 uf6Var, TL_stories.MediaArea mediaArea) {
        super(context);
        this.a = mediaArea;
        this.b = uf6Var;
        addView(uf6Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        uf6 uf6Var = this.b;
        uf6Var.measure(i, i2);
        int measuredWidth = (uf6Var.getMeasuredWidth() - uf6Var.getPaddingLeft()) - uf6Var.getPaddingRight();
        int measuredHeight = (uf6Var.getMeasuredHeight() - uf6Var.getPaddingTop()) - uf6Var.getPaddingBottom();
        float f = measuredWidth;
        float f2 = f / 2.0f;
        uf6Var.setPivotX(uf6Var.getPaddingLeft() + f2);
        float f3 = measuredHeight;
        float f4 = f3 / 2.0f;
        uf6Var.setPivotY(uf6Var.getPaddingTop() + f4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f5 = size;
        float f6 = size2;
        float min = Math.min(f5 / f, f6 / f3);
        uf6Var.setTranslationX((f5 / 2.0f) - (f2 + uf6Var.getPaddingLeft()));
        uf6Var.setTranslationY((f6 / 2.0f) - (f4 + uf6Var.getPaddingTop()));
        uf6Var.setScaleX(min);
        uf6Var.setScaleY(min);
    }
}
