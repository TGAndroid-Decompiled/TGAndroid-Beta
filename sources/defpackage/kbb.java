package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_stories;
public final class kbb extends FrameLayout {
    public final TL_stories.MediaArea a;
    public final pe6 b;

    public kbb(Context context, pe6 pe6Var, TL_stories.MediaArea mediaArea) {
        super(context);
        this.a = mediaArea;
        this.b = pe6Var;
        addView(pe6Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        pe6 pe6Var = this.b;
        pe6Var.measure(i, i2);
        int measuredWidth = (pe6Var.getMeasuredWidth() - pe6Var.getPaddingLeft()) - pe6Var.getPaddingRight();
        int measuredHeight = (pe6Var.getMeasuredHeight() - pe6Var.getPaddingTop()) - pe6Var.getPaddingBottom();
        float f = measuredWidth;
        float f2 = f / 2.0f;
        pe6Var.setPivotX(pe6Var.getPaddingLeft() + f2);
        float f3 = measuredHeight;
        float f4 = f3 / 2.0f;
        pe6Var.setPivotY(pe6Var.getPaddingTop() + f4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f5 = size;
        float f6 = size2;
        float min = Math.min(f5 / f, f6 / f3);
        pe6Var.setTranslationX((f5 / 2.0f) - (f2 + pe6Var.getPaddingLeft()));
        pe6Var.setTranslationY((f6 / 2.0f) - (f4 + pe6Var.getPaddingTop()));
        pe6Var.setScaleX(min);
        pe6Var.setScaleY(min);
    }
}
