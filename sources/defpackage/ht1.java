package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
public final class ht1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public ht1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                it1 it1Var = (it1) obj;
                it1Var.setBubbleOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                it1Var.invalidate();
                return;
            case 1:
                d02 d02Var = (d02) obj;
                d02Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float interpolation = h63.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float i = Utilities.i((floatValue - 650.0f) / 200.0f, 1.0f, 0.0f);
                d02Var.w = interpolation;
                d02Var.x = i;
                d02Var.invalidate();
                return;
            case 2:
                ((e02) obj).j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 3:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v22 v22Var = (v22) ((c90) obj).e;
                s12 s12Var = v22Var.E2;
                s12Var.setAlpha(1.0f - floatValue2);
                v22Var.L2.setAlpha(floatValue2);
                float M = floatValue2 * nm.M(36.0f);
                v22Var.M2 = M;
                s12Var.setTranslationY(M);
                return;
            case 4:
                s12 s12Var2 = (s12) obj;
                v22 v22Var2 = s12Var2.b;
                v22Var2.c3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v22Var2.O1.invalidate();
                v22Var2.P1.invalidate();
                s12Var2.invalidate();
                return;
            case 5:
                ((p32) obj).W.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 6:
                ((m52) obj).m0(valueAnimator);
                return;
            case 7:
                l72 l72Var = (l72) obj;
                l72Var.getClass();
                l72Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l72Var.O.z.invalidate();
                return;
            case 8:
                ((h92) obj).j0(valueAnimator);
                return;
            case 9:
                qc2 qc2Var = (qc2) obj;
                yv1 yv1Var = qc2Var.F;
                if (yv1Var != null) {
                    yv1Var.Y7();
                    if (yv1Var.i9 != null) {
                        yv1Var.fragmentView.invalidate();
                        return;
                    }
                    return;
                }
                qc2Var.G.invalidate();
                return;
            case 10:
                od2 od2Var = (od2) obj;
                od2Var.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                od2Var.invalidate();
                return;
            case 11:
                lf2 lf2Var = (lf2) obj;
                lf2Var.getClass();
                lf2Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FrameLayout frameLayout = lf2Var.e;
                if (frameLayout != null) {
                    frameLayout.invalidate();
                    return;
                }
                return;
            case 12:
                of2 of2Var = (of2) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                of2Var.d = floatValue3;
                of2Var.setShown(floatValue3);
                of2Var.a(false);
                return;
            case 13:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qf2 qf2Var = ((rf2) obj).b;
                if (qf2Var != null) {
                    qf2Var.setAlpha(floatValue4);
                    return;
                }
                return;
            case 14:
                hg2 hg2Var = (hg2) obj;
                hg2Var.Y1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hg2Var.B1.setTranslationY((-nm.M(7.0f)) * hg2Var.Y1);
                return;
            case 15:
                hm2 hm2Var = (hm2) obj;
                hm2Var.getClass();
                hm2Var.a2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hm2Var.invalidate();
                if (hm2Var.getParent() != null) {
                    ((ViewGroup) hm2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 16:
                sl2 sl2Var = (sl2) obj;
                sl2Var.Z1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sl2Var.invalidate();
                if (sl2Var.getParent() != null) {
                    ((ViewGroup) sl2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 17:
                ym2 ym2Var = (ym2) obj;
                ym2Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ym2Var.a.invalidate();
                return;
            case 18:
                yo2 yo2Var = (yo2) obj;
                yo2Var.h = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                yo2Var.invalidate();
                return;
            case 19:
                yz2 yz2Var = (yz2) obj;
                yz2Var.k = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = yz2Var.F;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 20:
                yj3 yj3Var = (yj3) obj;
                yj3Var.S.e = nm.V1(0.0f, 1.0f - yj3Var.f0.h0, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                yj3Var.invalidate();
                return;
            case 21:
                ((vm3) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 22:
                ((dp3) obj).a.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 23:
                e24 e24Var = (e24) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e24Var.C1 = floatValue5;
                e24Var.p1.setAlpha(floatValue5);
                e24Var.t1.setAlpha(e24Var.C1);
                e24Var.u1.setAlpha(e24Var.C1);
                e24Var.b.invalidate();
                return;
            case 24:
                x14 x14Var = (x14) obj;
                x14Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (x14Var.getParent() instanceof View) {
                    ((View) x14Var.getParent()).invalidate();
                    return;
                }
                return;
            case 25:
                a24 a24Var = (a24) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a24Var.w = floatValue6;
                TextView textView = a24Var.c;
                textView.setScaleX(1.0f - floatValue6);
                textView.setScaleY(1.0f - a24Var.w);
                textView.setAlpha(1.0f - a24Var.w);
                TextView textView2 = a24Var.d;
                textView2.setScaleX(a24Var.w);
                textView2.setScaleY(a24Var.w);
                textView2.setAlpha(a24Var.w);
                return;
            case 26:
                n24 n24Var = (n24) obj;
                n24Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n24Var.d();
                return;
            case 27:
                p24 p24Var = (p24) obj;
                p24Var.getClass();
                p24Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p24Var.invalidate();
                p24Var.requestLayout();
                p24Var.c();
                p24Var.s.b.invalidate();
                return;
            case 28:
                d54 d54Var = (d54) obj;
                d54Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d54Var.invalidate();
                return;
            default:
                h34 h34Var = (h34) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h34Var.x = floatValue7;
                View view2 = h34Var.w;
                if (view2 != null) {
                    view2.setAlpha(floatValue7);
                    return;
                }
                u6a u6aVar = h34Var.s;
                if (u6aVar != null) {
                    u6aVar.invalidate();
                    return;
                }
                return;
        }
    }
}
