package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class pk4 extends FrameLayout implements evb {
    public gta a;
    public ImageView b;
    public qo2 c;
    public int d;
    public int e;

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.N6));
        hashSet.add(Integer.valueOf(lvb.k7));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        gta gtaVar = this.a;
        int textHeight = ((i4 - i2) - gtaVar.getTextHeight()) / 2;
        float f = 23.0f;
        if (ag6.a0) {
            int measuredWidth2 = getMeasuredWidth() - gtaVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            M = measuredWidth2 - pl.M(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            M = pl.M(f);
        }
        gtaVar.layout(M, textHeight, gtaVar.getMeasuredWidth() + M, gtaVar.getMeasuredHeight() + textHeight);
        if (!ag6.a0) {
            measuredWidth = pl.M(20.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - pl.M(20.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = pl.a;
        this.a.measure(xq8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), 1073741824));
        setMeasuredDimension(size, pl.M(50.0f));
    }

    @Override
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof qo2) {
                    qo2 qo2Var = (qo2) imageView.getDrawable();
                    int w0 = lvb.w0(null, lvb.N6, false);
                    int w02 = lvb.w0(null, lvb.k7, false);
                    if (qo2Var != this.c || w0 != this.d || w02 != this.e) {
                        this.c = qo2Var;
                        this.d = w0;
                        this.e = w02;
                        Drawable drawable = qo2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = qo2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY));
                        }
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }
}
