package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
public final class av1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public av1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                bv1 bv1Var = (bv1) obj;
                bv1Var.setBubbleOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                bv1Var.invalidate();
                return;
            case 1:
                d22 d22Var = (d22) obj;
                d22Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float interpolation = k93.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float i = Utilities.i((floatValue - 650.0f) / 200.0f, 1.0f, 0.0f);
                d22Var.w = interpolation;
                d22Var.x = i;
                d22Var.invalidate();
                return;
            case 2:
                ((e22) obj).j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 3:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y42 y42Var = ((x32) obj).e;
                s32 s32Var = y42Var.E2;
                s32Var.setAlpha(1.0f - floatValue2);
                y42Var.L2.setAlpha(floatValue2);
                float M = floatValue2 * cn.M(36.0f);
                y42Var.M2 = M;
                s32Var.setTranslationY(M);
                return;
            case 4:
                s32 s32Var2 = (s32) obj;
                y42 y42Var2 = s32Var2.b;
                y42Var2.c3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y42Var2.O1.invalidate();
                y42Var2.P1.invalidate();
                s32Var2.invalidate();
                return;
            case 5:
                ((s52) obj).W.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 6:
                ((r72) obj).l0(valueAnimator);
                return;
            case 7:
                q92 q92Var = (q92) obj;
                q92Var.getClass();
                q92Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q92Var.O.z.invalidate();
                return;
            case 8:
                ((ob2) obj).i0(valueAnimator);
                return;
            case 9:
                ff2 ff2Var = (ff2) obj;
                wx1 wx1Var = ff2Var.F;
                if (wx1Var != null) {
                    wx1Var.V7();
                    if (wx1Var.h9 != null) {
                        wx1Var.fragmentView.invalidate();
                        return;
                    }
                    return;
                }
                ff2Var.G.invalidate();
                return;
            case 10:
                dg2 dg2Var = (dg2) obj;
                dg2Var.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dg2Var.invalidate();
                return;
            case 11:
                bi2 bi2Var = (bi2) obj;
                bi2Var.getClass();
                bi2Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FrameLayout frameLayout = bi2Var.e;
                if (frameLayout != null) {
                    frameLayout.invalidate();
                    return;
                }
                return;
            case 12:
                ei2 ei2Var = (ei2) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ei2Var.d = floatValue3;
                ei2Var.setShown(floatValue3);
                ei2Var.a(false);
                return;
            case 13:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gi2 gi2Var = ((hi2) obj).b;
                if (gi2Var != null) {
                    gi2Var.setAlpha(floatValue4);
                    return;
                }
                return;
            case 14:
                aj2 aj2Var = (aj2) obj;
                aj2Var.Y1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aj2Var.B1.setTranslationY((-cn.M(7.0f)) * aj2Var.Y1);
                return;
            case 15:
                cp2 cp2Var = (cp2) obj;
                cp2Var.getClass();
                cp2Var.a2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cp2Var.invalidate();
                if (cp2Var.getParent() != null) {
                    ((ViewGroup) cp2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 16:
                no2 no2Var = (no2) obj;
                no2Var.Z1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                no2Var.invalidate();
                if (no2Var.getParent() != null) {
                    ((ViewGroup) no2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 17:
                tp2 tp2Var = (tp2) obj;
                tp2Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tp2Var.a.invalidate();
                return;
            case 18:
                tr2 tr2Var = (tr2) obj;
                tr2Var.h = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                tr2Var.invalidate();
                return;
            case 19:
                z23 z23Var = (z23) obj;
                z23Var.k = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = z23Var.F;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 20:
                bn3 bn3Var = (bn3) obj;
                bn3Var.S.e = cn.V1(0.0f, 1.0f - bn3Var.f0.h0, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                bn3Var.invalidate();
                return;
            case 21:
                ((aq3) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 22:
                ((is3) obj).a.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 23:
                m54 m54Var = (m54) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m54Var.C1 = floatValue5;
                m54Var.p1.setAlpha(floatValue5);
                m54Var.t1.setAlpha(m54Var.C1);
                m54Var.u1.setAlpha(m54Var.C1);
                m54Var.b.invalidate();
                return;
            case 24:
                f54 f54Var = (f54) obj;
                f54Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (f54Var.getParent() instanceof View) {
                    ((View) f54Var.getParent()).invalidate();
                    return;
                }
                return;
            case 25:
                i54 i54Var = (i54) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i54Var.w = floatValue6;
                TextView textView = i54Var.c;
                textView.setScaleX(1.0f - floatValue6);
                textView.setScaleY(1.0f - i54Var.w);
                textView.setAlpha(1.0f - i54Var.w);
                TextView textView2 = i54Var.d;
                textView2.setScaleX(i54Var.w);
                textView2.setScaleY(i54Var.w);
                textView2.setAlpha(i54Var.w);
                return;
            case 26:
                v54 v54Var = (v54) obj;
                v54Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v54Var.d();
                return;
            case 27:
                x54 x54Var = (x54) obj;
                x54Var.getClass();
                x54Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x54Var.invalidate();
                x54Var.requestLayout();
                x54Var.c();
                x54Var.s.b.invalidate();
                return;
            case 28:
                w84 w84Var = (w84) obj;
                w84Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w84Var.invalidate();
                return;
            default:
                b94 b94Var = (b94) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b94Var.x = floatValue7;
                View view2 = b94Var.w;
                if (view2 != null) {
                    view2.setAlpha(floatValue7);
                    return;
                }
                xfa xfaVar = b94Var.s;
                if (xfaVar != null) {
                    xfaVar.invalidate();
                    return;
                }
                return;
        }
    }
}
