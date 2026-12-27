package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;
public final class gh4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public gh4(y66 y66Var, RectF rectF) {
        this.a = (byte) 28;
        this.b = y66Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                qh4 qh4Var = (qh4) obj;
                qh4Var.p0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qh4Var.requestLayout();
                qh4Var.invalidate();
                return;
            case 1:
                ih4 ih4Var = (ih4) obj;
                ih4Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ih4Var.invalidate();
                return;
            case 2:
                fi4 fi4Var = (fi4) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < fi4Var.getChildCount()) {
                    fi4Var.getChildAt(i).setAlpha(floatValue);
                    i++;
                }
                return;
            case 3:
                fi4 fi4Var2 = (fi4) ((yh4) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fi4Var2.L = floatValue2;
                float min = Math.min(1.0f, floatValue2 * 1.4f);
                while (i < fi4Var2.getChildCount()) {
                    fi4Var2.getChildAt(i).setAlpha(min);
                    fi4Var2.getChildAt(i).setTranslationY((1.0f - fi4Var2.L) * an.M(6.0f));
                    i++;
                }
                fi4Var2.requestLayout();
                return;
            case 4:
                ai4 ai4Var = (ai4) obj;
                ai4Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ai4Var.b();
                ai4Var.invalidate();
                return;
            case 5:
                tn4 tn4Var = (tn4) obj;
                tn4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tn4Var.invalidate();
                return;
            case 6:
                ((so4) obj).f(valueAnimator);
                return;
            case 7:
                so4 so4Var = ((ko4) obj).F;
                so4Var.J.invalidate();
                so4Var.invalidate();
                return;
            case 8:
                tp4 tp4Var = (tp4) obj;
                tp4Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = tp4Var.c;
                imageView.setAlpha(floatValue3);
                float f2 = (floatValue3 * 0.5f) + 0.5f;
                imageView.setScaleX(f2);
                imageView.setScaleY(f2);
                View view = tp4Var.f;
                float f3 = 1.0f - floatValue3;
                view.setAlpha(f3);
                float f4 = (f3 * 0.5f) + 0.5f;
                view.setScaleX(f4);
                view.setScaleY(f4);
                return;
            case 9:
                gt4 gt4Var = (gt4) obj;
                gt4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gt4Var.i();
                return;
            case 10:
                ht4 ht4Var = (ht4) obj;
                ht4Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ht4Var.invalidate();
                return;
            case 11:
                ((mu4) obj).p.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                ((l35) obj).k1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 13:
                ((d65) obj).E0(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 14:
                v55 v55Var = (v55) obj;
                v55Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v55Var.invalidate();
                return;
            case 15:
                k65 k65Var = (k65) obj;
                k65Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k65Var.invalidateSelf();
                return;
            case 16:
                x65 x65Var = (x65) obj;
                x65Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x65Var.invalidate();
                bp4 bp4Var = x65Var.x;
                if (bp4Var != null) {
                    bp4Var.run();
                    return;
                }
                return;
            case 17:
                pl5 pl5Var = (pl5) obj;
                pl5Var.N2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pl5Var.F1(true);
                pl5Var.n1.invalidate();
                pl5Var.I1.invalidate();
                return;
            case 18:
                cl5 cl5Var = (cl5) obj;
                cl5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cl5Var.a.invalidate();
                return;
            case 19:
                fl5 fl5Var = (fl5) obj;
                fl5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pl5 pl5Var2 = fl5Var.L;
                pl5Var2.I1.invalidate();
                pl5Var2.S3.invalidate();
                pl5Var2.b.invalidate();
                pl5Var2.B1();
                return;
            case 20:
                wm5 wm5Var = (wm5) obj;
                um5 um5Var = wm5Var.a;
                if (!wm5Var.K) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    wm5Var.g0 = floatValue4;
                    wm5Var.Z.setPinnedProgress(floatValue4);
                    um5Var.setScaleX(1.0f - (wm5Var.g0 * 0.6f));
                    um5Var.setScaleY(1.0f - (wm5Var.g0 * 0.6f));
                    if (wm5Var.b0) {
                        wm5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 21:
                dn5 dn5Var = (dn5) obj;
                dn5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dn5Var.d();
                return;
            case 22:
                dp5 dp5Var = (dp5) obj;
                vg0 vg0Var = dp5Var.a;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (dp5Var.L) {
                    f = 1.0f - (0.18f * floatValue5);
                } else {
                    f = 0.82f + (0.18f * floatValue5);
                }
                vg0Var.setScaleX(f);
                vg0Var.setScaleY(f);
                if (!dp5Var.L) {
                    floatValue5 = 1.0f - floatValue5;
                }
                dp5Var.M = floatValue5;
                dp5Var.invalidate();
                return;
            case 23:
                ns5 ns5Var = (ns5) obj;
                ns5Var.D0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ns5Var.invalidate();
                return;
            case 24:
                f06 f06Var = (f06) obj;
                f06Var.getClass();
                f06Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 25:
                c66 c66Var = (c66) obj;
                c66Var.a2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c66Var.b.invalidate();
                return;
            case 26:
                c66 c66Var2 = ((b66) obj).e;
                c66Var2.d2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                c66Var2.b.invalidate();
                return;
            case 27:
                ((u66) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 28:
                y66 y66Var = (y66) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u66 u66Var = y66Var.E;
                if (u66Var != null) {
                    u66Var.setProgress(floatValue6);
                }
                y66Var.y(floatValue6);
                return;
            default:
                h96 h96Var = (h96) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h96Var.s = floatValue7;
                h96Var.d(floatValue7);
                return;
        }
    }

    public gh4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
