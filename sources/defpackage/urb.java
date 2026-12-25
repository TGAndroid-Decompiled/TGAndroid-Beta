package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_stories;
public final class urb extends FrameLayout {
    public final TL_stories.MediaArea a;
    public final sq6 b;

    public urb(Context context, sq6 sq6Var, TL_stories.MediaArea mediaArea) {
        super(context);
        this.a = mediaArea;
        this.b = sq6Var;
        addView(sq6Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        sq6 sq6Var = this.b;
        sq6Var.measure(i, i2);
        int measuredWidth = (sq6Var.getMeasuredWidth() - sq6Var.getPaddingLeft()) - sq6Var.getPaddingRight();
        int measuredHeight = (sq6Var.getMeasuredHeight() - sq6Var.getPaddingTop()) - sq6Var.getPaddingBottom();
        float f = measuredWidth;
        float f2 = f / 2.0f;
        sq6Var.setPivotX(sq6Var.getPaddingLeft() + f2);
        float f3 = measuredHeight;
        float f4 = f3 / 2.0f;
        sq6Var.setPivotY(sq6Var.getPaddingTop() + f4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f5 = size;
        float f6 = size2;
        float min = Math.min(f5 / f, f6 / f3);
        sq6Var.setTranslationX((f5 / 2.0f) - (f2 + sq6Var.getPaddingLeft()));
        sq6Var.setTranslationY((f6 / 2.0f) - (f4 + sq6Var.getPaddingTop()));
        sq6Var.setScaleX(min);
        sq6Var.setScaleY(min);
    }
}
