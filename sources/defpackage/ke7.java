package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.BitmapDrawable;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ke7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final KeyEvent.Callback g;

    public ke7(KeyEvent.Callback callback, float f, float f2, float f3, float f4, int i, byte b) {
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
                pe7 pe7Var = (pe7) callback;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pe7Var.y = floatValue;
                float z = rl4.z(1.0f, f4, floatValue, f4);
                oe7 oe7Var = pe7Var.H;
                oe7Var.setScaleX(z);
                oe7Var.setScaleY(z);
                oe7Var.setTranslationX((1.0f - pe7Var.y) * f3);
                oe7Var.setTranslationY((1.0f - pe7Var.y) * f2);
                int i2 = (int) ((1.0f - pe7Var.y) * f);
                pe7Var.h.N(i2, i2);
                float a = qhf.a((pe7Var.y * 2.0f) - 1.0f, 0.0f, 1.0f);
                pe7Var.c.setAlpha((int) (a * 255.0f));
                pe7Var.d.setAlpha(a);
                pe7Var.e.setAlpha(a);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = pe7Var.f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((1.0f - pe7Var.y) * i);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(a);
                BitmapDrawable bitmapDrawable = pe7Var.x;
                if (bitmapDrawable != null) {
                    bitmapDrawable.setAlpha((int) (pe7Var.y * 255.0f));
                }
                pe7Var.n.setAlpha(a);
                return;
            default:
                shd shdVar = (shd) callback;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m93 m93Var = m93.h;
                float interpolation = m93Var.getInterpolation(floatValue2);
                float interpolation2 = m93Var.getInterpolation(Math.min(1.0f, (floatValue2 * 320.0f) / 120.0f));
                shdVar.d.setAlpha(((f3 - f4) * interpolation2) + f4);
                shdVar.f.setAlpha(((f - f2) * interpolation2) + f2);
                FrameLayout frameLayout = shdVar.e;
                frameLayout.getLayoutParams().width = Math.round(((shdVar.H - i) * interpolation) + i);
                frameLayout.requestLayout();
                return;
        }
    }
}
