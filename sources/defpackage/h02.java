package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class h02 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public h02(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((i02) obj).g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b32 b32Var = ((a22) obj).e;
                v12 v12Var = b32Var.B2;
                v12Var.setAlpha(1.0f - floatValue);
                b32Var.I2.setAlpha(floatValue);
                float M = floatValue * bm.M(36.0f);
                b32Var.J2 = M;
                v12Var.setTranslationY(M);
                return;
            case 2:
                v12 v12Var2 = (v12) obj;
                b32 b32Var2 = v12Var2.b;
                b32Var2.Z2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b32Var2.L1.invalidate();
                b32Var2.M1.invalidate();
                v12Var2.invalidate();
                return;
            case 3:
                ((w32) obj).T.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                ((u52) obj).m0(valueAnimator);
                return;
            case 5:
                s72 s72Var = (s72) obj;
                s72Var.getClass();
                s72Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s72Var.O.z.invalidate();
                return;
            case 6:
                ((q92) obj).j0(valueAnimator);
                return;
            case 7:
                cd2 cd2Var = (cd2) obj;
                gw1 gw1Var = cd2Var.F;
                if (gw1Var != null) {
                    gw1Var.M7();
                    if (gw1Var.b9 != null) {
                        gw1Var.fragmentView.invalidate();
                        return;
                    }
                    return;
                }
                cd2Var.G.invalidate();
                return;
            case 8:
                yd2 yd2Var = (yd2) obj;
                yd2Var.ea = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yd2Var.invalidate();
                return;
            case 9:
                xf2 xf2Var = (xf2) obj;
                xf2Var.getClass();
                xf2Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FrameLayout frameLayout = xf2Var.e;
                if (frameLayout != null) {
                    frameLayout.invalidate();
                    return;
                }
                return;
            case 10:
                ag2 ag2Var = (ag2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ag2Var.d = floatValue2;
                ag2Var.setShown(floatValue2);
                ag2Var.a(false);
                return;
            case 11:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cg2 cg2Var = ((dg2) obj).b;
                if (cg2Var != null) {
                    cg2Var.setAlpha(floatValue3);
                    return;
                }
                return;
            case 12:
                vg2 vg2Var = (vg2) obj;
                vg2Var.V1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vg2Var.y1.setTranslationY((-bm.M(7.0f)) * vg2Var.V1);
                return;
            case 13:
                zm2 zm2Var = (zm2) obj;
                zm2Var.getClass();
                zm2Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zm2Var.invalidate();
                if (zm2Var.getParent() != null) {
                    ((ViewGroup) zm2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 14:
                jm2 jm2Var = (jm2) obj;
                jm2Var.W1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jm2Var.invalidate();
                if (jm2Var.getParent() != null) {
                    ((ViewGroup) jm2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 15:
                qn2 qn2Var = (qn2) obj;
                qn2Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qn2Var.a.invalidate();
                return;
            case 16:
                op2 op2Var = (op2) obj;
                op2Var.h = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                op2Var.invalidate();
                return;
            case 17:
                u03 u03Var = (u03) obj;
                u03Var.k = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = u03Var.F;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 18:
                kj3 kj3Var = (kj3) obj;
                kj3Var.P.e = bm.U1(0.0f, 1.0f - kj3Var.c0.e0, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                kj3Var.invalidate();
                return;
            case 19:
                ((km3) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 20:
                ((ro3) obj).a.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 21:
                m14 m14Var = (m14) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m14Var.z1 = floatValue4;
                m14Var.m1.setAlpha(floatValue4);
                m14Var.q1.setAlpha(m14Var.z1);
                m14Var.r1.setAlpha(m14Var.z1);
                m14Var.b.invalidate();
                return;
            case 22:
                f14 f14Var = (f14) obj;
                f14Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (f14Var.getParent() instanceof View) {
                    ((View) f14Var.getParent()).invalidate();
                    return;
                }
                return;
            case 23:
                i14 i14Var = (i14) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i14Var.w = floatValue5;
                TextView textView = i14Var.c;
                textView.setScaleX(1.0f - floatValue5);
                textView.setScaleY(1.0f - i14Var.w);
                textView.setAlpha(1.0f - i14Var.w);
                TextView textView2 = i14Var.d;
                textView2.setScaleX(i14Var.w);
                textView2.setScaleY(i14Var.w);
                textView2.setAlpha(i14Var.w);
                return;
            case 24:
                v14 v14Var = (v14) obj;
                v14Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v14Var.d();
                return;
            case 25:
                x14 x14Var = (x14) obj;
                x14Var.getClass();
                x14Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x14Var.invalidate();
                x14Var.requestLayout();
                x14Var.c();
                x14Var.s.b.invalidate();
                return;
            case 26:
                y44 y44Var = (y44) obj;
                y44Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y44Var.invalidate();
                return;
            case 27:
                d54 d54Var = (d54) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d54Var.x = floatValue6;
                View view2 = d54Var.w;
                if (view2 != null) {
                    view2.setAlpha(floatValue6);
                    return;
                }
                n7a n7aVar = d54Var.s;
                if (n7aVar != null) {
                    n7aVar.invalidate();
                    return;
                }
                return;
            case 28:
                fd4 fd4Var = (fd4) obj;
                fd4Var.l0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fd4Var.requestLayout();
                fd4Var.invalidate();
                return;
            default:
                xc4 xc4Var = (xc4) obj;
                xc4Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xc4Var.invalidate();
                return;
        }
    }
}
