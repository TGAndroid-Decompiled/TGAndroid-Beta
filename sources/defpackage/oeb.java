package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_stories;
public final class oeb extends FrameLayout {
    public final TL_stories.MediaArea a;
    public final mh6 b;

    public oeb(Context context, mh6 mh6Var, TL_stories.MediaArea mediaArea) {
        super(context);
        this.a = mediaArea;
        this.b = mh6Var;
        addView(mh6Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        mh6 mh6Var = this.b;
        mh6Var.measure(i, i2);
        int measuredWidth = (mh6Var.getMeasuredWidth() - mh6Var.getPaddingLeft()) - mh6Var.getPaddingRight();
        int measuredHeight = (mh6Var.getMeasuredHeight() - mh6Var.getPaddingTop()) - mh6Var.getPaddingBottom();
        float f = measuredWidth;
        float f2 = f / 2.0f;
        mh6Var.setPivotX(mh6Var.getPaddingLeft() + f2);
        float f3 = measuredHeight;
        float f4 = f3 / 2.0f;
        mh6Var.setPivotY(mh6Var.getPaddingTop() + f4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f5 = size;
        float f6 = size2;
        float min = Math.min(f5 / f, f6 / f3);
        mh6Var.setTranslationX((f5 / 2.0f) - (f2 + mh6Var.getPaddingLeft()));
        mh6Var.setTranslationY((f6 / 2.0f) - (f4 + mh6Var.getPaddingTop()));
        mh6Var.setScaleX(min);
        mh6Var.setScaleY(min);
    }
}
