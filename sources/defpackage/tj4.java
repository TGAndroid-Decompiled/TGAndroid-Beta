package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class tj4 extends FrameLayout implements tue {
    public kpa a;
    public ImageView b;
    public in2 c;
    public int d;
    public int e;

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.H6));
        hashSet.add(Integer.valueOf(ave.e7));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        kpa kpaVar = this.a;
        int textHeight = ((i4 - i2) - kpaVar.getTextHeight()) / 2;
        float f = 23.0f;
        if (rf6.a0) {
            int measuredWidth2 = getMeasuredWidth() - kpaVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            M = measuredWidth2 - pm.M(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            M = pm.M(f);
        }
        kpaVar.layout(M, textHeight, kpaVar.getMeasuredWidth() + M, kpaVar.getMeasuredHeight() + textHeight);
        if (!rf6.a0) {
            measuredWidth = pm.M(20.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - pm.M(20.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = pm.a;
        this.a.measure(qp8.g(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), 1073741824));
        setMeasuredDimension(size, pm.M(50.0f));
    }

    @Override
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof in2) {
                    in2 in2Var = (in2) imageView.getDrawable();
                    int v0 = ave.v0(null, ave.H6, false);
                    int v02 = ave.v0(null, ave.e7, false);
                    if (in2Var != this.c || v0 != this.d || v02 != this.e) {
                        this.c = in2Var;
                        this.d = v0;
                        this.e = v02;
                        Drawable drawable = in2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = in2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY));
                        }
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }
}
