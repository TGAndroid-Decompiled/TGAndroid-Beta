package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.BitmapDrawable;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class h57 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final KeyEvent.Callback g;

    public h57(KeyEvent.Callback callback, float f, float f2, float f3, float f4, int i, byte b) {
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
                m57 m57Var = (m57) callback;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m57Var.y = floatValue;
                float A = tg4.A(1.0f, f4, floatValue, f4);
                l57 l57Var = m57Var.E;
                l57Var.setScaleX(A);
                l57Var.setScaleY(A);
                l57Var.setTranslationX((1.0f - m57Var.y) * f3);
                l57Var.setTranslationY((1.0f - m57Var.y) * f2);
                int i2 = (int) ((1.0f - m57Var.y) * f);
                m57Var.h.N(i2, i2);
                float a = p1f.a((m57Var.y * 2.0f) - 1.0f, 0.0f, 1.0f);
                m57Var.c.setAlpha((int) (a * 255.0f));
                m57Var.d.setAlpha(a);
                m57Var.e.setAlpha(a);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = m57Var.f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((1.0f - m57Var.y) * i);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(a);
                BitmapDrawable bitmapDrawable = m57Var.x;
                if (bitmapDrawable != null) {
                    bitmapDrawable.setAlpha((int) (m57Var.y * 255.0f));
                }
                m57Var.n.setAlpha(a);
                return;
            default:
                w1d w1dVar = (w1d) callback;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j63 j63Var = j63.h;
                float interpolation = j63Var.getInterpolation(floatValue2);
                float interpolation2 = j63Var.getInterpolation(Math.min(1.0f, (floatValue2 * 320.0f) / 120.0f));
                w1dVar.d.setAlpha(((f3 - f4) * interpolation2) + f4);
                w1dVar.f.setAlpha(((f - f2) * interpolation2) + f2);
                FrameLayout frameLayout = w1dVar.e;
                frameLayout.getLayoutParams().width = Math.round(((w1dVar.E - i) * interpolation) + i);
                frameLayout.requestLayout();
                return;
        }
    }
}
