package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
public final class vu1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public vu1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                wu1 wu1Var = (wu1) obj;
                wu1Var.setBubbleOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                wu1Var.invalidate();
                return;
            case 1:
                y12 y12Var = (y12) obj;
                y12Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float interpolation = d93.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float i = Utilities.i((floatValue - 650.0f) / 200.0f, 1.0f, 0.0f);
                y12Var.w = interpolation;
                y12Var.x = i;
                y12Var.invalidate();
                return;
            case 2:
                ((z12) obj).j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 3:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t42 t42Var = ((s32) obj).e;
                n32 n32Var = t42Var.E2;
                n32Var.setAlpha(1.0f - floatValue2);
                t42Var.L2.setAlpha(floatValue2);
                float M = floatValue2 * an.M(36.0f);
                t42Var.M2 = M;
                n32Var.setTranslationY(M);
                return;
            case 4:
                n32 n32Var2 = (n32) obj;
                t42 t42Var2 = n32Var2.b;
                t42Var2.c3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t42Var2.O1.invalidate();
                t42Var2.P1.invalidate();
                n32Var2.invalidate();
                return;
            case 5:
                ((n52) obj).W.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 6:
                ((m72) obj).m0(valueAnimator);
                return;
            case 7:
                l92 l92Var = (l92) obj;
                l92Var.getClass();
                l92Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l92Var.O.z.invalidate();
                return;
            case 8:
                ((ib2) obj).j0(valueAnimator);
                return;
            case 9:
                ye2 ye2Var = (ye2) obj;
                rx1 rx1Var = ye2Var.F;
                if (rx1Var != null) {
                    rx1Var.Y7();
                    if (rx1Var.i9 != null) {
                        rx1Var.fragmentView.invalidate();
                        return;
                    }
                    return;
                }
                ye2Var.G.invalidate();
                return;
            case 10:
                wf2 wf2Var = (wf2) obj;
                wf2Var.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wf2Var.invalidate();
                return;
            case 11:
                uh2 uh2Var = (uh2) obj;
                uh2Var.getClass();
                uh2Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FrameLayout frameLayout = uh2Var.e;
                if (frameLayout != null) {
                    frameLayout.invalidate();
                    return;
                }
                return;
            case 12:
                xh2 xh2Var = (xh2) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xh2Var.d = floatValue3;
                xh2Var.setShown(floatValue3);
                xh2Var.a(false);
                return;
            case 13:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zh2 zh2Var = ((ai2) obj).b;
                if (zh2Var != null) {
                    zh2Var.setAlpha(floatValue4);
                    return;
                }
                return;
            case 14:
                ti2 ti2Var = (ti2) obj;
                ti2Var.Y1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ti2Var.B1.setTranslationY((-an.M(7.0f)) * ti2Var.Y1);
                return;
            case 15:
                wo2 wo2Var = (wo2) obj;
                wo2Var.getClass();
                wo2Var.a2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wo2Var.invalidate();
                if (wo2Var.getParent() != null) {
                    ((ViewGroup) wo2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 16:
                ho2 ho2Var = (ho2) obj;
                ho2Var.Z1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ho2Var.invalidate();
                if (ho2Var.getParent() != null) {
                    ((ViewGroup) ho2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 17:
                np2 np2Var = (np2) obj;
                np2Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                np2Var.a.invalidate();
                return;
            case 18:
                nr2 nr2Var = (nr2) obj;
                nr2Var.h = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                nr2Var.invalidate();
                return;
            case 19:
                t23 t23Var = (t23) obj;
                t23Var.k = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = t23Var.F;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 20:
                wm3 wm3Var = (wm3) obj;
                wm3Var.S.e = an.V1(0.0f, 1.0f - wm3Var.f0.h0, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                wm3Var.invalidate();
                return;
            case 21:
                ((vp3) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 22:
                ((es3) obj).a.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 23:
                i54 i54Var = (i54) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i54Var.C1 = floatValue5;
                i54Var.p1.setAlpha(floatValue5);
                i54Var.t1.setAlpha(i54Var.C1);
                i54Var.u1.setAlpha(i54Var.C1);
                i54Var.b.invalidate();
                return;
            case 24:
                b54 b54Var = (b54) obj;
                b54Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (b54Var.getParent() instanceof View) {
                    ((View) b54Var.getParent()).invalidate();
                    return;
                }
                return;
            case 25:
                e54 e54Var = (e54) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e54Var.w = floatValue6;
                TextView textView = e54Var.c;
                textView.setScaleX(1.0f - floatValue6);
                textView.setScaleY(1.0f - e54Var.w);
                textView.setAlpha(1.0f - e54Var.w);
                TextView textView2 = e54Var.d;
                textView2.setScaleX(e54Var.w);
                textView2.setScaleY(e54Var.w);
                textView2.setAlpha(e54Var.w);
                return;
            case 26:
                r54 r54Var = (r54) obj;
                r54Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r54Var.d();
                return;
            case 27:
                t54 t54Var = (t54) obj;
                t54Var.getClass();
                t54Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t54Var.invalidate();
                t54Var.requestLayout();
                t54Var.c();
                t54Var.s.b.invalidate();
                return;
            case 28:
                s84 s84Var = (s84) obj;
                s84Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s84Var.invalidate();
                return;
            default:
                x84 x84Var = (x84) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x84Var.x = floatValue7;
                View view2 = x84Var.w;
                if (view2 != null) {
                    view2.setAlpha(floatValue7);
                    return;
                }
                pga pgaVar = x84Var.s;
                if (pgaVar != null) {
                    pgaVar.invalidate();
                    return;
                }
                return;
        }
    }
}
