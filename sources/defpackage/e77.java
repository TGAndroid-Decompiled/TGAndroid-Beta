package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.BitmapDrawable;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class e77 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final KeyEvent.Callback g;

    public e77(KeyEvent.Callback callback, float f, float f2, float f3, float f4, int i, byte b) {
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
                j77 j77Var = (j77) callback;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j77Var.y = floatValue;
                float z = jo4.z(1.0f, f4, floatValue, f4);
                i77 i77Var = j77Var.E;
                i77Var.setScaleX(z);
                i77Var.setScaleY(z);
                i77Var.setTranslationX((1.0f - j77Var.y) * f3);
                i77Var.setTranslationY((1.0f - j77Var.y) * f2);
                int i2 = (int) ((1.0f - j77Var.y) * f);
                j77Var.h.N(i2, i2);
                float a = o4f.a((j77Var.y * 2.0f) - 1.0f, 0.0f, 1.0f);
                j77Var.c.setAlpha((int) (a * 255.0f));
                j77Var.d.setAlpha(a);
                j77Var.e.setAlpha(a);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = j77Var.f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((1.0f - j77Var.y) * i);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(a);
                BitmapDrawable bitmapDrawable = j77Var.x;
                if (bitmapDrawable != null) {
                    bitmapDrawable.setAlpha((int) (j77Var.y * 255.0f));
                }
                j77Var.n.setAlpha(a);
                return;
            default:
                u4d u4dVar = (u4d) callback;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f73 f73Var = f73.h;
                float interpolation = f73Var.getInterpolation(floatValue2);
                float interpolation2 = f73Var.getInterpolation(Math.min(1.0f, (floatValue2 * 320.0f) / 120.0f));
                u4dVar.d.setAlpha(((f3 - f4) * interpolation2) + f4);
                u4dVar.f.setAlpha(((f - f2) * interpolation2) + f2);
                FrameLayout frameLayout = u4dVar.e;
                frameLayout.getLayoutParams().width = Math.round(((u4dVar.E - i) * interpolation) + i);
                frameLayout.requestLayout();
                return;
        }
    }
}
