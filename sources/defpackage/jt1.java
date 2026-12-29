package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
public final class jt1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public jt1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                kt1 kt1Var = (kt1) obj;
                kt1Var.setBubbleOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                kt1Var.invalidate();
                return;
            case 1:
                e02 e02Var = (e02) obj;
                e02Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float interpolation = i63.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float i = Utilities.i((floatValue - 650.0f) / 200.0f, 1.0f, 0.0f);
                e02Var.w = interpolation;
                e02Var.x = i;
                e02Var.invalidate();
                return;
            case 2:
                ((f02) obj).j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 3:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w22 w22Var = (w22) ((c90) obj).e;
                t12 t12Var = w22Var.E2;
                t12Var.setAlpha(1.0f - floatValue2);
                w22Var.L2.setAlpha(floatValue2);
                float M = floatValue2 * nm.M(36.0f);
                w22Var.M2 = M;
                t12Var.setTranslationY(M);
                return;
            case 4:
                t12 t12Var2 = (t12) obj;
                w22 w22Var2 = t12Var2.b;
                w22Var2.c3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w22Var2.O1.invalidate();
                w22Var2.P1.invalidate();
                t12Var2.invalidate();
                return;
            case 5:
                ((q32) obj).W.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 6:
                ((n52) obj).m0(valueAnimator);
                return;
            case 7:
                m72 m72Var = (m72) obj;
                m72Var.getClass();
                m72Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m72Var.O.z.invalidate();
                return;
            case 8:
                ((i92) obj).j0(valueAnimator);
                return;
            case 9:
                rc2 rc2Var = (rc2) obj;
                yv1 yv1Var = rc2Var.F;
                if (yv1Var != null) {
                    yv1Var.Y7();
                    if (yv1Var.i9 != null) {
                        yv1Var.fragmentView.invalidate();
                        return;
                    }
                    return;
                }
                rc2Var.G.invalidate();
                return;
            case 10:
                pd2 pd2Var = (pd2) obj;
                pd2Var.ya = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pd2Var.invalidate();
                return;
            case 11:
                mf2 mf2Var = (mf2) obj;
                mf2Var.getClass();
                mf2Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FrameLayout frameLayout = mf2Var.e;
                if (frameLayout != null) {
                    frameLayout.invalidate();
                    return;
                }
                return;
            case 12:
                pf2 pf2Var = (pf2) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pf2Var.d = floatValue3;
                pf2Var.setShown(floatValue3);
                pf2Var.a(false);
                return;
            case 13:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rf2 rf2Var = ((sf2) obj).b;
                if (rf2Var != null) {
                    rf2Var.setAlpha(floatValue4);
                    return;
                }
                return;
            case 14:
                ig2 ig2Var = (ig2) obj;
                ig2Var.Y1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ig2Var.B1.setTranslationY((-nm.M(7.0f)) * ig2Var.Y1);
                return;
            case 15:
                im2 im2Var = (im2) obj;
                im2Var.getClass();
                im2Var.a2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                im2Var.invalidate();
                if (im2Var.getParent() != null) {
                    ((ViewGroup) im2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 16:
                tl2 tl2Var = (tl2) obj;
                tl2Var.Z1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tl2Var.invalidate();
                if (tl2Var.getParent() != null) {
                    ((ViewGroup) tl2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 17:
                zm2 zm2Var = (zm2) obj;
                zm2Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zm2Var.a.invalidate();
                return;
            case 18:
                zo2 zo2Var = (zo2) obj;
                zo2Var.h = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                zo2Var.invalidate();
                return;
            case 19:
                a03 a03Var = (a03) obj;
                a03Var.k = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = a03Var.F;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 20:
                zj3 zj3Var = (zj3) obj;
                zj3Var.S.e = nm.V1(0.0f, 1.0f - zj3Var.f0.h0, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                zj3Var.invalidate();
                return;
            case 21:
                ((wm3) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 22:
                ((ep3) obj).a.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 23:
                f24 f24Var = (f24) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f24Var.C1 = floatValue5;
                f24Var.p1.setAlpha(floatValue5);
                f24Var.t1.setAlpha(f24Var.C1);
                f24Var.u1.setAlpha(f24Var.C1);
                f24Var.b.invalidate();
                return;
            case 24:
                y14 y14Var = (y14) obj;
                y14Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (y14Var.getParent() instanceof View) {
                    ((View) y14Var.getParent()).invalidate();
                    return;
                }
                return;
            case 25:
                b24 b24Var = (b24) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b24Var.w = floatValue6;
                TextView textView = b24Var.c;
                textView.setScaleX(1.0f - floatValue6);
                textView.setScaleY(1.0f - b24Var.w);
                textView.setAlpha(1.0f - b24Var.w);
                TextView textView2 = b24Var.d;
                textView2.setScaleX(b24Var.w);
                textView2.setScaleY(b24Var.w);
                textView2.setAlpha(b24Var.w);
                return;
            case 26:
                o24 o24Var = (o24) obj;
                o24Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o24Var.d();
                return;
            case 27:
                q24 q24Var = (q24) obj;
                q24Var.getClass();
                q24Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q24Var.invalidate();
                q24Var.requestLayout();
                q24Var.c();
                q24Var.s.b.invalidate();
                return;
            case 28:
                e54 e54Var = (e54) obj;
                e54Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e54Var.invalidate();
                return;
            default:
                i34 i34Var = (i34) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i34Var.x = floatValue7;
                View view2 = i34Var.w;
                if (view2 != null) {
                    view2.setAlpha(floatValue7);
                    return;
                }
                p8a p8aVar = i34Var.s;
                if (p8aVar != null) {
                    p8aVar.invalidate();
                    return;
                }
                return;
        }
    }
}
