package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class ft1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public ft1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                gt1 gt1Var = (gt1) obj;
                gt1Var.setBubbleOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                gt1Var.invalidate();
                return;
            case 1:
                ((a02) obj).g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o22 o22Var = ((t12) obj).e;
                l12 l12Var = o22Var.u3;
                l12Var.setAlpha(1.0f - floatValue);
                o22Var.B3.setAlpha(floatValue);
                float L = floatValue * hm.L(36.0f);
                o22Var.C3 = L;
                l12Var.setTranslationY(L);
                return;
            case 3:
                l12 l12Var2 = (l12) obj;
                o22 o22Var2 = l12Var2.b;
                o22Var2.S3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o22Var2.z2.invalidate();
                o22Var2.A2.invalidate();
                l12Var2.invalidate();
                return;
            case 4:
                ((i52) obj).W(valueAnimator);
                return;
            case 5:
                c72 c72Var = (c72) obj;
                c72Var.getClass();
                c72Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c72Var.O.z.invalidate();
                return;
            case 6:
                fc2 fc2Var = (fc2) obj;
                zv1 zv1Var = fc2Var.F;
                if (zv1Var != null) {
                    zv1Var.Q7();
                    if (zv1Var.a9 != null) {
                        zv1Var.fragmentView.invalidate();
                        return;
                    }
                    return;
                }
                fc2Var.G.invalidate();
                return;
            case 7:
                bd2 bd2Var = (bd2) obj;
                bd2Var.Z9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bd2Var.invalidate();
                return;
            case 8:
                we2 we2Var = (we2) obj;
                we2Var.getClass();
                we2Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FrameLayout frameLayout = we2Var.e;
                if (frameLayout != null) {
                    frameLayout.invalidate();
                    return;
                }
                return;
            case 9:
                ze2 ze2Var = (ze2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ze2Var.d = floatValue2;
                ze2Var.setShown(floatValue2);
                ze2Var.a(false);
                return;
            case 10:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bf2 bf2Var = ((cf2) obj).b;
                if (bf2Var != null) {
                    bf2Var.setAlpha(floatValue3);
                    return;
                }
                return;
            case 11:
                uf2 uf2Var = (uf2) obj;
                uf2Var.Z1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uf2Var.C1.setTranslationY((-hm.L(7.0f)) * uf2Var.Z1);
                return;
            case 12:
                vl2 vl2Var = (vl2) obj;
                vl2Var.getClass();
                vl2Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vl2Var.invalidate();
                if (vl2Var.getParent() != null) {
                    ((ViewGroup) vl2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 13:
                gl2 gl2Var = (gl2) obj;
                gl2Var.W1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gl2Var.invalidate();
                if (gl2Var.getParent() != null) {
                    ((ViewGroup) gl2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 14:
                lm2 lm2Var = (lm2) obj;
                lm2Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lm2Var.a.invalidate();
                return;
            case 15:
                jo2 jo2Var = (jo2) obj;
                jo2Var.h = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                jo2Var.invalidate();
                return;
            case 16:
                jz2 jz2Var = (jz2) obj;
                jz2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = jz2Var.G;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 17:
                xh3 xh3Var = (xh3) obj;
                xh3Var.P.e = hm.R1(0.0f, 1.0f - xh3Var.c0.e0, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                xh3Var.invalidate();
                return;
            case 18:
                ((xk3) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 19:
                ((gn3) obj).a.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 20:
                qz3 qz3Var = (qz3) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qz3Var.D1 = floatValue4;
                qz3Var.q1.setAlpha(floatValue4);
                qz3Var.u1.setAlpha(qz3Var.D1);
                qz3Var.v1.setAlpha(qz3Var.D1);
                qz3Var.b.invalidate();
                return;
            case 21:
                jz3 jz3Var = (jz3) obj;
                jz3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (jz3Var.getParent() instanceof View) {
                    ((View) jz3Var.getParent()).invalidate();
                    return;
                }
                return;
            case 22:
                mz3 mz3Var = (mz3) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mz3Var.w = floatValue5;
                TextView textView = mz3Var.c;
                textView.setScaleX(1.0f - floatValue5);
                textView.setScaleY(1.0f - mz3Var.w);
                textView.setAlpha(1.0f - mz3Var.w);
                TextView textView2 = mz3Var.d;
                textView2.setScaleX(mz3Var.w);
                textView2.setScaleY(mz3Var.w);
                textView2.setAlpha(mz3Var.w);
                return;
            case 23:
                zz3 zz3Var = (zz3) obj;
                zz3Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zz3Var.d();
                return;
            case 24:
                b04 b04Var = (b04) obj;
                b04Var.getClass();
                b04Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b04Var.invalidate();
                b04Var.requestLayout();
                b04Var.c();
                b04Var.s.b.invalidate();
                return;
            case 25:
                c34 c34Var = (c34) obj;
                c34Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c34Var.invalidate();
                return;
            case 26:
                h34 h34Var = (h34) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h34Var.x = floatValue6;
                View view2 = h34Var.w;
                if (view2 != null) {
                    view2.setAlpha(floatValue6);
                    return;
                }
                su suVar = h34Var.s;
                if (suVar != null) {
                    suVar.invalidate();
                    return;
                }
                return;
            case 27:
                sa4 sa4Var = (sa4) obj;
                sa4Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sa4Var.b();
                sa4Var.invalidate();
                return;
            case 28:
                lg4 lg4Var = (lg4) obj;
                lg4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lg4Var.invalidate();
                return;
            default:
                ((kh4) obj).f(valueAnimator);
                return;
        }
    }
}
