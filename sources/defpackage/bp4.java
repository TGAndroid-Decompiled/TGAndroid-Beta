package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class bp4 extends FrameLayout implements c6c {
    public t3b a;
    public ImageView b;
    public pq2 c;
    public int d;
    public int e;

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.H6));
        hashSet.add(Integer.valueOf(j6c.e7));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        t3b t3bVar = this.a;
        int textHeight = ((i4 - i2) - t3bVar.getTextHeight()) / 2;
        float f = 23.0f;
        if (on6.a0) {
            int measuredWidth2 = getMeasuredWidth() - t3bVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            M = measuredWidth2 - cm.M(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            M = cm.M(f);
        }
        t3bVar.layout(M, textHeight, t3bVar.getMeasuredWidth() + M, t3bVar.getMeasuredHeight() + textHeight);
        if (!on6.a0) {
            measuredWidth = cm.M(20.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - cm.M(20.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = cm.a;
        this.a.measure(wz8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), 1073741824));
        setMeasuredDimension(size, cm.M(50.0f));
    }

    @Override
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof pq2) {
                    pq2 pq2Var = (pq2) imageView.getDrawable();
                    int v0 = j6c.v0(null, j6c.H6, false);
                    int v02 = j6c.v0(null, j6c.e7, false);
                    if (pq2Var != this.c || v0 != this.d || v02 != this.e) {
                        this.c = pq2Var;
                        this.d = v0;
                        this.e = v02;
                        Drawable drawable = pq2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = pq2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY));
                        }
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }
}
