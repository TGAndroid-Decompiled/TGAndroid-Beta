package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.BitmapDrawable;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class r67 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final KeyEvent.Callback g;

    public r67(KeyEvent.Callback callback, float f, float f2, float f3, float f4, int i, byte b) {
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
                w67 w67Var = (w67) callback;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w67Var.y = floatValue;
                float A = bh4.A(1.0f, f4, floatValue, f4);
                v67 v67Var = w67Var.E;
                v67Var.setScaleX(A);
                v67Var.setScaleY(A);
                v67Var.setTranslationX((1.0f - w67Var.y) * f3);
                v67Var.setTranslationY((1.0f - w67Var.y) * f2);
                int i2 = (int) ((1.0f - w67Var.y) * f);
                w67Var.h.N(i2, i2);
                float a = r2f.a((w67Var.y * 2.0f) - 1.0f, 0.0f, 1.0f);
                w67Var.c.setAlpha((int) (a * 255.0f));
                w67Var.d.setAlpha(a);
                w67Var.e.setAlpha(a);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = w67Var.f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((1.0f - w67Var.y) * i);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(a);
                BitmapDrawable bitmapDrawable = w67Var.x;
                if (bitmapDrawable != null) {
                    bitmapDrawable.setAlpha((int) (w67Var.y * 255.0f));
                }
                w67Var.n.setAlpha(a);
                return;
            default:
                z2d z2dVar = (z2d) callback;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t63 t63Var = t63.h;
                float interpolation = t63Var.getInterpolation(floatValue2);
                float interpolation2 = t63Var.getInterpolation(Math.min(1.0f, (floatValue2 * 320.0f) / 120.0f));
                z2dVar.d.setAlpha(((f3 - f4) * interpolation2) + f4);
                z2dVar.f.setAlpha(((f - f2) * interpolation2) + f2);
                FrameLayout frameLayout = z2dVar.e;
                frameLayout.getLayoutParams().width = Math.round(((z2dVar.E - i) * interpolation) + i);
                frameLayout.requestLayout();
                return;
        }
    }
}
