package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_stories;
public final class udb extends FrameLayout {
    public final TL_stories.MediaArea a;
    public final sg6 b;

    public udb(Context context, sg6 sg6Var, TL_stories.MediaArea mediaArea) {
        super(context);
        this.a = mediaArea;
        this.b = sg6Var;
        addView(sg6Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        sg6 sg6Var = this.b;
        sg6Var.measure(i, i2);
        int measuredWidth = (sg6Var.getMeasuredWidth() - sg6Var.getPaddingLeft()) - sg6Var.getPaddingRight();
        int measuredHeight = (sg6Var.getMeasuredHeight() - sg6Var.getPaddingTop()) - sg6Var.getPaddingBottom();
        float f = measuredWidth;
        float f2 = f / 2.0f;
        sg6Var.setPivotX(sg6Var.getPaddingLeft() + f2);
        float f3 = measuredHeight;
        float f4 = f3 / 2.0f;
        sg6Var.setPivotY(sg6Var.getPaddingTop() + f4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f5 = size;
        float f6 = size2;
        float min = Math.min(f5 / f, f6 / f3);
        sg6Var.setTranslationX((f5 / 2.0f) - (f2 + sg6Var.getPaddingLeft()));
        sg6Var.setTranslationY((f6 / 2.0f) - (f4 + sg6Var.getPaddingTop()));
        sg6Var.setScaleX(min);
        sg6Var.setScaleY(min);
    }
}
