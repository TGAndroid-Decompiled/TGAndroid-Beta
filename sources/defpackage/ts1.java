package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class ts1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public ts1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                us1 us1Var = (us1) obj;
                us1Var.setBubbleOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                us1Var.invalidate();
                return;
            case 1:
                ((pz1) obj).g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j22 j22Var = ((i12) obj).e;
                d12 d12Var = j22Var.B2;
                d12Var.setAlpha(1.0f - floatValue);
                j22Var.I2.setAlpha(floatValue);
                float M = floatValue * gl.M(36.0f);
                j22Var.J2 = M;
                d12Var.setTranslationY(M);
                return;
            case 3:
                d12 d12Var2 = (d12) obj;
                j22 j22Var2 = d12Var2.b;
                j22Var2.Z2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j22Var2.L1.invalidate();
                j22Var2.M1.invalidate();
                d12Var2.invalidate();
                return;
            case 4:
                ((e32) obj).T.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 5:
                ((c52) obj).l0(valueAnimator);
                return;
            case 6:
                z62 z62Var = (z62) obj;
                z62Var.getClass();
                z62Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z62Var.O.z.invalidate();
                return;
            case 7:
                ((w82) obj).i0(valueAnimator);
                return;
            case 8:
                cc2 cc2Var = (cc2) obj;
                ov1 ov1Var = cc2Var.F;
                if (ov1Var != null) {
                    ov1Var.P7();
                    if (ov1Var.b9 != null) {
                        ov1Var.fragmentView.invalidate();
                        return;
                    }
                    return;
                }
                cc2Var.G.invalidate();
                return;
            case 9:
                yc2 yc2Var = (yc2) obj;
                yc2Var.Z9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yc2Var.invalidate();
                return;
            case 10:
                te2 te2Var = (te2) obj;
                te2Var.getClass();
                te2Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FrameLayout frameLayout = te2Var.e;
                if (frameLayout != null) {
                    frameLayout.invalidate();
                    return;
                }
                return;
            case 11:
                we2 we2Var = (we2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                we2Var.d = floatValue2;
                we2Var.setShown(floatValue2);
                we2Var.a(false);
                return;
            case 12:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ye2 ye2Var = ((ze2) obj).b;
                if (ye2Var != null) {
                    ye2Var.setAlpha(floatValue3);
                    return;
                }
                return;
            case 13:
                rf2 rf2Var = (rf2) obj;
                rf2Var.V1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rf2Var.y1.setTranslationY((-gl.M(7.0f)) * rf2Var.V1);
                return;
            case 14:
                rl2 rl2Var = (rl2) obj;
                rl2Var.getClass();
                rl2Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rl2Var.invalidate();
                if (rl2Var.getParent() != null) {
                    ((ViewGroup) rl2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 15:
                bl2 bl2Var = (bl2) obj;
                bl2Var.W1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bl2Var.invalidate();
                if (bl2Var.getParent() != null) {
                    ((ViewGroup) bl2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 16:
                hm2 hm2Var = (hm2) obj;
                hm2Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hm2Var.a.invalidate();
                return;
            case 17:
                fo2 fo2Var = (fo2) obj;
                fo2Var.h = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                fo2Var.invalidate();
                return;
            case 18:
                hz2 hz2Var = (hz2) obj;
                hz2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = hz2Var.G;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 19:
                th3 th3Var = (th3) obj;
                th3Var.P.e = gl.S1(0.0f, 1.0f - th3Var.c0.e0, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                th3Var.invalidate();
                return;
            case 20:
                ((uk3) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 21:
                ((dn3) obj).a.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 22:
                tz3 tz3Var = (tz3) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tz3Var.z1 = floatValue4;
                tz3Var.m1.setAlpha(floatValue4);
                tz3Var.q1.setAlpha(tz3Var.z1);
                tz3Var.r1.setAlpha(tz3Var.z1);
                tz3Var.b.invalidate();
                return;
            case 23:
                mz3 mz3Var = (mz3) obj;
                mz3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (mz3Var.getParent() instanceof View) {
                    ((View) mz3Var.getParent()).invalidate();
                    return;
                }
                return;
            case 24:
                pz3 pz3Var = (pz3) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pz3Var.w = floatValue5;
                TextView textView = pz3Var.c;
                textView.setScaleX(1.0f - floatValue5);
                textView.setScaleY(1.0f - pz3Var.w);
                textView.setAlpha(1.0f - pz3Var.w);
                TextView textView2 = pz3Var.d;
                textView2.setScaleX(pz3Var.w);
                textView2.setScaleY(pz3Var.w);
                textView2.setAlpha(pz3Var.w);
                return;
            case 25:
                c04 c04Var = (c04) obj;
                c04Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c04Var.d();
                return;
            case 26:
                e04 e04Var = (e04) obj;
                e04Var.getClass();
                e04Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e04Var.invalidate();
                e04Var.requestLayout();
                e04Var.c();
                e04Var.s.b.invalidate();
                return;
            case 27:
                f34 f34Var = (f34) obj;
                f34Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f34Var.invalidate();
                return;
            case 28:
                k34 k34Var = (k34) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k34Var.x = floatValue6;
                View view2 = k34Var.w;
                if (view2 != null) {
                    view2.setAlpha(floatValue6);
                    return;
                }
                rt rtVar = k34Var.s;
                if (rtVar != null) {
                    rtVar.invalidate();
                    return;
                }
                return;
            default:
                ab4 ab4Var = (ab4) obj;
                ab4Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ab4Var.b();
                ab4Var.invalidate();
                return;
        }
    }
}
