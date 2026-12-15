package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class jl4 extends FrameLayout implements vxb {
    public vva a;
    public ImageView b;
    public lp2 c;
    public int d;
    public int e;

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.H6));
        hashSet.add(Integer.valueOf(cyb.e7));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        vva vvaVar = this.a;
        int textHeight = ((i4 - i2) - vvaVar.getTextHeight()) / 2;
        float f = 23.0f;
        if (hi6.a0) {
            int measuredWidth2 = getMeasuredWidth() - vvaVar.getMeasuredWidth();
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
        vvaVar.layout(M, textHeight, vvaVar.getMeasuredWidth() + M, vvaVar.getMeasuredHeight() + textHeight);
        if (!hi6.a0) {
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
        this.a.measure(ct8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), 1073741824));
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
                    int v0 = cyb.v0(null, cyb.H6, false);
                    int v02 = cyb.v0(null, cyb.e7, false);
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
                bg4.g(e, true);
            }
        }
    }
}
