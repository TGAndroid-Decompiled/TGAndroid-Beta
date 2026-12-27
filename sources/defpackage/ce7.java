package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.BitmapDrawable;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ce7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final KeyEvent.Callback g;

    public ce7(KeyEvent.Callback callback, float f, float f2, float f3, float f4, int i, byte b) {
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
                he7 he7Var = (he7) callback;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                he7Var.y = floatValue;
                float z = kl4.z(1.0f, f4, floatValue, f4);
                ge7 ge7Var = he7Var.H;
                ge7Var.setScaleX(z);
                ge7Var.setScaleY(z);
                ge7Var.setTranslationX((1.0f - he7Var.y) * f3);
                ge7Var.setTranslationY((1.0f - he7Var.y) * f2);
                int i2 = (int) ((1.0f - he7Var.y) * f);
                he7Var.h.N(i2, i2);
                float a = x0h.a((he7Var.y * 2.0f) - 1.0f, 0.0f, 1.0f);
                he7Var.c.setAlpha((int) (a * 255.0f));
                he7Var.d.setAlpha(a);
                he7Var.e.setAlpha(a);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = he7Var.f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((1.0f - he7Var.y) * i);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(a);
                BitmapDrawable bitmapDrawable = he7Var.x;
                if (bitmapDrawable != null) {
                    bitmapDrawable.setAlpha((int) (he7Var.y * 255.0f));
                }
                he7Var.n.setAlpha(a);
                return;
            default:
                b1f b1fVar = (b1f) callback;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d93 d93Var = d93.h;
                float interpolation = d93Var.getInterpolation(floatValue2);
                float interpolation2 = d93Var.getInterpolation(Math.min(1.0f, (floatValue2 * 320.0f) / 120.0f));
                b1fVar.d.setAlpha(((f3 - f4) * interpolation2) + f4);
                b1fVar.f.setAlpha(((f - f2) * interpolation2) + f2);
                FrameLayout frameLayout = b1fVar.e;
                frameLayout.getLayoutParams().width = Math.round(((b1fVar.H - i) * interpolation) + i);
                frameLayout.requestLayout();
                return;
        }
    }
}
