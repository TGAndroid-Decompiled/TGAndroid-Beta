package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.BitmapDrawable;
import android.view.KeyEvent;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class e37 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final KeyEvent.Callback g;

    public e37(KeyEvent.Callback callback, float f, float f2, float f3, float f4, int i, byte b) {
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
                j37 j37Var = (j37) callback;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j37Var.y = floatValue;
                float A = se4.A(1.0f, f4, floatValue, f4);
                i37 i37Var = j37Var.E;
                i37Var.setScaleX(A);
                i37Var.setScaleY(A);
                i37Var.setTranslationX((1.0f - j37Var.y) * f3);
                i37Var.setTranslationY((1.0f - j37Var.y) * f2);
                int i2 = (int) ((1.0f - j37Var.y) * f);
                j37Var.h.N(i2, i2);
                float a = xxe.a((j37Var.y * 2.0f) - 1.0f, 0.0f, 1.0f);
                j37Var.c.setAlpha((int) (a * 255.0f));
                j37Var.d.setAlpha(a);
                j37Var.e.setAlpha(a);
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = j37Var.f;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((1.0f - j37Var.y) * i);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(a);
                BitmapDrawable bitmapDrawable = j37Var.x;
                if (bitmapDrawable != null) {
                    bitmapDrawable.setAlpha((int) (j37Var.y * 255.0f));
                }
                j37Var.n.setAlpha(a);
                return;
            default:
                jyc jycVar = (jyc) callback;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v43 v43Var = v43.h;
                float interpolation = v43Var.getInterpolation(floatValue2);
                float interpolation2 = v43Var.getInterpolation(Math.min(1.0f, (floatValue2 * 320.0f) / 120.0f));
                jycVar.d.setAlpha(((f3 - f4) * interpolation2) + f4);
                jycVar.f.setAlpha(((f - f2) * interpolation2) + f2);
                FrameLayout frameLayout = jycVar.e;
                frameLayout.getLayoutParams().width = Math.round(((jycVar.E - i) * interpolation) + i);
                frameLayout.requestLayout();
                return;
        }
    }
}
