package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class gm4 extends FrameLayout implements rle {
    public bwa a;
    public ImageView b;
    public wo2 c;
    public int d;
    public int e;

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.H6));
        hashSet.add(Integer.valueOf(yle.e7));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        bwa bwaVar = this.a;
        int textHeight = ((i4 - i2) - bwaVar.getTextHeight()) / 2;
        float f = 23.0f;
        if (fj6.a0) {
            int measuredWidth2 = getMeasuredWidth() - bwaVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            M = measuredWidth2 - nm.M(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            M = nm.M(f);
        }
        bwaVar.layout(M, textHeight, bwaVar.getMeasuredWidth() + M, bwaVar.getMeasuredHeight() + textHeight);
        if (!fj6.a0) {
            measuredWidth = nm.M(20.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - nm.M(20.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = nm.a;
        this.a.measure(nu8.g(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), 1073741824));
        setMeasuredDimension(size, nm.M(50.0f));
    }

    @Override
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof wo2) {
                    wo2 wo2Var = (wo2) imageView.getDrawable();
                    int v0 = yle.v0(null, yle.H6, false);
                    int v02 = yle.v0(null, yle.e7, false);
                    if (wo2Var != this.c || v0 != this.d || v02 != this.e) {
                        this.c = wo2Var;
                        this.d = v0;
                        this.e = v02;
                        Drawable drawable = wo2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = wo2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY));
                        }
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }
}
