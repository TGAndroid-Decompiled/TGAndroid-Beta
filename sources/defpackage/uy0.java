package defpackage;

import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
public final class uy0 extends DrawableWrapper {
    public final byte a = 0;
    public Object b;

    public uy0(ScrollSlidingTextTabStrip scrollSlidingTextTabStrip, xv9 xv9Var) {
        super(xv9Var);
        this.b = scrollSlidingTextTabStrip;
    }

    @Override
    public final ColorFilter getColorFilter() {
        switch (this.a) {
            case 0:
                return (ColorFilter) this.b;
            default:
                return super.getColorFilter();
        }
    }

    @Override
    public final boolean getPadding(Rect rect) {
        switch (this.a) {
            case 1:
                if (((ScrollSlidingTextTabStrip) this.b).m0) {
                    rect.set(0, 0, 0, 0);
                    return false;
                }
                rect.set(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
                return true;
            default:
                return super.getPadding(rect);
        }
    }

    @Override
    public final void onBoundsChange(Rect rect) {
        switch (this.a) {
            case 1:
                Drawable drawable = getDrawable();
                if (drawable != null) {
                    int height = rect.height();
                    int i = ScrollSlidingTextTabStrip.q0;
                    int d = ((ScrollSlidingTextTabStrip) this.b).d(height);
                    drawable.setBounds(bm.M(4.0f) + rect.left, rect.top + d, rect.right - bm.M(4.0f), rect.bottom - d);
                    return;
                }
                return;
            default:
                super.onBoundsChange(rect);
                return;
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        switch (this.a) {
            case 0:
                this.b = colorFilter;
                super.setColorFilter(colorFilter);
                return;
            default:
                super.setColorFilter(colorFilter);
                return;
        }
    }

    public uy0(Drawable drawable) {
        super(drawable);
    }
}
