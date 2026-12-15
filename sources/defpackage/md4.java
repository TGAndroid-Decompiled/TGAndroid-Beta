package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class md4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public md4(s06 s06Var, RectF rectF) {
        this.a = (byte) 25;
        this.b = s06Var;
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
                ud4 ud4Var = (ud4) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < ud4Var.getChildCount()) {
                    ud4Var.getChildAt(i).setAlpha(floatValue);
                    i++;
                }
                return;
            case 1:
                ud4 ud4Var2 = (ud4) ((nd4) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ud4Var2.I = floatValue2;
                float min = Math.min(1.0f, floatValue2 * 1.4f);
                while (i < ud4Var2.getChildCount()) {
                    ud4Var2.getChildAt(i).setAlpha(min);
                    ud4Var2.getChildAt(i).setTranslationY((1.0f - ud4Var2.I) * bm.M(6.0f));
                    i++;
                }
                ud4Var2.requestLayout();
                return;
            case 2:
                pd4 pd4Var = (pd4) obj;
                pd4Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pd4Var.b();
                pd4Var.invalidate();
                return;
            case 3:
                gj4 gj4Var = (gj4) obj;
                gj4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gj4Var.invalidate();
                return;
            case 4:
                ((fk4) obj).f(valueAnimator);
                return;
            case 5:
                fk4 fk4Var = ((xj4) obj).F;
                fk4Var.G.invalidate();
                fk4Var.invalidate();
                return;
            case 6:
                dl4 dl4Var = (dl4) obj;
                dl4Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = dl4Var.c;
                imageView.setAlpha(floatValue3);
                float f3 = (floatValue3 * 0.5f) + 0.5f;
                imageView.setScaleX(f3);
                imageView.setScaleY(f3);
                View view = dl4Var.f;
                float f4 = 1.0f - floatValue3;
                view.setAlpha(f4);
                float f5 = (f4 * 0.5f) + 0.5f;
                view.setScaleX(f5);
                view.setScaleY(f5);
                return;
            case 7:
                oo4 oo4Var = (oo4) obj;
                oo4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oo4Var.i();
                return;
            case 8:
                po4 po4Var = (po4) obj;
                po4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                po4Var.invalidate();
                return;
            case 9:
                ((tp4) obj).o.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 10:
                ((iy4) obj).h1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 11:
                q05 q05Var = (q05) obj;
                q05Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q05Var.invalidate();
                return;
            case 12:
                f15 f15Var = (f15) obj;
                f15Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f15Var.invalidateSelf();
                return;
            case 13:
                s15 s15Var = (s15) obj;
                s15Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s15Var.invalidate();
                kl4 kl4Var = s15Var.x;
                if (kl4Var != null) {
                    kl4Var.run();
                    return;
                }
                return;
            case 14:
                uf5 uf5Var = (uf5) obj;
                uf5Var.K2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uf5Var.E1(true);
                uf5Var.k1.invalidate();
                uf5Var.F1.invalidate();
                return;
            case 15:
                hf5 hf5Var = (hf5) obj;
                hf5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hf5Var.a.invalidate();
                return;
            case 16:
                kf5 kf5Var = (kf5) obj;
                kf5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uf5 uf5Var2 = kf5Var.L;
                uf5Var2.F1.invalidate();
                uf5Var2.P3.invalidate();
                uf5Var2.b.invalidate();
                uf5Var2.A1();
                return;
            case 17:
                ch5 ch5Var = (ch5) obj;
                ah5 ah5Var = ch5Var.a;
                if (!ch5Var.H) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    ch5Var.d0 = floatValue4;
                    ch5Var.W.setPinnedProgress(floatValue4);
                    ah5Var.setScaleX(1.0f - (ch5Var.d0 * 0.6f));
                    ah5Var.setScaleY(1.0f - (ch5Var.d0 * 0.6f));
                    if (ch5Var.Y) {
                        ch5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 18:
                jh5 jh5Var = (jh5) obj;
                jh5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jh5Var.d();
                return;
            case 19:
                jj5 jj5Var = (jj5) obj;
                mf0 mf0Var = jj5Var.a;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (jj5Var.I) {
                    f = 1.0f - (0.18f * floatValue5);
                } else {
                    f = 0.82f + (0.18f * floatValue5);
                }
                mf0Var.setScaleX(f);
                mf0Var.setScaleY(f);
                if (!jj5Var.I) {
                    floatValue5 = 1.0f - floatValue5;
                }
                jj5Var.J = floatValue5;
                jj5Var.invalidate();
                return;
            case 20:
                um5 um5Var = (um5) obj;
                um5Var.A0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                um5Var.invalidate();
                return;
            case 21:
                ju5 ju5Var = (ju5) obj;
                ju5Var.getClass();
                ju5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 22:
                wz5 wz5Var = (wz5) obj;
                wz5Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wz5Var.b.invalidate();
                return;
            case 23:
                wz5 wz5Var2 = ((vz5) obj).e;
                wz5Var2.a2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wz5Var2.b.invalidate();
                return;
            case 24:
                ((o06) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 25:
                s06 s06Var = (s06) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o06 o06Var = s06Var.E;
                if (o06Var != null) {
                    o06Var.setProgress(floatValue6);
                }
                s06Var.y(floatValue6);
                return;
            case 26:
                z26 z26Var = (z26) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z26Var.s = floatValue7;
                z26Var.d(floatValue7);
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
                lf6 lf6Var = (lf6) obj;
                lf6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lf6Var.invalidateSelf();
                return;
            default:
                sd8 sd8Var = (sd8) obj;
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sd8Var.c.setAlpha(floatValue9);
                sd8Var.a.setAlpha(bm.U1(0.0f, 0.5f, floatValue9));
                sd8Var.invalidate();
                return;
        }
    }

    public md4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
