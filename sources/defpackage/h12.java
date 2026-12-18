package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
public final class h12 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public h12(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                i12 i12Var = (i12) obj;
                i12Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float interpolation = i83.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float i = Utilities.i((floatValue - 650.0f) / 200.0f, 1.0f, 0.0f);
                i12Var.w = interpolation;
                i12Var.x = i;
                i12Var.invalidate();
                return;
            case 1:
                ((j12) obj).j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d42 d42Var = ((c32) obj).e;
                x22 x22Var = d42Var.E2;
                x22Var.setAlpha(1.0f - floatValue2);
                d42Var.L2.setAlpha(floatValue2);
                float M = floatValue2 * cm.M(36.0f);
                d42Var.M2 = M;
                x22Var.setTranslationY(M);
                return;
            case 3:
                x22 x22Var2 = (x22) obj;
                d42 d42Var2 = x22Var2.b;
                d42Var2.c3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d42Var2.O1.invalidate();
                d42Var2.P1.invalidate();
                x22Var2.invalidate();
                return;
            case 4:
                ((x42) obj).W.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 5:
                ((w62) obj).l0(valueAnimator);
                return;
            case 6:
                v82 v82Var = (v82) obj;
                v82Var.getClass();
                v82Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v82Var.O.z.invalidate();
                return;
            case 7:
                ((ta2) obj).i0(valueAnimator);
                return;
            case 8:
                fe2 fe2Var = (fe2) obj;
                zw1 zw1Var = fe2Var.F;
                if (zw1Var != null) {
                    zw1Var.T7();
                    if (zw1Var.f9 != null) {
                        zw1Var.fragmentView.invalidate();
                        return;
                    }
                    return;
                }
                fe2Var.G.invalidate();
                return;
            case 9:
                bf2 bf2Var = (bf2) obj;
                bf2Var.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bf2Var.invalidate();
                return;
            case 10:
                ah2 ah2Var = (ah2) obj;
                ah2Var.getClass();
                ah2Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FrameLayout frameLayout = ah2Var.e;
                if (frameLayout != null) {
                    frameLayout.invalidate();
                    return;
                }
                return;
            case 11:
                dh2 dh2Var = (dh2) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dh2Var.d = floatValue3;
                dh2Var.setShown(floatValue3);
                dh2Var.a(false);
                return;
            case 12:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fh2 fh2Var = ((gh2) obj).b;
                if (fh2Var != null) {
                    fh2Var.setAlpha(floatValue4);
                    return;
                }
                return;
            case 13:
                yh2 yh2Var = (yh2) obj;
                yh2Var.Y1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yh2Var.B1.setTranslationY((-cm.M(7.0f)) * yh2Var.Y1);
                return;
            case 14:
                co2 co2Var = (co2) obj;
                co2Var.getClass();
                co2Var.a2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                co2Var.invalidate();
                if (co2Var.getParent() != null) {
                    ((ViewGroup) co2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 15:
                mn2 mn2Var = (mn2) obj;
                mn2Var.Z1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mn2Var.invalidate();
                if (mn2Var.getParent() != null) {
                    ((ViewGroup) mn2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 16:
                to2 to2Var = (to2) obj;
                to2Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                to2Var.a.invalidate();
                return;
            case 17:
                sq2 sq2Var = (sq2) obj;
                sq2Var.h = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                sq2Var.invalidate();
                return;
            case 18:
                z13 z13Var = (z13) obj;
                z13Var.k = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = z13Var.F;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 19:
                yl3 yl3Var = (yl3) obj;
                yl3Var.S.e = cm.U1(0.0f, 1.0f - yl3Var.f0.h0, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                yl3Var.invalidate();
                return;
            case 20:
                ((xo3) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 21:
                ((gr3) obj).a.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 22:
                h44 h44Var = (h44) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h44Var.C1 = floatValue5;
                h44Var.p1.setAlpha(floatValue5);
                h44Var.t1.setAlpha(h44Var.C1);
                h44Var.u1.setAlpha(h44Var.C1);
                h44Var.b.invalidate();
                return;
            case 23:
                a44 a44Var = (a44) obj;
                a44Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (a44Var.getParent() instanceof View) {
                    ((View) a44Var.getParent()).invalidate();
                    return;
                }
                return;
            case 24:
                d44 d44Var = (d44) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d44Var.w = floatValue6;
                TextView textView = d44Var.c;
                textView.setScaleX(1.0f - floatValue6);
                textView.setScaleY(1.0f - d44Var.w);
                textView.setAlpha(1.0f - d44Var.w);
                TextView textView2 = d44Var.d;
                textView2.setScaleX(d44Var.w);
                textView2.setScaleY(d44Var.w);
                textView2.setAlpha(d44Var.w);
                return;
            case 25:
                q44 q44Var = (q44) obj;
                q44Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q44Var.d();
                return;
            case 26:
                s44 s44Var = (s44) obj;
                s44Var.getClass();
                s44Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s44Var.invalidate();
                s44Var.requestLayout();
                s44Var.c();
                s44Var.s.b.invalidate();
                return;
            case 27:
                r74 r74Var = (r74) obj;
                r74Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r74Var.invalidate();
                return;
            case 28:
                w74 w74Var = (w74) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w74Var.x = floatValue7;
                View view2 = w74Var.w;
                if (view2 != null) {
                    view2.setAlpha(floatValue7);
                    return;
                }
                gfa gfaVar = w74Var.s;
                if (gfaVar != null) {
                    gfaVar.invalidate();
                    return;
                }
                return;
            default:
                tg4 tg4Var = (tg4) obj;
                tg4Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tg4Var.requestLayout();
                tg4Var.invalidate();
                return;
        }
    }
}
