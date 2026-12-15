package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
public final class nd4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public nd4(v06 v06Var, RectF rectF) {
        this.a = (byte) 25;
        this.b = v06Var;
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
                ((ly4) obj).h1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 11:
                t05 t05Var = (t05) obj;
                t05Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t05Var.invalidate();
                return;
            case 12:
                i15 i15Var = (i15) obj;
                i15Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i15Var.invalidateSelf();
                return;
            case 13:
                v15 v15Var = (v15) obj;
                v15Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v15Var.invalidate();
                ll4 ll4Var = v15Var.x;
                if (ll4Var != null) {
                    ll4Var.run();
                    return;
                }
                return;
            case 14:
                xf5 xf5Var = (xf5) obj;
                xf5Var.K2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf5Var.E1(true);
                xf5Var.k1.invalidate();
                xf5Var.F1.invalidate();
                return;
            case 15:
                kf5 kf5Var = (kf5) obj;
                kf5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kf5Var.a.invalidate();
                return;
            case 16:
                nf5 nf5Var = (nf5) obj;
                nf5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xf5 xf5Var2 = nf5Var.L;
                xf5Var2.F1.invalidate();
                xf5Var2.P3.invalidate();
                xf5Var2.b.invalidate();
                xf5Var2.A1();
                return;
            case 17:
                fh5 fh5Var = (fh5) obj;
                dh5 dh5Var = fh5Var.a;
                if (!fh5Var.H) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    fh5Var.d0 = floatValue4;
                    fh5Var.W.setPinnedProgress(floatValue4);
                    dh5Var.setScaleX(1.0f - (fh5Var.d0 * 0.6f));
                    dh5Var.setScaleY(1.0f - (fh5Var.d0 * 0.6f));
                    if (fh5Var.Y) {
                        fh5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 18:
                mh5 mh5Var = (mh5) obj;
                mh5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mh5Var.d();
                return;
            case 19:
                mj5 mj5Var = (mj5) obj;
                mf0 mf0Var = mj5Var.a;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (mj5Var.I) {
                    f = 1.0f - (0.18f * floatValue5);
                } else {
                    f = 0.82f + (0.18f * floatValue5);
                }
                mf0Var.setScaleX(f);
                mf0Var.setScaleY(f);
                if (!mj5Var.I) {
                    floatValue5 = 1.0f - floatValue5;
                }
                mj5Var.J = floatValue5;
                mj5Var.invalidate();
                return;
            case 20:
                xm5 xm5Var = (xm5) obj;
                xm5Var.A0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                xm5Var.invalidate();
                return;
            case 21:
                mu5 mu5Var = (mu5) obj;
                mu5Var.getClass();
                mu5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 22:
                zz5 zz5Var = (zz5) obj;
                zz5Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zz5Var.b.invalidate();
                return;
            case 23:
                zz5 zz5Var2 = ((yz5) obj).e;
                zz5Var2.a2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zz5Var2.b.invalidate();
                return;
            case 24:
                ((r06) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 25:
                v06 v06Var = (v06) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r06 r06Var = v06Var.E;
                if (r06Var != null) {
                    r06Var.setProgress(floatValue6);
                }
                v06Var.y(floatValue6);
                return;
            case 26:
                c36 c36Var = (c36) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c36Var.s = floatValue7;
                c36Var.d(floatValue7);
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
                of6 of6Var = (of6) obj;
                of6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                of6Var.invalidateSelf();
                return;
            default:
                vd8 vd8Var = (vd8) obj;
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vd8Var.c.setAlpha(floatValue9);
                vd8Var.a.setAlpha(bm.U1(0.0f, 0.5f, floatValue9));
                vd8Var.invalidate();
                return;
        }
    }

    public nd4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
