package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class kd4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public kd4(g16 g16Var, RectF rectF) {
        this.a = (byte) 25;
        this.b = g16Var;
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
                ((ck4) obj).f(valueAnimator);
                return;
            case 5:
                ck4 ck4Var = ((uj4) obj).F;
                ck4Var.G.invalidate();
                ck4Var.invalidate();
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
                no4 no4Var = (no4) obj;
                no4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                no4Var.i();
                return;
            case 8:
                oo4 oo4Var = (oo4) obj;
                oo4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oo4Var.invalidate();
                return;
            case 9:
                ((tp4) obj).o.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 10:
                ((py4) obj).h1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 11:
                a15 a15Var = (a15) obj;
                a15Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a15Var.invalidate();
                return;
            case 12:
                p15 p15Var = (p15) obj;
                p15Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p15Var.invalidateSelf();
                return;
            case 13:
                c25 c25Var = (c25) obj;
                c25Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c25Var.invalidate();
                mn4 mn4Var = c25Var.x;
                if (mn4Var != null) {
                    mn4Var.run();
                    return;
                }
                return;
            case 14:
                jg5 jg5Var = (jg5) obj;
                jg5Var.K2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jg5Var.F1(true);
                jg5Var.k1.invalidate();
                jg5Var.F1.invalidate();
                return;
            case 15:
                wf5 wf5Var = (wf5) obj;
                wf5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wf5Var.a.invalidate();
                return;
            case 16:
                zf5 zf5Var = (zf5) obj;
                zf5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jg5 jg5Var2 = zf5Var.L;
                jg5Var2.F1.invalidate();
                jg5Var2.P3.invalidate();
                jg5Var2.b.invalidate();
                jg5Var2.B1();
                return;
            case 17:
                qh5 qh5Var = (qh5) obj;
                oh5 oh5Var = qh5Var.a;
                if (!qh5Var.H) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    qh5Var.d0 = floatValue4;
                    qh5Var.W.setPinnedProgress(floatValue4);
                    oh5Var.setScaleX(1.0f - (qh5Var.d0 * 0.6f));
                    oh5Var.setScaleY(1.0f - (qh5Var.d0 * 0.6f));
                    if (qh5Var.Y) {
                        qh5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 18:
                xh5 xh5Var = (xh5) obj;
                xh5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xh5Var.d();
                return;
            case 19:
                xj5 xj5Var = (xj5) obj;
                mf0 mf0Var = xj5Var.a;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (xj5Var.I) {
                    f = 1.0f - (0.18f * floatValue5);
                } else {
                    f = 0.82f + (0.18f * floatValue5);
                }
                mf0Var.setScaleX(f);
                mf0Var.setScaleY(f);
                if (!xj5Var.I) {
                    floatValue5 = 1.0f - floatValue5;
                }
                xj5Var.J = floatValue5;
                xj5Var.invalidate();
                return;
            case 20:
                in5 in5Var = (in5) obj;
                in5Var.A0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                in5Var.invalidate();
                return;
            case 21:
                wu5 wu5Var = (wu5) obj;
                wu5Var.getClass();
                wu5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 22:
                k06 k06Var = (k06) obj;
                k06Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k06Var.b.invalidate();
                return;
            case 23:
                k06 k06Var2 = ((j06) obj).e;
                k06Var2.a2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                k06Var2.b.invalidate();
                return;
            case 24:
                ((c16) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 25:
                g16 g16Var = (g16) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c16 c16Var = g16Var.E;
                if (c16Var != null) {
                    c16Var.setProgress(floatValue6);
                }
                g16Var.y(floatValue6);
                return;
            case 26:
                n36 n36Var = (n36) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n36Var.s = floatValue7;
                n36Var.d(floatValue7);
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
                ag6 ag6Var = (ag6) obj;
                ag6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ag6Var.invalidateSelf();
                return;
            default:
                kf8 kf8Var = (kf8) obj;
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kf8Var.c.setAlpha(floatValue9);
                kf8Var.a.setAlpha(bm.V1(0.0f, 0.5f, floatValue9));
                kf8Var.invalidate();
                return;
        }
    }

    public kd4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
