package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;
public final class nb4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public nb4(wx5 wx5Var, RectF rectF) {
        this.a = (byte) 28;
        this.b = wx5Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                xb4 xb4Var = (xb4) obj;
                xb4Var.p0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xb4Var.requestLayout();
                xb4Var.invalidate();
                return;
            case 1:
                pb4 pb4Var = (pb4) obj;
                pb4Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pb4Var.invalidate();
                return;
            case 2:
                mc4 mc4Var = (mc4) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < mc4Var.getChildCount()) {
                    mc4Var.getChildAt(i).setAlpha(floatValue);
                    i++;
                }
                return;
            case 3:
                mc4 mc4Var2 = (mc4) ((fc4) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mc4Var2.L = floatValue2;
                float min = Math.min(1.0f, floatValue2 * 1.4f);
                while (i < mc4Var2.getChildCount()) {
                    mc4Var2.getChildAt(i).setAlpha(min);
                    mc4Var2.getChildAt(i).setTranslationY((1.0f - mc4Var2.L) * pm.M(6.0f));
                    i++;
                }
                mc4Var2.requestLayout();
                return;
            case 4:
                hc4 hc4Var = (hc4) obj;
                hc4Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hc4Var.b();
                hc4Var.invalidate();
                return;
            case 5:
                oh4 oh4Var = (oh4) obj;
                oh4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oh4Var.invalidate();
                return;
            case 6:
                ((qi4) obj).f(valueAnimator);
                return;
            case 7:
                qi4 qi4Var = ((ii4) obj).F;
                qi4Var.J.invalidate();
                qi4Var.invalidate();
                return;
            case 8:
                nj4 nj4Var = (nj4) obj;
                nj4Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = nj4Var.c;
                imageView.setAlpha(floatValue3);
                float f2 = (floatValue3 * 0.5f) + 0.5f;
                imageView.setScaleX(f2);
                imageView.setScaleY(f2);
                View view = nj4Var.f;
                float f3 = 1.0f - floatValue3;
                view.setAlpha(f3);
                float f4 = (f3 * 0.5f) + 0.5f;
                view.setScaleX(f4);
                view.setScaleY(f4);
                return;
            case 9:
                xm4 xm4Var = (xm4) obj;
                xm4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xm4Var.i();
                return;
            case 10:
                ym4 ym4Var = (ym4) obj;
                ym4Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ym4Var.invalidate();
                return;
            case 11:
                ((do4) obj).p.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                ((vw4) obj).k1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 13:
                ((nz4) obj).D0(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 14:
                gz4 gz4Var = (gz4) obj;
                gz4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gz4Var.invalidate();
                return;
            case 15:
                uz4 uz4Var = (uz4) obj;
                uz4Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uz4Var.invalidateSelf();
                return;
            case 16:
                h05 h05Var = (h05) obj;
                h05Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h05Var.invalidate();
                lj4 lj4Var = h05Var.x;
                if (lj4Var != null) {
                    lj4Var.run();
                    return;
                }
                return;
            case 17:
                rd5 rd5Var = (rd5) obj;
                rd5Var.N2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rd5Var.F1(true);
                rd5Var.n1.invalidate();
                rd5Var.I1.invalidate();
                return;
            case 18:
                ed5 ed5Var = (ed5) obj;
                ed5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ed5Var.a.invalidate();
                return;
            case 19:
                hd5 hd5Var = (hd5) obj;
                hd5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rd5 rd5Var2 = hd5Var.L;
                rd5Var2.I1.invalidate();
                rd5Var2.S3.invalidate();
                rd5Var2.b.invalidate();
                rd5Var2.B1();
                return;
            case 20:
                we5 we5Var = (we5) obj;
                ue5 ue5Var = we5Var.a;
                if (!we5Var.K) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    we5Var.g0 = floatValue4;
                    we5Var.Z.setPinnedProgress(floatValue4);
                    ue5Var.setScaleX(1.0f - (we5Var.g0 * 0.6f));
                    ue5Var.setScaleY(1.0f - (we5Var.g0 * 0.6f));
                    if (we5Var.b0) {
                        we5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 21:
                cf5 cf5Var = (cf5) obj;
                cf5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cf5Var.d();
                return;
            case 22:
                tg5 tg5Var = (tg5) obj;
                wf0 wf0Var = tg5Var.a;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (tg5Var.L) {
                    f = 1.0f - (0.18f * floatValue5);
                } else {
                    f = 0.82f + (0.18f * floatValue5);
                }
                wf0Var.setScaleX(f);
                wf0Var.setScaleY(f);
                if (!tg5Var.L) {
                    floatValue5 = 1.0f - floatValue5;
                }
                tg5Var.M = floatValue5;
                tg5Var.invalidate();
                return;
            case 23:
                wj5 wj5Var = (wj5) obj;
                wj5Var.D0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                wj5Var.invalidate();
                return;
            case 24:
                ir5 ir5Var = (ir5) obj;
                ir5Var.getClass();
                ir5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 25:
                zw5 zw5Var = (zw5) obj;
                zw5Var.a2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zw5Var.b.invalidate();
                return;
            case 26:
                zw5 zw5Var2 = ((yw5) obj).e;
                zw5Var2.d2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                zw5Var2.b.invalidate();
                return;
            case 27:
                ((sx5) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 28:
                wx5 wx5Var = (wx5) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sx5 sx5Var = wx5Var.E;
                if (sx5Var != null) {
                    sx5Var.setProgress(floatValue6);
                }
                wx5Var.y(floatValue6);
                return;
            default:
                a06 a06Var = (a06) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a06Var.s = floatValue7;
                a06Var.d(floatValue7);
                return;
        }
    }

    public nb4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
