package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class gq4 extends FrameLayout implements w6c {
    public q4b a;
    public ImageView b;
    public qr2 c;
    public int d;
    public int e;

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.H6));
        hashSet.add(Integer.valueOf(d7c.e7));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        q4b q4bVar = this.a;
        int textHeight = ((i4 - i2) - q4bVar.getTextHeight()) / 2;
        float f = 23.0f;
        if (uo6.a0) {
            int measuredWidth2 = getMeasuredWidth() - q4bVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            M = measuredWidth2 - cn.M(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            M = cn.M(f);
        }
        q4bVar.layout(M, textHeight, q4bVar.getMeasuredWidth() + M, q4bVar.getMeasuredHeight() + textHeight);
        if (!uo6.a0) {
            measuredWidth = cn.M(20.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - cn.M(20.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = cn.a;
        this.a.measure(k09.g(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(50.0f), 1073741824));
        setMeasuredDimension(size, cn.M(50.0f));
    }

    @Override
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof qr2) {
                    qr2 qr2Var = (qr2) imageView.getDrawable();
                    int v0 = d7c.v0(null, d7c.H6, false);
                    int v02 = d7c.v0(null, d7c.e7, false);
                    if (qr2Var != this.c || v0 != this.d || v02 != this.e) {
                        this.c = qr2Var;
                        this.d = v0;
                        this.e = v02;
                        Drawable drawable = qr2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = qr2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY));
                        }
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }
}
