package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class e39 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public e39(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        float f2 = 1.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                g39 g39Var = (g39) obj;
                g39Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g39Var.c();
                return;
            case 1:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.t0;
                dy8 dy8Var = profileStoriesView.h;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.H = floatValue;
                dy8Var.S = floatValue;
                dy8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 2:
                p59 p59Var = (p59) obj;
                p59Var.E = am.V1(valueAnimator.getAnimatedFraction(), p59Var.F);
                p59Var.h.setTextColor(vo2.f(p59Var.E, jwb.x0(null, jwb.z6, false), jwb.x0(null, jwb.q6, false)));
                return;
            case 3:
                i79 i79Var = (i79) obj;
                i79Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i79Var.invalidate();
                return;
            case 4:
                ((r79) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 5:
                bb9 bb9Var = (bb9) obj;
                bb9Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bb9Var.invalidate();
                return;
            case 6:
                mb9 mb9Var = (mb9) obj;
                mb9Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mb9Var.e.setAlpha(floatValue2);
                mb9Var.h.setAlpha(1.0f - floatValue2);
                return;
            case 7:
                ec9 ec9Var = (ec9) obj;
                ec9Var.C0 = ((Float) ec9Var.z0.getAnimatedValue()).floatValue();
                f6a f6aVar = ec9Var.T;
                if (f6aVar != null) {
                    f6aVar.invalidate();
                }
                ec9Var.invalidate();
                return;
            case 8:
                p73 p73Var = (p73) obj;
                p73Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p73Var.setScaleX(floatValue3);
                p73Var.setScaleY(floatValue3);
                ((ec9) p73Var.c).T.invalidate();
                return;
            case 9:
                ((tv2) obj).accept((Float) valueAnimator.getAnimatedValue());
                return;
            case 10:
                cc9 cc9Var = (cc9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cc9Var.J = floatValue4;
                bc9 bc9Var = cc9Var.b;
                if (cc9Var.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                bc9Var.setScaleY(floatValue4 * f);
                float f3 = cc9Var.J;
                if (cc9Var.x) {
                    f2 = 0.76f;
                }
                bc9Var.setScaleX(f3 * f2);
                return;
            case 11:
                si9 si9Var = (si9) obj;
                si9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                si9Var.invalidateSelf();
                return;
            case 12:
                zq9 zq9Var = (zq9) obj;
                zq9Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zq9Var.requestLayout();
                zq9Var.invalidate();
                return;
            case 13:
                rr9 rr9Var = (rr9) obj;
                rr9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rr9Var.t.run();
                return;
            case 14:
                hs9 hs9Var = (hs9) obj;
                hs9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = hs9Var.Y;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 15:
                sk3 sk3Var = (sk3) obj;
                sk3Var.getClass();
                sk3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sk3Var.g();
                return;
            case 16:
                cw9 cw9Var = (cw9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cw9Var.F = floatValue5;
                bw9 bw9Var = cw9Var.a;
                bw9Var.setScaleX(1.0f - floatValue5);
                bw9Var.setScaleY(1.0f - cw9Var.F);
                cw9Var.invalidate();
                return;
            case 17:
                ((ty9) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 18:
                a2a a2aVar = (a2a) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a2aVar.r = floatValue6;
                a2aVar.E.setScaleX(am.U1(0.8f, 1.0f, floatValue6));
                a2aVar.E.setScaleY(am.U1(0.8f, 1.0f, a2aVar.r));
                a2aVar.E.setAlpha(a2aVar.r);
                a2aVar.s.invalidate();
                a2aVar.w.invalidate();
                return;
            case 19:
                l2a l2aVar = (l2a) obj;
                l2aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l2aVar.j();
                return;
            case 20:
                ((l2a) ((zj8) obj).b).invalidate();
                return;
            case 21:
                ((q2a) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 22:
                d4a d4aVar = (d4a) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d4aVar.G = floatValue7;
                d4aVar.setShown(floatValue7);
                d4aVar.b(false);
                return;
            case 23:
                SecretMediaViewer secretMediaViewer = ((p5a) obj).d;
                secretMediaViewer.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.Z.invalidate();
                return;
            case 24:
                SecretMediaViewer secretMediaViewer2 = ((p5a) obj).d;
                secretMediaViewer2.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.Z.invalidate();
                return;
            case 25:
                ((SecretMediaViewer) ((zj8) obj).b).Z.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 26:
                z5a z5aVar = (z5a) obj;
                z5aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (z5aVar.T) {
                    z5aVar.O.invalidate();
                    return;
                }
                return;
            case 27:
                ((u7a) obj).e.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 28:
                v7a v7aVar = (v7a) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v7aVar.r = floatValue8;
                View view2 = v7aVar.e;
                if (view2 != null) {
                    view2.setAlpha(floatValue8);
                    return;
                }
                ml3 ml3Var = v7aVar.d;
                if (ml3Var != null) {
                    ml3Var.invalidate();
                    return;
                }
                return;
            default:
                a9a a9aVar = (a9a) obj;
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a9aVar.M = floatValue9;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = a9aVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue9);
                xwb xwbVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(r63.g.getInterpolation(a9aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i2 = 0; i2 < itemsCount; i2++) {
                    float s = am.s(a9aVar.M, i2, itemsCount, 4.0f);
                    xwbVar.getChildAt(i2).setTranslationY((1.0f - s) * am.M(-12.0f));
                    xwbVar.getChildAt(i2).setAlpha(s);
                }
                return;
        }
    }
}
