package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.BitmapDrawable;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class d47 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final KeyEvent.Callback g;

    public d47(KeyEvent.Callback callback, float f, float f2, float f3, float f4, int i, byte b) {
        this.a = b;
        this.g = callback;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = i;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = this.f;
        float f = this.e;
        float f2 = this.d;
        float f3 = this.c;
        float f4 = this.b;
        KeyEvent.Callback callback = this.g;
        switch (b) {
            case 0:
                i47 i47Var = (i47) callback;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i47Var.y = floatValue;
                float A = of4.A(1.0f, f4, floatValue, f4);
                h47 h47Var = i47Var.E;
                h47Var.setScaleX(A);
                h47Var.setScaleY(A);
                h47Var.setTranslationX((1.0f - i47Var.y) * f3);
                h47Var.setTranslationY((1.0f - i47Var.y) * f2);
                int i2 = (int) ((1.0f - i47Var.y) * f);
                i47Var.h.N(i2, i2);
                float a = aze.a((i47Var.y * 2.0f) - 1.0f, 0.0f, 1.0f);
                i47Var.c.setAlpha((int) (a * 255.0f));
                i47Var.d.setAlpha(a);
                i47Var.e.setAlpha(a);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = i47Var.f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((1.0f - i47Var.y) * i);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(a);
                BitmapDrawable bitmapDrawable = i47Var.x;
                if (bitmapDrawable != null) {
                    bitmapDrawable.setAlpha((int) (i47Var.y * 255.0f));
                }
                i47Var.n.setAlpha(a);
                return;
            default:
                mzc mzcVar = (mzc) callback;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q53 q53Var = q53.h;
                float interpolation = q53Var.getInterpolation(floatValue2);
                float interpolation2 = q53Var.getInterpolation(Math.min(1.0f, (floatValue2 * 320.0f) / 120.0f));
                mzcVar.d.setAlpha(((f3 - f4) * interpolation2) + f4);
                mzcVar.f.setAlpha(((f - f2) * interpolation2) + f2);
                FrameLayout frameLayout = mzcVar.e;
                frameLayout.getLayoutParams().width = Math.round(((mzcVar.E - i) * interpolation) + i);
                frameLayout.requestLayout();
                return;
        }
    }
}
