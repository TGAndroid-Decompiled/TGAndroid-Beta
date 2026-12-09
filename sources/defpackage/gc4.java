package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class gc4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public gc4(wz5 wz5Var, RectF rectF) {
        this.a = (byte) 27;
        this.b = wz5Var;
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
                qc4 qc4Var = (qc4) obj;
                qc4Var.l0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qc4Var.requestLayout();
                qc4Var.invalidate();
                return;
            case 1:
                ic4 ic4Var = (ic4) obj;
                ic4Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ic4Var.invalidate();
                return;
            case 2:
                fd4 fd4Var = (fd4) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < fd4Var.getChildCount()) {
                    fd4Var.getChildAt(i).setAlpha(floatValue);
                    i++;
                }
                return;
            case 3:
                fd4 fd4Var2 = (fd4) ((yc4) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fd4Var2.I = floatValue2;
                float min = Math.min(1.0f, floatValue2 * 1.4f);
                while (i < fd4Var2.getChildCount()) {
                    fd4Var2.getChildAt(i).setAlpha(min);
                    fd4Var2.getChildAt(i).setTranslationY((1.0f - fd4Var2.I) * bm.M(6.0f));
                    i++;
                }
                fd4Var2.requestLayout();
                return;
            case 4:
                ad4 ad4Var = (ad4) obj;
                ad4Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ad4Var.b();
                ad4Var.invalidate();
                return;
            case 5:
                ti4 ti4Var = (ti4) obj;
                ti4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ti4Var.invalidate();
                return;
            case 6:
                ((rj4) obj).f(valueAnimator);
                return;
            case 7:
                rj4 rj4Var = ((jj4) obj).F;
                rj4Var.G.invalidate();
                rj4Var.invalidate();
                return;
            case 8:
                qk4 qk4Var = (qk4) obj;
                qk4Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = qk4Var.c;
                imageView.setAlpha(floatValue3);
                float f3 = (floatValue3 * 0.5f) + 0.5f;
                imageView.setScaleX(f3);
                imageView.setScaleY(f3);
                View view = qk4Var.f;
                float f4 = 1.0f - floatValue3;
                view.setAlpha(f4);
                float f5 = (f4 * 0.5f) + 0.5f;
                view.setScaleX(f5);
                view.setScaleY(f5);
                return;
            case 9:
                zn4 zn4Var = (zn4) obj;
                zn4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zn4Var.i();
                return;
            case 10:
                ao4 ao4Var = (ao4) obj;
                ao4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ao4Var.invalidate();
                return;
            case 11:
                ((gp4) obj).o.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                ((ux4) obj).h1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 13:
                yz4 yz4Var = (yz4) obj;
                yz4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yz4Var.invalidate();
                return;
            case 14:
                n05 n05Var = (n05) obj;
                n05Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n05Var.invalidateSelf();
                return;
            case 15:
                b15 b15Var = (b15) obj;
                b15Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b15Var.invalidate();
                ok4 ok4Var = b15Var.x;
                if (ok4Var != null) {
                    ok4Var.run();
                    return;
                }
                return;
            case 16:
                xe5 xe5Var = (xe5) obj;
                xe5Var.K2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xe5Var.E1(true);
                xe5Var.k1.invalidate();
                xe5Var.F1.invalidate();
                return;
            case 17:
                ke5 ke5Var = (ke5) obj;
                ke5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ke5Var.a.invalidate();
                return;
            case 18:
                ne5 ne5Var = (ne5) obj;
                ne5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xe5 xe5Var2 = ne5Var.L;
                xe5Var2.F1.invalidate();
                xe5Var2.P3.invalidate();
                xe5Var2.b.invalidate();
                xe5Var2.A1();
                return;
            case 19:
                fg5 fg5Var = (fg5) obj;
                dg5 dg5Var = fg5Var.a;
                if (!fg5Var.H) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    fg5Var.d0 = floatValue4;
                    fg5Var.W.setPinnedProgress(floatValue4);
                    dg5Var.setScaleX(1.0f - (fg5Var.d0 * 0.6f));
                    dg5Var.setScaleY(1.0f - (fg5Var.d0 * 0.6f));
                    if (fg5Var.Y) {
                        fg5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 20:
                mg5 mg5Var = (mg5) obj;
                mg5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mg5Var.d();
                return;
            case 21:
                ni5 ni5Var = (ni5) obj;
                lf0 lf0Var = ni5Var.a;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (ni5Var.I) {
                    f = 1.0f - (0.18f * floatValue5);
                } else {
                    f = 0.82f + (0.18f * floatValue5);
                }
                lf0Var.setScaleX(f);
                lf0Var.setScaleY(f);
                if (!ni5Var.I) {
                    floatValue5 = 1.0f - floatValue5;
                }
                ni5Var.J = floatValue5;
                ni5Var.invalidate();
                return;
            case 22:
                yl5 yl5Var = (yl5) obj;
                yl5Var.A0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                yl5Var.invalidate();
                return;
            case 23:
                nt5 nt5Var = (nt5) obj;
                nt5Var.getClass();
                nt5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 24:
                az5 az5Var = (az5) obj;
                az5Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                az5Var.b.invalidate();
                return;
            case 25:
                az5 az5Var2 = ((zy5) obj).e;
                az5Var2.a2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                az5Var2.b.invalidate();
                return;
            case 26:
                ((sz5) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 27:
                wz5 wz5Var = (wz5) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sz5 sz5Var = wz5Var.E;
                if (sz5Var != null) {
                    sz5Var.setProgress(floatValue6);
                }
                wz5Var.y(floatValue6);
                return;
            case 28:
                d26 d26Var = (d26) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d26Var.s = floatValue7;
                d26Var.d(floatValue7);
                return;
            default:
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
        }
    }

    public gc4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
