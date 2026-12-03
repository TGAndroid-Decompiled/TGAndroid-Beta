package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.BitmapDrawable;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class v47 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final KeyEvent.Callback g;

    public v47(KeyEvent.Callback callback, float f, float f2, float f3, float f4, int i, byte b) {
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
                a57 a57Var = (a57) callback;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a57Var.y = floatValue;
                float A = ig4.A(1.0f, f4, floatValue, f4);
                z47 z47Var = a57Var.E;
                z47Var.setScaleX(A);
                z47Var.setScaleY(A);
                z47Var.setTranslationX((1.0f - a57Var.y) * f3);
                z47Var.setTranslationY((1.0f - a57Var.y) * f2);
                int i2 = (int) ((1.0f - a57Var.y) * f);
                a57Var.h.N(i2, i2);
                float a = yze.a((a57Var.y * 2.0f) - 1.0f, 0.0f, 1.0f);
                a57Var.c.setAlpha((int) (a * 255.0f));
                a57Var.d.setAlpha(a);
                a57Var.e.setAlpha(a);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = a57Var.f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((1.0f - a57Var.y) * i);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(a);
                BitmapDrawable bitmapDrawable = a57Var.x;
                if (bitmapDrawable != null) {
                    bitmapDrawable.setAlpha((int) (a57Var.y * 255.0f));
                }
                a57Var.n.setAlpha(a);
                return;
            default:
                i0d i0dVar = (i0d) callback;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j63 j63Var = j63.h;
                float interpolation = j63Var.getInterpolation(floatValue2);
                float interpolation2 = j63Var.getInterpolation(Math.min(1.0f, (floatValue2 * 320.0f) / 120.0f));
                i0dVar.d.setAlpha(((f3 - f4) * interpolation2) + f4);
                i0dVar.f.setAlpha(((f - f2) * interpolation2) + f2);
                FrameLayout frameLayout = i0dVar.e;
                frameLayout.getLayoutParams().width = Math.round(((i0dVar.E - i) * interpolation) + i);
                frameLayout.requestLayout();
                return;
        }
    }
}
