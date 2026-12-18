package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_stories;
public final class qqb extends FrameLayout {
    public final TL_stories.MediaArea a;
    public final mp6 b;

    public qqb(Context context, mp6 mp6Var, TL_stories.MediaArea mediaArea) {
        super(context);
        this.a = mediaArea;
        this.b = mp6Var;
        addView(mp6Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        mp6 mp6Var = this.b;
        mp6Var.measure(i, i2);
        int measuredWidth = (mp6Var.getMeasuredWidth() - mp6Var.getPaddingLeft()) - mp6Var.getPaddingRight();
        int measuredHeight = (mp6Var.getMeasuredHeight() - mp6Var.getPaddingTop()) - mp6Var.getPaddingBottom();
        float f = measuredWidth;
        float f2 = f / 2.0f;
        mp6Var.setPivotX(mp6Var.getPaddingLeft() + f2);
        float f3 = measuredHeight;
        float f4 = f3 / 2.0f;
        mp6Var.setPivotY(mp6Var.getPaddingTop() + f4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f5 = size;
        float f6 = size2;
        float min = Math.min(f5 / f, f6 / f3);
        mp6Var.setTranslationX((f5 / 2.0f) - (f2 + mp6Var.getPaddingLeft()));
        mp6Var.setTranslationY((f6 / 2.0f) - (f4 + mp6Var.getPaddingTop()));
        mp6Var.setScaleX(min);
        mp6Var.setScaleY(min);
    }
}
