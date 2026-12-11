package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.BitmapDrawable;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class f67 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final KeyEvent.Callback g;

    public f67(KeyEvent.Callback callback, float f, float f2, float f3, float f4, int i, byte b) {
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
                k67 k67Var = (k67) callback;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k67Var.y = floatValue;
                float A = ah4.A(1.0f, f4, floatValue, f4);
                j67 j67Var = k67Var.E;
                j67Var.setScaleX(A);
                j67Var.setScaleY(A);
                j67Var.setTranslationX((1.0f - k67Var.y) * f3);
                j67Var.setTranslationY((1.0f - k67Var.y) * f2);
                int i2 = (int) ((1.0f - k67Var.y) * f);
                k67Var.h.N(i2, i2);
                float a = i2f.a((k67Var.y * 2.0f) - 1.0f, 0.0f, 1.0f);
                k67Var.c.setAlpha((int) (a * 255.0f));
                k67Var.d.setAlpha(a);
                k67Var.e.setAlpha(a);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = k67Var.f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((1.0f - k67Var.y) * i);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(a);
                BitmapDrawable bitmapDrawable = k67Var.x;
                if (bitmapDrawable != null) {
                    bitmapDrawable.setAlpha((int) (k67Var.y * 255.0f));
                }
                k67Var.n.setAlpha(a);
                return;
            default:
                o2d o2dVar = (o2d) callback;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r63 r63Var = r63.h;
                float interpolation = r63Var.getInterpolation(floatValue2);
                float interpolation2 = r63Var.getInterpolation(Math.min(1.0f, (floatValue2 * 320.0f) / 120.0f));
                o2dVar.d.setAlpha(((f3 - f4) * interpolation2) + f4);
                o2dVar.f.setAlpha(((f - f2) * interpolation2) + f2);
                FrameLayout frameLayout = o2dVar.e;
                frameLayout.getLayoutParams().width = Math.round(((o2dVar.E - i) * interpolation) + i);
                frameLayout.requestLayout();
                return;
        }
    }
}
