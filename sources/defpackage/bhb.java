package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_stories;
public final class bhb extends FrameLayout {
    public final TL_stories.MediaArea a;
    public final gj6 b;

    public bhb(Context context, gj6 gj6Var, TL_stories.MediaArea mediaArea) {
        super(context);
        this.a = mediaArea;
        this.b = gj6Var;
        addView(gj6Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        gj6 gj6Var = this.b;
        gj6Var.measure(i, i2);
        int measuredWidth = (gj6Var.getMeasuredWidth() - gj6Var.getPaddingLeft()) - gj6Var.getPaddingRight();
        int measuredHeight = (gj6Var.getMeasuredHeight() - gj6Var.getPaddingTop()) - gj6Var.getPaddingBottom();
        float f = measuredWidth;
        float f2 = f / 2.0f;
        gj6Var.setPivotX(gj6Var.getPaddingLeft() + f2);
        float f3 = measuredHeight;
        float f4 = f3 / 2.0f;
        gj6Var.setPivotY(gj6Var.getPaddingTop() + f4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f5 = size;
        float f6 = size2;
        float min = Math.min(f5 / f, f6 / f3);
        gj6Var.setTranslationX((f5 / 2.0f) - (f2 + gj6Var.getPaddingLeft()));
        gj6Var.setTranslationY((f6 / 2.0f) - (f4 + gj6Var.getPaddingTop()));
        gj6Var.setScaleX(min);
        gj6Var.setScaleY(min);
    }
}
