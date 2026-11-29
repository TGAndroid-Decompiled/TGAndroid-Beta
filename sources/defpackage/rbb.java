package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_stories;
public final class rbb extends FrameLayout {
    public final TL_stories.MediaArea a;
    public final kf6 b;

    public rbb(Context context, kf6 kf6Var, TL_stories.MediaArea mediaArea) {
        super(context);
        this.a = mediaArea;
        this.b = kf6Var;
        addView(kf6Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        kf6 kf6Var = this.b;
        kf6Var.measure(i, i2);
        int measuredWidth = (kf6Var.getMeasuredWidth() - kf6Var.getPaddingLeft()) - kf6Var.getPaddingRight();
        int measuredHeight = (kf6Var.getMeasuredHeight() - kf6Var.getPaddingTop()) - kf6Var.getPaddingBottom();
        float f = measuredWidth;
        float f2 = f / 2.0f;
        kf6Var.setPivotX(kf6Var.getPaddingLeft() + f2);
        float f3 = measuredHeight;
        float f4 = f3 / 2.0f;
        kf6Var.setPivotY(kf6Var.getPaddingTop() + f4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f5 = size;
        float f6 = size2;
        float min = Math.min(f5 / f, f6 / f3);
        kf6Var.setTranslationX((f5 / 2.0f) - (f2 + kf6Var.getPaddingLeft()));
        kf6Var.setTranslationY((f6 / 2.0f) - (f4 + kf6Var.getPaddingTop()));
        kf6Var.setScaleX(min);
        kf6Var.setScaleY(min);
    }
}
