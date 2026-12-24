package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_stories;
public final class ssb extends FrameLayout {
    public final TL_stories.MediaArea a;
    public final vq6 b;

    public ssb(Context context, vq6 vq6Var, TL_stories.MediaArea mediaArea) {
        super(context);
        this.a = mediaArea;
        this.b = vq6Var;
        addView(vq6Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        vq6 vq6Var = this.b;
        vq6Var.measure(i, i2);
        int measuredWidth = (vq6Var.getMeasuredWidth() - vq6Var.getPaddingLeft()) - vq6Var.getPaddingRight();
        int measuredHeight = (vq6Var.getMeasuredHeight() - vq6Var.getPaddingTop()) - vq6Var.getPaddingBottom();
        float f = measuredWidth;
        float f2 = f / 2.0f;
        vq6Var.setPivotX(vq6Var.getPaddingLeft() + f2);
        float f3 = measuredHeight;
        float f4 = f3 / 2.0f;
        vq6Var.setPivotY(vq6Var.getPaddingTop() + f4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f5 = size;
        float f6 = size2;
        float min = Math.min(f5 / f, f6 / f3);
        vq6Var.setTranslationX((f5 / 2.0f) - (f2 + vq6Var.getPaddingLeft()));
        vq6Var.setTranslationY((f6 / 2.0f) - (f4 + vq6Var.getPaddingTop()));
        vq6Var.setScaleX(min);
        vq6Var.setScaleY(min);
    }
}
