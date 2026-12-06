package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class rk4 extends FrameLayout implements kvb {
    public tta a;
    public ImageView b;
    public uo2 c;
    public int d;
    public int e;

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.N6));
        hashSet.add(Integer.valueOf(svb.k7));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M;
        int measuredWidth;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        tta ttaVar = this.a;
        int textHeight = ((i4 - i2) - ttaVar.getTextHeight()) / 2;
        float f = 23.0f;
        if (fg6.a0) {
            int measuredWidth2 = getMeasuredWidth() - ttaVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            M = measuredWidth2 - ul.M(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            M = ul.M(f);
        }
        ttaVar.layout(M, textHeight, ttaVar.getMeasuredWidth() + M, ttaVar.getMeasuredHeight() + textHeight);
        if (!fg6.a0) {
            measuredWidth = ul.M(20.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - ul.M(20.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = ul.a;
        this.a.measure(er8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ul.M(50.0f), 1073741824));
        setMeasuredDimension(size, ul.M(50.0f));
    }

    @Override
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof uo2) {
                    uo2 uo2Var = (uo2) imageView.getDrawable();
                    int x0 = svb.x0(null, svb.N6, false);
                    int x02 = svb.x0(null, svb.k7, false);
                    if (uo2Var != this.c || x0 != this.d || x02 != this.e) {
                        this.c = uo2Var;
                        this.d = x0;
                        this.e = x02;
                        Drawable drawable = uo2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = uo2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(x02, PorterDuff.Mode.MULTIPLY));
                        }
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }
}
