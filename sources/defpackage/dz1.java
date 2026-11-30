package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class dz1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public dz1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ez1) obj).g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s12 s12Var = ((x02) obj).e;
                p02 p02Var = s12Var.u3;
                p02Var.setAlpha(1.0f - floatValue);
                s12Var.B3.setAlpha(floatValue);
                float M = floatValue * gl.M(36.0f);
                s12Var.C3 = M;
                p02Var.setTranslationY(M);
                return;
            case 2:
                p02 p02Var2 = (p02) obj;
                s12 s12Var2 = p02Var2.b;
                s12Var2.S3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s12Var2.z2.invalidate();
                s12Var2.A2.invalidate();
                p02Var2.invalidate();
                return;
            case 3:
                ((m42) obj).W(valueAnimator);
                return;
            case 4:
                f62 f62Var = (f62) obj;
                f62Var.getClass();
                f62Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f62Var.O.z.invalidate();
                return;
            case 5:
                ib2 ib2Var = (ib2) obj;
                cv1 cv1Var = ib2Var.F;
                if (cv1Var != null) {
                    cv1Var.P7();
                    if (cv1Var.a9 != null) {
                        cv1Var.fragmentView.invalidate();
                        return;
                    }
                    return;
                }
                ib2Var.G.invalidate();
                return;
            case 6:
                ec2 ec2Var = (ec2) obj;
                ec2Var.Z9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ec2Var.invalidate();
                return;
            case 7:
                yd2 yd2Var = (yd2) obj;
                yd2Var.getClass();
                yd2Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FrameLayout frameLayout = yd2Var.e;
                if (frameLayout != null) {
                    frameLayout.invalidate();
                    return;
                }
                return;
            case 8:
                be2 be2Var = (be2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                be2Var.d = floatValue2;
                be2Var.setShown(floatValue2);
                be2Var.a(false);
                return;
            case 9:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                de2 de2Var = ((fe2) obj).b;
                if (de2Var != null) {
                    de2Var.setAlpha(floatValue3);
                    return;
                }
                return;
            case 10:
                xe2 xe2Var = (xe2) obj;
                xe2Var.Z1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xe2Var.C1.setTranslationY((-gl.M(7.0f)) * xe2Var.Z1);
                return;
            case 11:
                xk2 xk2Var = (xk2) obj;
                xk2Var.getClass();
                xk2Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xk2Var.invalidate();
                if (xk2Var.getParent() != null) {
                    ((ViewGroup) xk2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 12:
                hk2 hk2Var = (hk2) obj;
                hk2Var.W1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hk2Var.invalidate();
                if (hk2Var.getParent() != null) {
                    ((ViewGroup) hk2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 13:
                nl2 nl2Var = (nl2) obj;
                nl2Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nl2Var.a.invalidate();
                return;
            case 14:
                mn2 mn2Var = (mn2) obj;
                mn2Var.h = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                mn2Var.invalidate();
                return;
            case 15:
                my2 my2Var = (my2) obj;
                my2Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = my2Var.G;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 16:
                xg3 xg3Var = (xg3) obj;
                xg3Var.P.e = gl.S1(0.0f, 1.0f - xg3Var.c0.e0, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                xg3Var.invalidate();
                return;
            case 17:
                ((zj3) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 18:
                ((jm3) obj).a.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 19:
                uy3 uy3Var = (uy3) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uy3Var.D1 = floatValue4;
                uy3Var.q1.setAlpha(floatValue4);
                uy3Var.u1.setAlpha(uy3Var.D1);
                uy3Var.v1.setAlpha(uy3Var.D1);
                uy3Var.b.invalidate();
                return;
            case 20:
                ny3 ny3Var = (ny3) obj;
                ny3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (ny3Var.getParent() instanceof View) {
                    ((View) ny3Var.getParent()).invalidate();
                    return;
                }
                return;
            case 21:
                qy3 qy3Var = (qy3) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qy3Var.w = floatValue5;
                TextView textView = qy3Var.c;
                textView.setScaleX(1.0f - floatValue5);
                textView.setScaleY(1.0f - qy3Var.w);
                textView.setAlpha(1.0f - qy3Var.w);
                TextView textView2 = qy3Var.d;
                textView2.setScaleX(qy3Var.w);
                textView2.setScaleY(qy3Var.w);
                textView2.setAlpha(qy3Var.w);
                return;
            case 22:
                dz3 dz3Var = (dz3) obj;
                dz3Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dz3Var.d();
                return;
            case 23:
                fz3 fz3Var = (fz3) obj;
                fz3Var.getClass();
                fz3Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fz3Var.invalidate();
                fz3Var.requestLayout();
                fz3Var.c();
                fz3Var.s.b.invalidate();
                return;
            case 24:
                g24 g24Var = (g24) obj;
                g24Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g24Var.invalidate();
                return;
            case 25:
                l24 l24Var = (l24) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l24Var.x = floatValue6;
                View view2 = l24Var.w;
                if (view2 != null) {
                    view2.setAlpha(floatValue6);
                    return;
                }
                st stVar = l24Var.s;
                if (stVar != null) {
                    stVar.invalidate();
                    return;
                }
                return;
            case 26:
                z94 z94Var = (z94) obj;
                z94Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z94Var.b();
                z94Var.invalidate();
                return;
            case 27:
                eg4 eg4Var = (eg4) obj;
                eg4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eg4Var.invalidate();
                return;
            case 28:
                ((ch4) obj).f(valueAnimator);
                return;
            default:
                ch4 ch4Var = ((ug4) obj).F;
                ch4Var.G.invalidate();
                ch4Var.invalidate();
                return;
        }
    }
}
