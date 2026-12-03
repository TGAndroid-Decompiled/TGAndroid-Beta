package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class gt1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public gt1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ht1 ht1Var = (ht1) obj;
                ht1Var.setBubbleOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ht1Var.invalidate();
                return;
            case 1:
                ((c02) obj).g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w22 w22Var = ((v12) obj).e;
                q12 q12Var = w22Var.B2;
                q12Var.setAlpha(1.0f - floatValue);
                w22Var.I2.setAlpha(floatValue);
                float M = floatValue * ol.M(36.0f);
                w22Var.J2 = M;
                q12Var.setTranslationY(M);
                return;
            case 3:
                q12 q12Var2 = (q12) obj;
                w22 w22Var2 = q12Var2.b;
                w22Var2.Z2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w22Var2.L1.invalidate();
                w22Var2.M1.invalidate();
                q12Var2.invalidate();
                return;
            case 4:
                ((r32) obj).T.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 5:
                ((p52) obj).l0(valueAnimator);
                return;
            case 6:
                m72 m72Var = (m72) obj;
                m72Var.getClass();
                m72Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m72Var.O.z.invalidate();
                return;
            case 7:
                ((j92) obj).i0(valueAnimator);
                return;
            case 8:
                pc2 pc2Var = (pc2) obj;
                bw1 bw1Var = pc2Var.F;
                if (bw1Var != null) {
                    bw1Var.P7();
                    if (bw1Var.b9 != null) {
                        bw1Var.fragmentView.invalidate();
                        return;
                    }
                    return;
                }
                pc2Var.G.invalidate();
                return;
            case 9:
                ld2 ld2Var = (ld2) obj;
                ld2Var.ca = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ld2Var.invalidate();
                return;
            case 10:
                gf2 gf2Var = (gf2) obj;
                gf2Var.getClass();
                gf2Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FrameLayout frameLayout = gf2Var.e;
                if (frameLayout != null) {
                    frameLayout.invalidate();
                    return;
                }
                return;
            case 11:
                jf2 jf2Var = (jf2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jf2Var.d = floatValue2;
                jf2Var.setShown(floatValue2);
                jf2Var.a(false);
                return;
            case 12:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lf2 lf2Var = ((mf2) obj).b;
                if (lf2Var != null) {
                    lf2Var.setAlpha(floatValue3);
                    return;
                }
                return;
            case 13:
                eg2 eg2Var = (eg2) obj;
                eg2Var.V1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eg2Var.y1.setTranslationY((-ol.M(7.0f)) * eg2Var.V1);
                return;
            case 14:
                em2 em2Var = (em2) obj;
                em2Var.getClass();
                em2Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                em2Var.invalidate();
                if (em2Var.getParent() != null) {
                    ((ViewGroup) em2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 15:
                ol2 ol2Var = (ol2) obj;
                ol2Var.W1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ol2Var.invalidate();
                if (ol2Var.getParent() != null) {
                    ((ViewGroup) ol2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 16:
                vm2 vm2Var = (vm2) obj;
                vm2Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vm2Var.a.invalidate();
                return;
            case 17:
                so2 so2Var = (so2) obj;
                so2Var.h = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                so2Var.invalidate();
                return;
            case 18:
                a03 a03Var = (a03) obj;
                a03Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = a03Var.G;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 19:
                mi3 mi3Var = (mi3) obj;
                mi3Var.P.e = ol.S1(0.0f, 1.0f - mi3Var.c0.e0, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                mi3Var.invalidate();
                return;
            case 20:
                ((nl3) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 21:
                ((wn3) obj).a.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 22:
                o04 o04Var = (o04) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o04Var.z1 = floatValue4;
                o04Var.m1.setAlpha(floatValue4);
                o04Var.q1.setAlpha(o04Var.z1);
                o04Var.r1.setAlpha(o04Var.z1);
                o04Var.b.invalidate();
                return;
            case 23:
                h04 h04Var = (h04) obj;
                h04Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (h04Var.getParent() instanceof View) {
                    ((View) h04Var.getParent()).invalidate();
                    return;
                }
                return;
            case 24:
                k04 k04Var = (k04) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k04Var.w = floatValue5;
                TextView textView = k04Var.c;
                textView.setScaleX(1.0f - floatValue5);
                textView.setScaleY(1.0f - k04Var.w);
                textView.setAlpha(1.0f - k04Var.w);
                TextView textView2 = k04Var.d;
                textView2.setScaleX(k04Var.w);
                textView2.setScaleY(k04Var.w);
                textView2.setAlpha(k04Var.w);
                return;
            case 25:
                x04 x04Var = (x04) obj;
                x04Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x04Var.d();
                return;
            case 26:
                z04 z04Var = (z04) obj;
                z04Var.getClass();
                z04Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z04Var.invalidate();
                z04Var.requestLayout();
                z04Var.c();
                z04Var.s.b.invalidate();
                return;
            case 27:
                a44 a44Var = (a44) obj;
                a44Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a44Var.invalidate();
                return;
            case 28:
                f44 f44Var = (f44) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f44Var.x = floatValue6;
                View view2 = f44Var.w;
                if (view2 != null) {
                    view2.setAlpha(floatValue6);
                    return;
                }
                eu euVar = f44Var.s;
                if (euVar != null) {
                    euVar.invalidate();
                    return;
                }
                return;
            default:
                ub4 ub4Var = (ub4) obj;
                ub4Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ub4Var.b();
                ub4Var.invalidate();
                return;
        }
    }
}
