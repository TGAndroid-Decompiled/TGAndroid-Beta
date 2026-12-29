package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;
public final class od4 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public od4(h16 h16Var, RectF rectF) {
        this.a = (byte) 28;
        this.b = h16Var;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                yd4 yd4Var = (yd4) obj;
                yd4Var.p0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yd4Var.requestLayout();
                yd4Var.invalidate();
                return;
            case 1:
                qd4 qd4Var = (qd4) obj;
                qd4Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qd4Var.invalidate();
                return;
            case 2:
                ne4 ne4Var = (ne4) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < ne4Var.getChildCount()) {
                    ne4Var.getChildAt(i).setAlpha(floatValue);
                    i++;
                }
                return;
            case 3:
                ne4 ne4Var2 = (ne4) ((ge4) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ne4Var2.L = floatValue2;
                float min = Math.min(1.0f, floatValue2 * 1.4f);
                while (i < ne4Var2.getChildCount()) {
                    ne4Var2.getChildAt(i).setAlpha(min);
                    ne4Var2.getChildAt(i).setTranslationY((1.0f - ne4Var2.L) * nm.M(6.0f));
                    i++;
                }
                ne4Var2.requestLayout();
                return;
            case 4:
                ie4 ie4Var = (ie4) obj;
                ie4Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ie4Var.b();
                ie4Var.invalidate();
                return;
            case 5:
                ck4 ck4Var = (ck4) obj;
                ck4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ck4Var.invalidate();
                return;
            case 6:
                ((cl4) obj).f(valueAnimator);
                return;
            case 7:
                cl4 cl4Var = ((tk4) obj).F;
                cl4Var.J.invalidate();
                cl4Var.invalidate();
                return;
            case 8:
                am4 am4Var = (am4) obj;
                am4Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = am4Var.c;
                imageView.setAlpha(floatValue3);
                float f2 = (floatValue3 * 0.5f) + 0.5f;
                imageView.setScaleX(f2);
                imageView.setScaleY(f2);
                View view = am4Var.f;
                float f3 = 1.0f - floatValue3;
                view.setAlpha(f3);
                float f4 = (f3 * 0.5f) + 0.5f;
                view.setScaleX(f4);
                view.setScaleY(f4);
                return;
            case 9:
                jp4 jp4Var = (jp4) obj;
                jp4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jp4Var.i();
                return;
            case 10:
                kp4 kp4Var = (kp4) obj;
                kp4Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kp4Var.invalidate();
                return;
            case 11:
                ((pq4) obj).p.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                ((lz4) obj).k1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 13:
                ((c25) obj).E0(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 14:
                v15 v15Var = (v15) obj;
                v15Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v15Var.invalidate();
                return;
            case 15:
                k25 k25Var = (k25) obj;
                k25Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k25Var.invalidateSelf();
                return;
            case 16:
                x25 x25Var = (x25) obj;
                x25Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x25Var.invalidate();
                al4 al4Var = x25Var.x;
                if (al4Var != null) {
                    al4Var.run();
                    return;
                }
                return;
            case 17:
                og5 og5Var = (og5) obj;
                og5Var.N2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                og5Var.F1(true);
                og5Var.n1.invalidate();
                og5Var.I1.invalidate();
                return;
            case 18:
                bg5 bg5Var = (bg5) obj;
                bg5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bg5Var.a.invalidate();
                return;
            case 19:
                eg5 eg5Var = (eg5) obj;
                eg5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                og5 og5Var2 = eg5Var.L;
                og5Var2.I1.invalidate();
                og5Var2.S3.invalidate();
                og5Var2.b.invalidate();
                og5Var2.B1();
                return;
            case 20:
                th5 th5Var = (th5) obj;
                rh5 rh5Var = th5Var.a;
                if (!th5Var.K) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    th5Var.g0 = floatValue4;
                    th5Var.Z.setPinnedProgress(floatValue4);
                    rh5Var.setScaleX(1.0f - (th5Var.g0 * 0.6f));
                    rh5Var.setScaleY(1.0f - (th5Var.g0 * 0.6f));
                    if (th5Var.b0) {
                        th5Var.j();
                        return;
                    }
                    return;
                }
                return;
            case 21:
                zh5 zh5Var = (zh5) obj;
                zh5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zh5Var.d();
                return;
            case 22:
                sj5 sj5Var = (sj5) obj;
                cg0 cg0Var = sj5Var.a;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (sj5Var.L) {
                    f = 1.0f - (0.18f * floatValue5);
                } else {
                    f = 0.82f + (0.18f * floatValue5);
                }
                cg0Var.setScaleX(f);
                cg0Var.setScaleY(f);
                if (!sj5Var.L) {
                    floatValue5 = 1.0f - floatValue5;
                }
                sj5Var.M = floatValue5;
                sj5Var.invalidate();
                return;
            case 23:
                an5 an5Var = (an5) obj;
                an5Var.D0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                an5Var.invalidate();
                return;
            case 24:
                ru5 ru5Var = (ru5) obj;
                ru5Var.getClass();
                ru5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 25:
                l06 l06Var = (l06) obj;
                l06Var.a2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l06Var.b.invalidate();
                return;
            case 26:
                l06 l06Var2 = ((k06) obj).e;
                l06Var2.d2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                l06Var2.b.invalidate();
                return;
            case 27:
                ((d16) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 28:
                h16 h16Var = (h16) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d16 d16Var = h16Var.E;
                if (d16Var != null) {
                    d16Var.setProgress(floatValue6);
                }
                h16Var.y(floatValue6);
                return;
            default:
                l36 l36Var = (l36) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l36Var.s = floatValue7;
                l36Var.d(floatValue7);
                return;
        }
    }

    public od4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
