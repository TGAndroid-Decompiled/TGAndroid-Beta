package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class kl4 extends FrameLayout implements xxb {
    public wva a;
    public ImageView b;
    public lp2 c;
    public int d;
    public int e;

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.H6));
        hashSet.add(Integer.valueOf(eyb.e7));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        wva wvaVar = this.a;
        int textHeight = ((i4 - i2) - wvaVar.getTextHeight()) / 2;
        float f = 23.0f;
        if (ii6.a0) {
            int measuredWidth2 = getMeasuredWidth() - wvaVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            M = measuredWidth2 - bm.M(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            M = bm.M(f);
        }
        wvaVar.layout(M, textHeight, wvaVar.getMeasuredWidth() + M, wvaVar.getMeasuredHeight() + textHeight);
        if (!ii6.a0) {
            measuredWidth = bm.M(20.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - bm.M(20.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = bm.a;
        this.a.measure(dt8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), 1073741824));
        setMeasuredDimension(size, bm.M(50.0f));
    }

    @Override
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof lp2) {
                    lp2 lp2Var = (lp2) imageView.getDrawable();
                    int v0 = eyb.v0(null, eyb.H6, false);
                    int v02 = eyb.v0(null, eyb.e7, false);
                    if (lp2Var != this.c || v0 != this.d || v02 != this.e) {
                        this.c = lp2Var;
                        this.d = v0;
                        this.e = v02;
                        Drawable drawable = lp2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = lp2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY));
                        }
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }
}
