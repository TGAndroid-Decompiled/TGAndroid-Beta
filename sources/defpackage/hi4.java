package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class hi4 extends FrameLayout implements hqb {
    public qoa a;
    public ImageView b;
    public in2 c;
    public int d;
    public int e;

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.N6));
        hashSet.add(Integer.valueOf(pqb.k7));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        qoa qoaVar = this.a;
        int textHeight = ((i4 - i2) - qoaVar.getTextHeight()) / 2;
        float f = 23.0f;
        if (sc6.a0) {
            int measuredWidth2 = getMeasuredWidth() - qoaVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            M = measuredWidth2 - gl.M(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            M = gl.M(f);
        }
        qoaVar.layout(M, textHeight, qoaVar.getMeasuredWidth() + M, qoaVar.getMeasuredHeight() + textHeight);
        if (!sc6.a0) {
            measuredWidth = gl.M(20.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - gl.M(20.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = gl.a;
        this.a.measure(km8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), 1073741824));
        setMeasuredDimension(size, gl.M(50.0f));
    }

    @Override
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof in2) {
                    in2 in2Var = (in2) imageView.getDrawable();
                    int w0 = pqb.w0(null, pqb.N6, false);
                    int w02 = pqb.w0(null, pqb.k7, false);
                    if (in2Var != this.c || w0 != this.d || w02 != this.e) {
                        this.c = in2Var;
                        this.d = w0;
                        this.e = w02;
                        Drawable drawable = in2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = in2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY));
                        }
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }
}
