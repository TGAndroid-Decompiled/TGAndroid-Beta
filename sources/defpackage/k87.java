package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.BitmapDrawable;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class k87 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final KeyEvent.Callback g;

    public k87(KeyEvent.Callback callback, float f, float f2, float f3, float f4, int i, byte b) {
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
                p87 p87Var = (p87) callback;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p87Var.y = floatValue;
                float z = sh4.z(1.0f, f4, floatValue, f4);
                o87 o87Var = p87Var.H;
                o87Var.setScaleX(z);
                o87Var.setScaleY(z);
                o87Var.setTranslationX((1.0f - p87Var.y) * f3);
                o87Var.setTranslationY((1.0f - p87Var.y) * f2);
                int i2 = (int) ((1.0f - p87Var.y) * f);
                p87Var.h.N(i2, i2);
                float a = mvh.a((p87Var.y * 2.0f) - 1.0f, 0.0f, 1.0f);
                p87Var.c.setAlpha((int) (a * 255.0f));
                p87Var.d.setAlpha(a);
                p87Var.e.setAlpha(a);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = p87Var.f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((1.0f - p87Var.y) * i);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(a);
                BitmapDrawable bitmapDrawable = p87Var.x;
                if (bitmapDrawable != null) {
                    bitmapDrawable.setAlpha((int) (p87Var.y * 255.0f));
                }
                p87Var.n.setAlpha(a);
                return;
            default:
                fvf fvfVar = (fvf) callback;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i63 i63Var = i63.h;
                float interpolation = i63Var.getInterpolation(floatValue2);
                float interpolation2 = i63Var.getInterpolation(Math.min(1.0f, (floatValue2 * 320.0f) / 120.0f));
                fvfVar.d.setAlpha(((f3 - f4) * interpolation2) + f4);
                fvfVar.f.setAlpha(((f - f2) * interpolation2) + f2);
                FrameLayout frameLayout = fvfVar.e;
                frameLayout.getLayoutParams().width = Math.round(((fvfVar.H - i) * interpolation) + i);
                frameLayout.requestLayout();
                return;
        }
    }
}
