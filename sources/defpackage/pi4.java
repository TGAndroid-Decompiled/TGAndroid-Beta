package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.HashSet;
public final class pi4 extends FrameLayout implements tqb {
    public yoa a;
    public ImageView b;
    public go2 c;
    public int d;
    public int e;

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.N6));
        hashSet.add(Integer.valueOf(brb.k7));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int L;
        int measuredWidth;
        ImageView imageView = this.b;
        int i5 = i3 - i;
        yoa yoaVar = this.a;
        int textHeight = ((i4 - i2) - yoaVar.getTextHeight()) / 2;
        float f = 23.0f;
        if (nd6.a0) {
            int measuredWidth2 = getMeasuredWidth() - yoaVar.getMeasuredWidth();
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            L = measuredWidth2 - hm.L(f);
        } else {
            if (imageView.getVisibility() == 0) {
                f = 64.0f;
            }
            L = hm.L(f);
        }
        yoaVar.layout(L, textHeight, yoaVar.getMeasuredWidth() + L, yoaVar.getMeasuredHeight() + textHeight);
        if (!nd6.a0) {
            measuredWidth = hm.L(20.0f);
        } else {
            measuredWidth = (i5 - imageView.getMeasuredWidth()) - hm.L(20.0f);
        }
        imageView.layout(measuredWidth, 0, imageView.getMeasuredWidth() + measuredWidth, imageView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        Typeface typeface = hm.a;
        this.a.measure(um8.f(94.0f, size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(20.0f), 1073741824));
        this.b.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(50.0f), 1073741824));
        setMeasuredDimension(size, hm.L(50.0f));
    }

    @Override
    public final void updateColors() {
        ImageView imageView = this.b;
        if (imageView != null) {
            try {
                if (imageView.getDrawable() instanceof go2) {
                    go2 go2Var = (go2) imageView.getDrawable();
                    int w0 = brb.w0(null, brb.N6, false);
                    int w02 = brb.w0(null, brb.k7, false);
                    if (go2Var != this.c || w0 != this.d || w02 != this.e) {
                        this.c = go2Var;
                        this.d = w0;
                        this.e = w02;
                        Drawable drawable = go2Var.a;
                        if (drawable != null) {
                            drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
                        }
                        Drawable drawable2 = go2Var.b;
                        if (drawable2 != null) {
                            drawable2.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY));
                        }
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }
}
