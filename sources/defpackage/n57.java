package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.BitmapDrawable;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class n57 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final KeyEvent.Callback g;

    public n57(KeyEvent.Callback callback, float f, float f2, float f3, float f4, int i, byte b) {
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
                s57 s57Var = (s57) callback;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s57Var.y = floatValue;
                float A = xg4.A(1.0f, f4, floatValue, f4);
                r57 r57Var = s57Var.E;
                r57Var.setScaleX(A);
                r57Var.setScaleY(A);
                r57Var.setTranslationX((1.0f - s57Var.y) * f3);
                r57Var.setTranslationY((1.0f - s57Var.y) * f2);
                int i2 = (int) ((1.0f - s57Var.y) * f);
                s57Var.h.N(i2, i2);
                float a = t1f.a((s57Var.y * 2.0f) - 1.0f, 0.0f, 1.0f);
                s57Var.c.setAlpha((int) (a * 255.0f));
                s57Var.d.setAlpha(a);
                s57Var.e.setAlpha(a);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = s57Var.f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((1.0f - s57Var.y) * i);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(a);
                BitmapDrawable bitmapDrawable = s57Var.x;
                if (bitmapDrawable != null) {
                    bitmapDrawable.setAlpha((int) (s57Var.y * 255.0f));
                }
                s57Var.n.setAlpha(a);
                return;
            default:
                d2d d2dVar = (d2d) callback;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n63 n63Var = n63.h;
                float interpolation = n63Var.getInterpolation(floatValue2);
                float interpolation2 = n63Var.getInterpolation(Math.min(1.0f, (floatValue2 * 320.0f) / 120.0f));
                d2dVar.d.setAlpha(((f3 - f4) * interpolation2) + f4);
                d2dVar.f.setAlpha(((f - f2) * interpolation2) + f2);
                FrameLayout frameLayout = d2dVar.e;
                frameLayout.getLayoutParams().width = Math.round(((d2dVar.E - i) * interpolation) + i);
                frameLayout.requestLayout();
                return;
        }
    }
}
