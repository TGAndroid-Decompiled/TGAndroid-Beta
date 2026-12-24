package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
public final class cv1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public cv1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                dv1 dv1Var = (dv1) obj;
                dv1Var.setBubbleOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                dv1Var.invalidate();
                return;
            case 1:
                f22 f22Var = (f22) obj;
                f22Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float interpolation = m93.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float i = Utilities.i((floatValue - 650.0f) / 200.0f, 1.0f, 0.0f);
                f22Var.w = interpolation;
                f22Var.x = i;
                f22Var.invalidate();
                return;
            case 2:
                ((g22) obj).j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 3:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a52 a52Var = ((z32) obj).e;
                u32 u32Var = a52Var.E2;
                u32Var.setAlpha(1.0f - floatValue2);
                a52Var.L2.setAlpha(floatValue2);
                float M = floatValue2 * cn.M(36.0f);
                a52Var.M2 = M;
                u32Var.setTranslationY(M);
                return;
            case 4:
                u32 u32Var2 = (u32) obj;
                a52 a52Var2 = u32Var2.b;
                a52Var2.c3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a52Var2.O1.invalidate();
                a52Var2.P1.invalidate();
                u32Var2.invalidate();
                return;
            case 5:
                ((u52) obj).W.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 6:
                ((t72) obj).l0(valueAnimator);
                return;
            case 7:
                s92 s92Var = (s92) obj;
                s92Var.getClass();
                s92Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s92Var.O.z.invalidate();
                return;
            case 8:
                ((qb2) obj).i0(valueAnimator);
                return;
            case 9:
                gf2 gf2Var = (gf2) obj;
                yx1 yx1Var = gf2Var.F;
                if (yx1Var != null) {
                    yx1Var.V7();
                    if (yx1Var.h9 != null) {
                        yx1Var.fragmentView.invalidate();
                        return;
                    }
                    return;
                }
                gf2Var.G.invalidate();
                return;
            case 10:
                eg2 eg2Var = (eg2) obj;
                eg2Var.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eg2Var.invalidate();
                return;
            case 11:
                di2 di2Var = (di2) obj;
                di2Var.getClass();
                di2Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FrameLayout frameLayout = di2Var.e;
                if (frameLayout != null) {
                    frameLayout.invalidate();
                    return;
                }
                return;
            case 12:
                gi2 gi2Var = (gi2) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gi2Var.d = floatValue3;
                gi2Var.setShown(floatValue3);
                gi2Var.a(false);
                return;
            case 13:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ii2 ii2Var = ((ji2) obj).b;
                if (ii2Var != null) {
                    ii2Var.setAlpha(floatValue4);
                    return;
                }
                return;
            case 14:
                cj2 cj2Var = (cj2) obj;
                cj2Var.Y1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cj2Var.B1.setTranslationY((-cn.M(7.0f)) * cj2Var.Y1);
                return;
            case 15:
                ep2 ep2Var = (ep2) obj;
                ep2Var.getClass();
                ep2Var.a2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ep2Var.invalidate();
                if (ep2Var.getParent() != null) {
                    ((ViewGroup) ep2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 16:
                po2 po2Var = (po2) obj;
                po2Var.Z1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                po2Var.invalidate();
                if (po2Var.getParent() != null) {
                    ((ViewGroup) po2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 17:
                vp2 vp2Var = (vp2) obj;
                vp2Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vp2Var.a.invalidate();
                return;
            case 18:
                vr2 vr2Var = (vr2) obj;
                vr2Var.h = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                vr2Var.invalidate();
                return;
            case 19:
                b33 b33Var = (b33) obj;
                b33Var.k = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = b33Var.F;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 20:
                dn3 dn3Var = (dn3) obj;
                dn3Var.S.e = cn.V1(0.0f, 1.0f - dn3Var.f0.h0, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                dn3Var.invalidate();
                return;
            case 21:
                ((cq3) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 22:
                ((ks3) obj).a.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 23:
                o54 o54Var = (o54) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o54Var.C1 = floatValue5;
                o54Var.p1.setAlpha(floatValue5);
                o54Var.t1.setAlpha(o54Var.C1);
                o54Var.u1.setAlpha(o54Var.C1);
                o54Var.b.invalidate();
                return;
            case 24:
                h54 h54Var = (h54) obj;
                h54Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (h54Var.getParent() instanceof View) {
                    ((View) h54Var.getParent()).invalidate();
                    return;
                }
                return;
            case 25:
                k54 k54Var = (k54) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k54Var.w = floatValue6;
                TextView textView = k54Var.c;
                textView.setScaleX(1.0f - floatValue6);
                textView.setScaleY(1.0f - k54Var.w);
                textView.setAlpha(1.0f - k54Var.w);
                TextView textView2 = k54Var.d;
                textView2.setScaleX(k54Var.w);
                textView2.setScaleY(k54Var.w);
                textView2.setAlpha(k54Var.w);
                return;
            case 26:
                x54 x54Var = (x54) obj;
                x54Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x54Var.d();
                return;
            case 27:
                z54 z54Var = (z54) obj;
                z54Var.getClass();
                z54Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z54Var.invalidate();
                z54Var.requestLayout();
                z54Var.c();
                z54Var.s.b.invalidate();
                return;
            case 28:
                y84 y84Var = (y84) obj;
                y84Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y84Var.invalidate();
                return;
            default:
                d94 d94Var = (d94) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d94Var.x = floatValue7;
                View view2 = d94Var.w;
                if (view2 != null) {
                    view2.setAlpha(floatValue7);
                    return;
                }
                wga wgaVar = d94Var.s;
                if (wgaVar != null) {
                    wgaVar.invalidate();
                    return;
                }
                return;
        }
    }
}
