package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class oi4 extends FrameLayout implements qrb {
    public xpa a;
    public ImageView b;
    public jn2 c;
    public int d;
    public int e;

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.N6));
        hashSet.add(Integer.valueOf(xrb.k7));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        xpa xpaVar = this.a;
        int textHeight = ((i4 - i2) - xpaVar.getTextHeight()) / 2;
        float f = 23.0f;
        if (xd6.a0) {
            int measuredWidth2 = getMeasuredWidth() - xpaVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            M = measuredWidth2 - hl.M(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            M = hl.M(f);
        }
        xpaVar.layout(M, textHeight, xpaVar.getMeasuredWidth() + M, xpaVar.getMeasuredHeight() + textHeight);
        if (!xd6.a0) {
            measuredWidth = hl.M(20.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - hl.M(20.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = hl.a;
        this.a.measure(tn8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(50.0f), 1073741824));
        setMeasuredDimension(size, hl.M(50.0f));
    }

    @Override
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof jn2) {
                    jn2 jn2Var = (jn2) imageView.getDrawable();
                    int w0 = xrb.w0(null, xrb.N6, false);
                    int w02 = xrb.w0(null, xrb.k7, false);
                    if (jn2Var != this.c || w0 != this.d || w02 != this.e) {
                        this.c = jn2Var;
                        this.d = w0;
                        this.e = w02;
                        Drawable drawable = jn2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = jn2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY));
                        }
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }
}
