package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class nd4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public nd4(t06 t06Var, RectF rectF) {
        this.a = (byte) 25;
        this.b = t06Var;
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
                vd4 vd4Var = (vd4) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < vd4Var.getChildCount()) {
                    vd4Var.getChildAt(i).setAlpha(floatValue);
                    i++;
                }
                return;
            case 1:
                vd4 vd4Var2 = (vd4) ((od4) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vd4Var2.I = floatValue2;
                float min = Math.min(1.0f, floatValue2 * 1.4f);
                while (i < vd4Var2.getChildCount()) {
                    vd4Var2.getChildAt(i).setAlpha(min);
                    vd4Var2.getChildAt(i).setTranslationY((1.0f - vd4Var2.I) * bm.M(6.0f));
                    i++;
                }
                vd4Var2.requestLayout();
                return;
            case 2:
                qd4 qd4Var = (qd4) obj;
                qd4Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qd4Var.b();
                qd4Var.invalidate();
                return;
            case 3:
                hj4 hj4Var = (hj4) obj;
                hj4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hj4Var.invalidate();
                return;
            case 4:
                ((gk4) obj).f(valueAnimator);
                return;
            case 5:
                gk4 gk4Var = ((yj4) obj).F;
                gk4Var.G.invalidate();
                gk4Var.invalidate();
                return;
            case 6:
                el4 el4Var = (el4) obj;
                el4Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = el4Var.c;
                imageView.setAlpha(floatValue3);
                float f3 = (floatValue3 * 0.5f) + 0.5f;
                imageView.setScaleX(f3);
                imageView.setScaleY(f3);
                View view = el4Var.f;
                float f4 = 1.0f - floatValue3;
                view.setAlpha(f4);
                float f5 = (f4 * 0.5f) + 0.5f;
                view.setScaleX(f5);
                view.setScaleY(f5);
                return;
            case 7:
                po4 po4Var = (po4) obj;
                po4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                po4Var.i();
                return;
            case 8:
                qo4 qo4Var = (qo4) obj;
                qo4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qo4Var.invalidate();
                return;
            case 9:
                ((up4) obj).o.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 10:
                ((jy4) obj).h1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 11:
                r05 r05Var = (r05) obj;
                r05Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r05Var.invalidate();
                return;
            case 12:
                g15 g15Var = (g15) obj;
                g15Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g15Var.invalidateSelf();
                return;
            case 13:
                t15 t15Var = (t15) obj;
                t15Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t15Var.invalidate();
                ll4 ll4Var = t15Var.x;
                if (ll4Var != null) {
                    ll4Var.run();
                    return;
                }
                return;
            case 14:
                vf5 vf5Var = (vf5) obj;
                vf5Var.K2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vf5Var.E1(true);
                vf5Var.k1.invalidate();
                vf5Var.F1.invalidate();
                return;
            case 15:
                if5 if5Var = (if5) obj;
                if5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if5Var.a.invalidate();
                return;
            case 16:
                lf5 lf5Var = (lf5) obj;
                lf5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vf5 vf5Var2 = lf5Var.L;
                vf5Var2.F1.invalidate();
                vf5Var2.P3.invalidate();
                vf5Var2.b.invalidate();
                vf5Var2.A1();
                return;
            case 17:
                dh5 dh5Var = (dh5) obj;
                bh5 bh5Var = dh5Var.a;
                if (!dh5Var.H) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    dh5Var.d0 = floatValue4;
                    dh5Var.W.setPinnedProgress(floatValue4);
                    bh5Var.setScaleX(1.0f - (dh5Var.d0 * 0.6f));
                    bh5Var.setScaleY(1.0f - (dh5Var.d0 * 0.6f));
                    if (dh5Var.Y) {
                        dh5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 18:
                kh5 kh5Var = (kh5) obj;
                kh5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kh5Var.d();
                return;
            case 19:
                kj5 kj5Var = (kj5) obj;
                mf0 mf0Var = kj5Var.a;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (kj5Var.I) {
                    f = 1.0f - (0.18f * floatValue5);
                } else {
                    f = 0.82f + (0.18f * floatValue5);
                }
                mf0Var.setScaleX(f);
                mf0Var.setScaleY(f);
                if (!kj5Var.I) {
                    floatValue5 = 1.0f - floatValue5;
                }
                kj5Var.J = floatValue5;
                kj5Var.invalidate();
                return;
            case 20:
                vm5 vm5Var = (vm5) obj;
                vm5Var.A0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                vm5Var.invalidate();
                return;
            case 21:
                ku5 ku5Var = (ku5) obj;
                ku5Var.getClass();
                ku5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 22:
                xz5 xz5Var = (xz5) obj;
                xz5Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xz5Var.b.invalidate();
                return;
            case 23:
                xz5 xz5Var2 = ((wz5) obj).e;
                xz5Var2.a2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                xz5Var2.b.invalidate();
                return;
            case 24:
                ((p06) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 25:
                t06 t06Var = (t06) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p06 p06Var = t06Var.E;
                if (p06Var != null) {
                    p06Var.setProgress(floatValue6);
                }
                t06Var.y(floatValue6);
                return;
            case 26:
                a36 a36Var = (a36) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a36Var.s = floatValue7;
                a36Var.d(floatValue7);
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
                mf6 mf6Var = (mf6) obj;
                mf6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mf6Var.invalidateSelf();
                return;
            default:
                td8 td8Var = (td8) obj;
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                td8Var.c.setAlpha(floatValue9);
                td8Var.a.setAlpha(bm.U1(0.0f, 0.5f, floatValue9));
                td8Var.invalidate();
                return;
        }
    }

    public nd4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
