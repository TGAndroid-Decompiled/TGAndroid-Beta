package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class nh4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public nh4(g76 g76Var, RectF rectF) {
        this.a = (byte) 27;
        this.b = g76Var;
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
                xh4 xh4Var = (xh4) obj;
                xh4Var.p0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xh4Var.requestLayout();
                xh4Var.invalidate();
                return;
            case 1:
                ph4 ph4Var = (ph4) obj;
                ph4Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ph4Var.invalidate();
                return;
            case 2:
                mi4 mi4Var = (mi4) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < mi4Var.getChildCount()) {
                    mi4Var.getChildAt(i).setAlpha(floatValue);
                    i++;
                }
                return;
            case 3:
                mi4 mi4Var2 = (mi4) ((fi4) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mi4Var2.L = floatValue2;
                float min = Math.min(1.0f, floatValue2 * 1.4f);
                while (i < mi4Var2.getChildCount()) {
                    mi4Var2.getChildAt(i).setAlpha(min);
                    mi4Var2.getChildAt(i).setTranslationY((1.0f - mi4Var2.L) * cn.M(6.0f));
                    i++;
                }
                mi4Var2.requestLayout();
                return;
            case 4:
                hi4 hi4Var = (hi4) obj;
                hi4Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hi4Var.b();
                hi4Var.invalidate();
                return;
            case 5:
                ao4 ao4Var = (ao4) obj;
                ao4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ao4Var.invalidate();
                return;
            case 6:
                ((bp4) obj).f(valueAnimator);
                return;
            case 7:
                bp4 bp4Var = ((to4) obj).F;
                bp4Var.J.invalidate();
                bp4Var.invalidate();
                return;
            case 8:
                cq4 cq4Var = (cq4) obj;
                cq4Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = cq4Var.c;
                imageView.setAlpha(floatValue3);
                float f3 = (floatValue3 * 0.5f) + 0.5f;
                imageView.setScaleX(f3);
                imageView.setScaleY(f3);
                View view = cq4Var.f;
                float f4 = 1.0f - floatValue3;
                view.setAlpha(f4);
                float f5 = (f4 * 0.5f) + 0.5f;
                view.setScaleX(f5);
                view.setScaleY(f5);
                return;
            case 9:
                nt4 nt4Var = (nt4) obj;
                nt4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nt4Var.i();
                return;
            case 10:
                ot4 ot4Var = (ot4) obj;
                ot4Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ot4Var.invalidate();
                return;
            case 11:
                ((su4) obj).p.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                ((q35) obj).k1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 13:
                b65 b65Var = (b65) obj;
                b65Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b65Var.invalidate();
                return;
            case 14:
                q65 q65Var = (q65) obj;
                q65Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q65Var.invalidateSelf();
                return;
            case 15:
                d75 d75Var = (d75) obj;
                d75Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d75Var.invalidate();
                dp4 dp4Var = d75Var.x;
                if (dp4Var != null) {
                    dp4Var.run();
                    return;
                }
                return;
            case 16:
                yl5 yl5Var = (yl5) obj;
                yl5Var.N2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yl5Var.F1(true);
                yl5Var.n1.invalidate();
                yl5Var.I1.invalidate();
                return;
            case 17:
                ll5 ll5Var = (ll5) obj;
                ll5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ll5Var.a.invalidate();
                return;
            case 18:
                ol5 ol5Var = (ol5) obj;
                ol5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yl5 yl5Var2 = ol5Var.L;
                yl5Var2.I1.invalidate();
                yl5Var2.S3.invalidate();
                yl5Var2.b.invalidate();
                yl5Var2.B1();
                return;
            case 19:
                fn5 fn5Var = (fn5) obj;
                dn5 dn5Var = fn5Var.a;
                if (!fn5Var.K) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    fn5Var.g0 = floatValue4;
                    fn5Var.Z.setPinnedProgress(floatValue4);
                    dn5Var.setScaleX(1.0f - (fn5Var.g0 * 0.6f));
                    dn5Var.setScaleY(1.0f - (fn5Var.g0 * 0.6f));
                    if (fn5Var.b0) {
                        fn5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 20:
                mn5 mn5Var = (mn5) obj;
                mn5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mn5Var.d();
                return;
            case 21:
                mp5 mp5Var = (mp5) obj;
                yg0 yg0Var = mp5Var.a;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (mp5Var.L) {
                    f = 1.0f - (0.18f * floatValue5);
                } else {
                    f = 0.82f + (0.18f * floatValue5);
                }
                yg0Var.setScaleX(f);
                yg0Var.setScaleY(f);
                if (!mp5Var.L) {
                    floatValue5 = 1.0f - floatValue5;
                }
                mp5Var.M = floatValue5;
                mp5Var.invalidate();
                return;
            case 22:
                ws5 ws5Var = (ws5) obj;
                ws5Var.D0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ws5Var.invalidate();
                return;
            case 23:
                n06 n06Var = (n06) obj;
                n06Var.getClass();
                n06Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 24:
                k66 k66Var = (k66) obj;
                k66Var.a2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k66Var.b.invalidate();
                return;
            case 25:
                k66 k66Var2 = ((j66) obj).e;
                k66Var2.d2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                k66Var2.b.invalidate();
                return;
            case 26:
                ((c76) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 27:
                g76 g76Var = (g76) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c76 c76Var = g76Var.E;
                if (c76Var != null) {
                    c76Var.setProgress(floatValue6);
                }
                g76Var.y(floatValue6);
                return;
            case 28:
                p96 p96Var = (p96) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p96Var.s = floatValue7;
                p96Var.d(floatValue7);
                return;
            default:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                int i2 = LimitPreviewView.s0;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue8 < 0.5f) {
                    f2 = (floatValue8 / 0.5f) * (-7.0f);
                } else {
                    f2 = (1.0f - ((floatValue8 - 0.5f) / 0.5f)) * (-7.0f);
                }
                limitPreviewView.f0 = f2;
                return;
        }
    }

    public nh4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
