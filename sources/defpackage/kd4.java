package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class kd4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public kd4(q06 q06Var, RectF rectF) {
        this.a = (byte) 25;
        this.b = q06Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        float f2;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                sd4 sd4Var = (sd4) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < sd4Var.getChildCount()) {
                    sd4Var.getChildAt(i).setAlpha(floatValue);
                    i++;
                }
                return;
            case 1:
                sd4 sd4Var2 = (sd4) ((ld4) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sd4Var2.I = floatValue2;
                float min = Math.min(1.0f, floatValue2 * 1.4f);
                while (i < sd4Var2.getChildCount()) {
                    sd4Var2.getChildAt(i).setAlpha(min);
                    sd4Var2.getChildAt(i).setTranslationY((1.0f - sd4Var2.I) * bm.M(6.0f));
                    i++;
                }
                sd4Var2.requestLayout();
                return;
            case 2:
                nd4 nd4Var = (nd4) obj;
                nd4Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nd4Var.b();
                nd4Var.invalidate();
                return;
            case 3:
                ej4 ej4Var = (ej4) obj;
                ej4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ej4Var.invalidate();
                return;
            case 4:
                ((dk4) obj).f(valueAnimator);
                return;
            case 5:
                dk4 dk4Var = ((vj4) obj).F;
                dk4Var.G.invalidate();
                dk4Var.invalidate();
                return;
            case 6:
                bl4 bl4Var = (bl4) obj;
                bl4Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = bl4Var.c;
                imageView.setAlpha(floatValue3);
                float f3 = (floatValue3 * 0.5f) + 0.5f;
                imageView.setScaleX(f3);
                imageView.setScaleY(f3);
                View view = bl4Var.f;
                float f4 = 1.0f - floatValue3;
                view.setAlpha(f4);
                float f5 = (f4 * 0.5f) + 0.5f;
                view.setScaleX(f5);
                view.setScaleY(f5);
                return;
            case 7:
                mo4 mo4Var = (mo4) obj;
                mo4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mo4Var.i();
                return;
            case 8:
                no4 no4Var = (no4) obj;
                no4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                no4Var.invalidate();
                return;
            case 9:
                ((rp4) obj).o.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 10:
                ((gy4) obj).h1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 11:
                o05 o05Var = (o05) obj;
                o05Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o05Var.invalidate();
                return;
            case 12:
                d15 d15Var = (d15) obj;
                d15Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d15Var.invalidateSelf();
                return;
            case 13:
                q15 q15Var = (q15) obj;
                q15Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q15Var.invalidate();
                il4 il4Var = q15Var.x;
                if (il4Var != null) {
                    il4Var.run();
                    return;
                }
                return;
            case 14:
                sf5 sf5Var = (sf5) obj;
                sf5Var.K2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sf5Var.E1(true);
                sf5Var.k1.invalidate();
                sf5Var.F1.invalidate();
                return;
            case 15:
                ff5 ff5Var = (ff5) obj;
                ff5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ff5Var.a.invalidate();
                return;
            case 16:
                if5 if5Var = (if5) obj;
                if5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sf5 sf5Var2 = if5Var.L;
                sf5Var2.F1.invalidate();
                sf5Var2.P3.invalidate();
                sf5Var2.b.invalidate();
                sf5Var2.A1();
                return;
            case 17:
                ah5 ah5Var = (ah5) obj;
                yg5 yg5Var = ah5Var.a;
                if (!ah5Var.H) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    ah5Var.d0 = floatValue4;
                    ah5Var.W.setPinnedProgress(floatValue4);
                    yg5Var.setScaleX(1.0f - (ah5Var.d0 * 0.6f));
                    yg5Var.setScaleY(1.0f - (ah5Var.d0 * 0.6f));
                    if (ah5Var.Y) {
                        ah5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 18:
                hh5 hh5Var = (hh5) obj;
                hh5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hh5Var.d();
                return;
            case 19:
                hj5 hj5Var = (hj5) obj;
                mf0 mf0Var = hj5Var.a;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (hj5Var.I) {
                    f = 1.0f - (0.18f * floatValue5);
                } else {
                    f = 0.82f + (0.18f * floatValue5);
                }
                mf0Var.setScaleX(f);
                mf0Var.setScaleY(f);
                if (!hj5Var.I) {
                    floatValue5 = 1.0f - floatValue5;
                }
                hj5Var.J = floatValue5;
                hj5Var.invalidate();
                return;
            case 20:
                sm5 sm5Var = (sm5) obj;
                sm5Var.A0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                sm5Var.invalidate();
                return;
            case 21:
                hu5 hu5Var = (hu5) obj;
                hu5Var.getClass();
                hu5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 22:
                uz5 uz5Var = (uz5) obj;
                uz5Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uz5Var.b.invalidate();
                return;
            case 23:
                uz5 uz5Var2 = ((tz5) obj).e;
                uz5Var2.a2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                uz5Var2.b.invalidate();
                return;
            case 24:
                ((m06) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 25:
                q06 q06Var = (q06) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m06 m06Var = q06Var.E;
                if (m06Var != null) {
                    m06Var.setProgress(floatValue6);
                }
                q06Var.y(floatValue6);
                return;
            case 26:
                x26 x26Var = (x26) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x26Var.s = floatValue7;
                x26Var.d(floatValue7);
                return;
            case 27:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                int i2 = LimitPreviewView.p0;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue8 < 0.5f) {
                    f2 = (floatValue8 / 0.5f) * (-7.0f);
                } else {
                    f2 = (1.0f - ((floatValue8 - 0.5f) / 0.5f)) * (-7.0f);
                }
                limitPreviewView.c0 = f2;
                return;
            case 28:
                jf6 jf6Var = (jf6) obj;
                jf6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jf6Var.invalidateSelf();
                return;
            default:
                pd8 pd8Var = (pd8) obj;
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pd8Var.c.setAlpha(floatValue9);
                pd8Var.a.setAlpha(bm.U1(0.0f, 0.5f, floatValue9));
                pd8Var.invalidate();
                return;
        }
    }

    public kd4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
