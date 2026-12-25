package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.BitmapDrawable;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class vd7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final KeyEvent.Callback g;

    public vd7(KeyEvent.Callback callback, float f, float f2, float f3, float f4, int i, byte b) {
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
                ae7 ae7Var = (ae7) callback;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ae7Var.y = floatValue;
                float z = pl4.z(1.0f, f4, floatValue, f4);
                zd7 zd7Var = ae7Var.H;
                zd7Var.setScaleX(z);
                zd7Var.setScaleY(z);
                zd7Var.setTranslationX((1.0f - ae7Var.y) * f3);
                zd7Var.setTranslationY((1.0f - ae7Var.y) * f2);
                int i2 = (int) ((1.0f - ae7Var.y) * f);
                ae7Var.h.N(i2, i2);
                float a = igf.a((ae7Var.y * 2.0f) - 1.0f, 0.0f, 1.0f);
                ae7Var.c.setAlpha((int) (a * 255.0f));
                ae7Var.d.setAlpha(a);
                ae7Var.e.setAlpha(a);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = ae7Var.f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((1.0f - ae7Var.y) * i);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(a);
                BitmapDrawable bitmapDrawable = ae7Var.x;
                if (bitmapDrawable != null) {
                    bitmapDrawable.setAlpha((int) (ae7Var.y * 255.0f));
                }
                ae7Var.n.setAlpha(a);
                return;
            default:
                jgd jgdVar = (jgd) callback;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k93 k93Var = k93.h;
                float interpolation = k93Var.getInterpolation(floatValue2);
                float interpolation2 = k93Var.getInterpolation(Math.min(1.0f, (floatValue2 * 320.0f) / 120.0f));
                jgdVar.d.setAlpha(((f3 - f4) * interpolation2) + f4);
                jgdVar.f.setAlpha(((f - f2) * interpolation2) + f2);
                FrameLayout frameLayout = jgdVar.e;
                frameLayout.getLayoutParams().width = Math.round(((jgdVar.H - i) * interpolation) + i);
                frameLayout.requestLayout();
                return;
        }
    }
}
