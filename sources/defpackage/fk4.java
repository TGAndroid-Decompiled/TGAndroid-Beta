package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class fk4 extends FrameLayout implements ptb {
    public ura a;
    public ImageView b;
    public po2 c;
    public int d;
    public int e;

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.N6));
        hashSet.add(Integer.valueOf(xtb.k7));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        ura uraVar = this.a;
        int textHeight = ((i4 - i2) - uraVar.getTextHeight()) / 2;
        float f = 23.0f;
        if (pf6.a0) {
            int measuredWidth2 = getMeasuredWidth() - uraVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            M = measuredWidth2 - ol.M(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            M = ol.M(f);
        }
        uraVar.layout(M, textHeight, uraVar.getMeasuredWidth() + M, uraVar.getMeasuredHeight() + textHeight);
        if (!pf6.a0) {
            measuredWidth = ol.M(20.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - ol.M(20.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = ol.a;
        this.a.measure(op8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(50.0f), 1073741824));
        setMeasuredDimension(size, ol.M(50.0f));
    }

    @Override
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof po2) {
                    po2 po2Var = (po2) imageView.getDrawable();
                    int w0 = xtb.w0(null, xtb.N6, false);
                    int w02 = xtb.w0(null, xtb.k7, false);
                    if (po2Var != this.c || w0 != this.d || w02 != this.e) {
                        this.c = po2Var;
                        this.d = w0;
                        this.e = w02;
                        Drawable drawable = po2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = po2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY));
                        }
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }
}
