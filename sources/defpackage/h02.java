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
                float M = floatValue * am.M(36.0f);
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
                ((u52) obj).l0(valueAnimator);
                return;
            case 5:
                s72 s72Var = (s72) obj;
                s72Var.getClass();
                s72Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s72Var.O.z.invalidate();
                return;
            case 6:
                ((q92) obj).i0(valueAnimator);
                return;
            case 7:
                xc2 xc2Var = (xc2) obj;
                hw1 hw1Var = xc2Var.F;
                if (hw1Var != null) {
                    hw1Var.Q7();
                    if (hw1Var.b9 != null) {
                        hw1Var.fragmentView.invalidate();
                        return;
                    }
                    return;
                }
                xc2Var.G.invalidate();
                return;
            case 8:
                td2 td2Var = (td2) obj;
                td2Var.ba = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                td2Var.invalidate();
                return;
            case 9:
                of2 of2Var = (of2) obj;
                of2Var.getClass();
                of2Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FrameLayout frameLayout = of2Var.e;
                if (frameLayout != null) {
                    frameLayout.invalidate();
                    return;
                }
                return;
            case 10:
                rf2 rf2Var = (rf2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rf2Var.d = floatValue2;
                rf2Var.setShown(floatValue2);
                rf2Var.a(false);
                return;
            case 11:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tf2 tf2Var = ((uf2) obj).b;
                if (tf2Var != null) {
                    tf2Var.setAlpha(floatValue3);
                    return;
                }
                return;
            case 12:
                mg2 mg2Var = (mg2) obj;
                mg2Var.V1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mg2Var.y1.setTranslationY((-am.M(7.0f)) * mg2Var.V1);
                return;
            case 13:
                nm2 nm2Var = (nm2) obj;
                nm2Var.getClass();
                nm2Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nm2Var.invalidate();
                if (nm2Var.getParent() != null) {
                    ((ViewGroup) nm2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 14:
                xl2 xl2Var = (xl2) obj;
                xl2Var.W1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xl2Var.invalidate();
                if (xl2Var.getParent() != null) {
                    ((ViewGroup) xl2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 15:
                en2 en2Var = (en2) obj;
                en2Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                en2Var.a.invalidate();
                return;
            case 16:
                cp2 cp2Var = (cp2) obj;
                cp2Var.h = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                cp2Var.invalidate();
                return;
            case 17:
                h03 h03Var = (h03) obj;
                h03Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = h03Var.G;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 18:
                xi3 xi3Var = (xi3) obj;
                xi3Var.P.e = am.U1(0.0f, 1.0f - xi3Var.c0.e0, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                xi3Var.invalidate();
                return;
            case 19:
                ((wl3) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 20:
                ((eo3) obj).a.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 21:
                w04 w04Var = (w04) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w04Var.z1 = floatValue4;
                w04Var.m1.setAlpha(floatValue4);
                w04Var.q1.setAlpha(w04Var.z1);
                w04Var.r1.setAlpha(w04Var.z1);
                w04Var.b.invalidate();
                return;
            case 22:
                p04 p04Var = (p04) obj;
                p04Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (p04Var.getParent() instanceof View) {
                    ((View) p04Var.getParent()).invalidate();
                    return;
                }
                return;
            case 23:
                s04 s04Var = (s04) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s04Var.w = floatValue5;
                TextView textView = s04Var.c;
                textView.setScaleX(1.0f - floatValue5);
                textView.setScaleY(1.0f - s04Var.w);
                textView.setAlpha(1.0f - s04Var.w);
                TextView textView2 = s04Var.d;
                textView2.setScaleX(s04Var.w);
                textView2.setScaleY(s04Var.w);
                textView2.setAlpha(s04Var.w);
                return;
            case 24:
                f14 f14Var = (f14) obj;
                f14Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f14Var.d();
                return;
            case 25:
                h14 h14Var = (h14) obj;
                h14Var.getClass();
                h14Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h14Var.invalidate();
                h14Var.requestLayout();
                h14Var.c();
                h14Var.s.b.invalidate();
                return;
            case 26:
                h44 h44Var = (h44) obj;
                h44Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h44Var.invalidate();
                return;
            case 27:
                m44 m44Var = (m44) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m44Var.x = floatValue6;
                View view2 = m44Var.w;
                if (view2 != null) {
                    view2.setAlpha(floatValue6);
                    return;
                }
                f6a f6aVar = m44Var.s;
                if (f6aVar != null) {
                    f6aVar.invalidate();
                    return;
                }
                return;
            case 28:
                oc4 oc4Var = (oc4) obj;
                oc4Var.l0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oc4Var.requestLayout();
                oc4Var.invalidate();
                return;
            default:
                gc4 gc4Var = (gc4) obj;
                gc4Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gc4Var.invalidate();
                return;
        }
    }
}
