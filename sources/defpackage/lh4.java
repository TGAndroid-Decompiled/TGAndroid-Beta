package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;
public final class lh4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public lh4(d76 d76Var, RectF rectF) {
        this.a = (byte) 28;
        this.b = d76Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                vh4 vh4Var = (vh4) obj;
                vh4Var.p0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vh4Var.requestLayout();
                vh4Var.invalidate();
                return;
            case 1:
                nh4 nh4Var = (nh4) obj;
                nh4Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh4Var.invalidate();
                return;
            case 2:
                ki4 ki4Var = (ki4) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < ki4Var.getChildCount()) {
                    ki4Var.getChildAt(i).setAlpha(floatValue);
                    i++;
                }
                return;
            case 3:
                ki4 ki4Var2 = (ki4) ((di4) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ki4Var2.L = floatValue2;
                float min = Math.min(1.0f, floatValue2 * 1.4f);
                while (i < ki4Var2.getChildCount()) {
                    ki4Var2.getChildAt(i).setAlpha(min);
                    ki4Var2.getChildAt(i).setTranslationY((1.0f - ki4Var2.L) * cn.M(6.0f));
                    i++;
                }
                ki4Var2.requestLayout();
                return;
            case 4:
                fi4 fi4Var = (fi4) obj;
                fi4Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fi4Var.b();
                fi4Var.invalidate();
                return;
            case 5:
                yn4 yn4Var = (yn4) obj;
                yn4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yn4Var.invalidate();
                return;
            case 6:
                ((ap4) obj).f(valueAnimator);
                return;
            case 7:
                ap4 ap4Var = ((ro4) obj).F;
                ap4Var.J.invalidate();
                ap4Var.invalidate();
                return;
            case 8:
                aq4 aq4Var = (aq4) obj;
                aq4Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = aq4Var.c;
                imageView.setAlpha(floatValue3);
                float f2 = (floatValue3 * 0.5f) + 0.5f;
                imageView.setScaleX(f2);
                imageView.setScaleY(f2);
                View view = aq4Var.f;
                float f3 = 1.0f - floatValue3;
                view.setAlpha(f3);
                float f4 = (f3 * 0.5f) + 0.5f;
                view.setScaleX(f4);
                view.setScaleY(f4);
                return;
            case 9:
                lt4 lt4Var = (lt4) obj;
                lt4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lt4Var.i();
                return;
            case 10:
                mt4 mt4Var = (mt4) obj;
                mt4Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mt4Var.invalidate();
                return;
            case 11:
                ((qu4) obj).p.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                ((o35) obj).k1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 13:
                ((g65) obj).G0(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 14:
                y55 y55Var = (y55) obj;
                y55Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y55Var.invalidate();
                return;
            case 15:
                n65 n65Var = (n65) obj;
                n65Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n65Var.invalidateSelf();
                return;
            case 16:
                a75 a75Var = (a75) obj;
                a75Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a75Var.invalidate();
                yo4 yo4Var = a75Var.x;
                if (yo4Var != null) {
                    yo4Var.run();
                    return;
                }
                return;
            case 17:
                ul5 ul5Var = (ul5) obj;
                ul5Var.N2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ul5Var.F1(true);
                ul5Var.n1.invalidate();
                ul5Var.I1.invalidate();
                return;
            case 18:
                hl5 hl5Var = (hl5) obj;
                hl5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hl5Var.a.invalidate();
                return;
            case 19:
                kl5 kl5Var = (kl5) obj;
                kl5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ul5 ul5Var2 = kl5Var.L;
                ul5Var2.I1.invalidate();
                ul5Var2.S3.invalidate();
                ul5Var2.b.invalidate();
                ul5Var2.B1();
                return;
            case 20:
                bn5 bn5Var = (bn5) obj;
                zm5 zm5Var = bn5Var.a;
                if (!bn5Var.K) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    bn5Var.g0 = floatValue4;
                    bn5Var.Z.setPinnedProgress(floatValue4);
                    zm5Var.setScaleX(1.0f - (bn5Var.g0 * 0.6f));
                    zm5Var.setScaleY(1.0f - (bn5Var.g0 * 0.6f));
                    if (bn5Var.b0) {
                        bn5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 21:
                in5 in5Var = (in5) obj;
                in5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                in5Var.d();
                return;
            case 22:
                ip5 ip5Var = (ip5) obj;
                yg0 yg0Var = ip5Var.a;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (ip5Var.L) {
                    f = 1.0f - (0.18f * floatValue5);
                } else {
                    f = 0.82f + (0.18f * floatValue5);
                }
                yg0Var.setScaleX(f);
                yg0Var.setScaleY(f);
                if (!ip5Var.L) {
                    floatValue5 = 1.0f - floatValue5;
                }
                ip5Var.M = floatValue5;
                ip5Var.invalidate();
                return;
            case 23:
                ss5 ss5Var = (ss5) obj;
                ss5Var.D0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ss5Var.invalidate();
                return;
            case 24:
                j06 j06Var = (j06) obj;
                j06Var.getClass();
                j06Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 25:
                h66 h66Var = (h66) obj;
                h66Var.a2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h66Var.b.invalidate();
                return;
            case 26:
                h66 h66Var2 = ((g66) obj).e;
                h66Var2.d2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                h66Var2.b.invalidate();
                return;
            case 27:
                ((z66) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 28:
                d76 d76Var = (d76) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z66 z66Var = d76Var.E;
                if (z66Var != null) {
                    z66Var.setProgress(floatValue6);
                }
                d76Var.y(floatValue6);
                return;
            default:
                m96 m96Var = (m96) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m96Var.s = floatValue7;
                m96Var.d(floatValue7);
                return;
        }
    }

    public lh4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
