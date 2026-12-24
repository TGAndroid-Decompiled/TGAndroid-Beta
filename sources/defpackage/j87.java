package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.BitmapDrawable;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class j87 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final KeyEvent.Callback g;

    public j87(KeyEvent.Callback callback, float f, float f2, float f3, float f4, int i, byte b) {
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
                o87 o87Var = (o87) callback;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o87Var.y = floatValue;
                float z = ho4.z(1.0f, f4, floatValue, f4);
                n87 n87Var = o87Var.E;
                n87Var.setScaleX(z);
                n87Var.setScaleY(z);
                n87Var.setTranslationX((1.0f - o87Var.y) * f3);
                n87Var.setTranslationY((1.0f - o87Var.y) * f2);
                int i2 = (int) ((1.0f - o87Var.y) * f);
                o87Var.h.N(i2, i2);
                float a = u7f.a((o87Var.y * 2.0f) - 1.0f, 0.0f, 1.0f);
                o87Var.c.setAlpha((int) (a * 255.0f));
                o87Var.d.setAlpha(a);
                o87Var.e.setAlpha(a);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = o87Var.f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((1.0f - o87Var.y) * i);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(a);
                BitmapDrawable bitmapDrawable = o87Var.x;
                if (bitmapDrawable != null) {
                    bitmapDrawable.setAlpha((int) (o87Var.y * 255.0f));
                }
                o87Var.n.setAlpha(a);
                return;
            default:
                d8d d8dVar = (d8d) callback;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a73 a73Var = a73.h;
                float interpolation = a73Var.getInterpolation(floatValue2);
                float interpolation2 = a73Var.getInterpolation(Math.min(1.0f, (floatValue2 * 320.0f) / 120.0f));
                d8dVar.d.setAlpha(((f3 - f4) * interpolation2) + f4);
                d8dVar.f.setAlpha(((f - f2) * interpolation2) + f2);
                FrameLayout frameLayout = d8dVar.e;
                frameLayout.getLayoutParams().width = Math.round(((d8dVar.E - i) * interpolation) + i);
                frameLayout.requestLayout();
                return;
        }
    }
}
