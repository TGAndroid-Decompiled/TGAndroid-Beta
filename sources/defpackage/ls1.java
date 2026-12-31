package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
public final class ls1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public ls1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ms1 ms1Var = (ms1) obj;
                ms1Var.setBubbleOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ms1Var.invalidate();
                return;
            case 1:
                az1 az1Var = (az1) obj;
                az1Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float interpolation = t43.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float i = Utilities.i((floatValue - 650.0f) / 200.0f, 1.0f, 0.0f);
                az1Var.w = interpolation;
                az1Var.x = i;
                az1Var.invalidate();
                return;
            case 2:
                ((bz1) obj).j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 3:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s12 s12Var = (s12) ((x80) obj).e;
                p02 p02Var = s12Var.E2;
                p02Var.setAlpha(1.0f - floatValue2);
                s12Var.L2.setAlpha(floatValue2);
                float M = floatValue2 * pm.M(36.0f);
                s12Var.M2 = M;
                p02Var.setTranslationY(M);
                return;
            case 4:
                p02 p02Var2 = (p02) obj;
                s12 s12Var2 = p02Var2.b;
                s12Var2.c3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s12Var2.O1.invalidate();
                s12Var2.P1.invalidate();
                p02Var2.invalidate();
                return;
            case 5:
                ((m22) obj).W.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 6:
                ((j42) obj).l0(valueAnimator);
                return;
            case 7:
                h62 h62Var = (h62) obj;
                h62Var.getClass();
                h62Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h62Var.O.z.invalidate();
                return;
            case 8:
                ((b82) obj).i0(valueAnimator);
                return;
            case 9:
                jb2 jb2Var = (jb2) obj;
                wu1 wu1Var = jb2Var.F;
                if (wu1Var != null) {
                    wu1Var.Y7();
                    if (wu1Var.i9 != null) {
                        wu1Var.fragmentView.invalidate();
                        return;
                    }
                    return;
                }
                jb2Var.G.invalidate();
                return;
            case 10:
                hc2 hc2Var = (hc2) obj;
                hc2Var.ya = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hc2Var.invalidate();
                return;
            case 11:
                ce2 ce2Var = (ce2) obj;
                ce2Var.getClass();
                ce2Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FrameLayout frameLayout = ce2Var.e;
                if (frameLayout != null) {
                    frameLayout.invalidate();
                    return;
                }
                return;
            case 12:
                fe2 fe2Var = (fe2) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fe2Var.d = floatValue3;
                fe2Var.setShown(floatValue3);
                fe2Var.a(false);
                return;
            case 13:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                he2 he2Var = ((ie2) obj).b;
                if (he2Var != null) {
                    he2Var.setAlpha(floatValue4);
                    return;
                }
                return;
            case 14:
                we2 we2Var = (we2) obj;
                we2Var.Y1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                we2Var.B1.setTranslationY((-pm.M(7.0f)) * we2Var.Y1);
                return;
            case 15:
                vk2 vk2Var = (vk2) obj;
                vk2Var.getClass();
                vk2Var.a2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vk2Var.invalidate();
                if (vk2Var.getParent() != null) {
                    ((ViewGroup) vk2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 16:
                gk2 gk2Var = (gk2) obj;
                gk2Var.Z1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gk2Var.invalidate();
                if (gk2Var.getParent() != null) {
                    ((ViewGroup) gk2Var.getParent()).invalidate();
                    return;
                }
                return;
            case 17:
                ml2 ml2Var = (ml2) obj;
                ml2Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ml2Var.a.invalidate();
                return;
            case 18:
                ln2 ln2Var = (ln2) obj;
                ln2Var.h = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ln2Var.invalidate();
                return;
            case 19:
                ly2 ly2Var = (ly2) obj;
                ly2Var.k = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = ly2Var.F;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 20:
                ii3 ii3Var = (ii3) obj;
                ii3Var.S.e = pm.V1(0.0f, 1.0f - ii3Var.f0.h0, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ii3Var.invalidate();
                return;
            case 21:
                ((fl3) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 22:
                ((on3) obj).a.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 23:
                l04 l04Var = (l04) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l04Var.C1 = floatValue5;
                l04Var.p1.setAlpha(floatValue5);
                l04Var.t1.setAlpha(l04Var.C1);
                l04Var.u1.setAlpha(l04Var.C1);
                l04Var.b.invalidate();
                return;
            case 24:
                f04 f04Var = (f04) obj;
                f04Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (f04Var.getParent() instanceof View) {
                    ((View) f04Var.getParent()).invalidate();
                    return;
                }
                return;
            case 25:
                h04 h04Var = (h04) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h04Var.w = floatValue6;
                TextView textView = h04Var.c;
                textView.setScaleX(1.0f - floatValue6);
                textView.setScaleY(1.0f - h04Var.w);
                textView.setAlpha(1.0f - h04Var.w);
                TextView textView2 = h04Var.d;
                textView2.setScaleX(h04Var.w);
                textView2.setScaleY(h04Var.w);
                textView2.setAlpha(h04Var.w);
                return;
            case 26:
                u04 u04Var = (u04) obj;
                u04Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u04Var.d();
                return;
            case 27:
                w04 w04Var = (w04) obj;
                w04Var.getClass();
                w04Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w04Var.invalidate();
                w04Var.requestLayout();
                w04Var.c();
                w04Var.s.b.invalidate();
                return;
            case 28:
                h34 h34Var = (h34) obj;
                h34Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h34Var.invalidate();
                return;
            default:
                o14 o14Var = (o14) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o14Var.x = floatValue7;
                View view2 = o14Var.w;
                if (view2 != null) {
                    view2.setAlpha(floatValue7);
                    return;
                }
                o2a o2aVar = o14Var.s;
                if (o2aVar != null) {
                    o2aVar.invalidate();
                    return;
                }
                return;
        }
    }
}
