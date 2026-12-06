package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SecretMediaViewer;
public final class n49 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public n49(Object obj, byte b) {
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
                q49 q49Var = (q49) obj;
                q49Var.E = ul.U1(valueAnimator.getAnimatedFraction(), q49Var.F);
                q49Var.h.setTextColor(qo2.f(q49Var.E, svb.x0(null, svb.z6, false), svb.x0(null, svb.q6, false)));
                return;
            case 1:
                m69 m69Var = (m69) obj;
                m69Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m69Var.invalidate();
                return;
            case 2:
                ((u69) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                fa9 fa9Var = (fa9) obj;
                fa9Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fa9Var.invalidate();
                return;
            case 4:
                pa9 pa9Var = (pa9) obj;
                pa9Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pa9Var.e.setAlpha(floatValue);
                pa9Var.h.setAlpha(1.0f - floatValue);
                return;
            case 5:
                ib9 ib9Var = (ib9) obj;
                ib9Var.C0 = ((Float) ib9Var.z0.getAnimatedValue()).floatValue();
                ku kuVar = ib9Var.T;
                if (kuVar != null) {
                    kuVar.invalidate();
                }
                ib9Var.invalidate();
                return;
            case 6:
                l73 l73Var = (l73) obj;
                l73Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l73Var.setScaleX(floatValue2);
                l73Var.setScaleY(floatValue2);
                ((ib9) l73Var.c).T.invalidate();
                return;
            case 7:
                ((pv2) obj).accept((Float) valueAnimator.getAnimatedValue());
                return;
            case 8:
                gb9 gb9Var = (gb9) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gb9Var.J = floatValue3;
                fb9 fb9Var = gb9Var.b;
                if (gb9Var.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                fb9Var.setScaleY(floatValue3 * f);
                float f3 = gb9Var.J;
                if (gb9Var.x) {
                    f2 = 0.76f;
                }
                fb9Var.setScaleX(f3 * f2);
                return;
            case 9:
                yh9 yh9Var = (yh9) obj;
                yh9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yh9Var.invalidateSelf();
                return;
            case 10:
                lq9 lq9Var = (lq9) obj;
                lq9Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lq9Var.requestLayout();
                lq9Var.invalidate();
                return;
            case 11:
                dr9 dr9Var = (dr9) obj;
                dr9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dr9Var.t.run();
                return;
            case 12:
                tr9 tr9Var = (tr9) obj;
                tr9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = tr9Var.Y;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 13:
                pk3 pk3Var = (pk3) obj;
                pk3Var.getClass();
                pk3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pk3Var.g();
                return;
            case 14:
                qv9 qv9Var = (qv9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qv9Var.F = floatValue4;
                pv9 pv9Var = qv9Var.a;
                pv9Var.setScaleX(1.0f - floatValue4);
                pv9Var.setScaleY(1.0f - qv9Var.F);
                qv9Var.invalidate();
                return;
            case 15:
                ((gy9) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 16:
                o1a o1aVar = (o1a) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o1aVar.r = floatValue5;
                o1aVar.E.setScaleX(ul.T1(0.8f, 1.0f, floatValue5));
                o1aVar.E.setScaleY(ul.T1(0.8f, 1.0f, o1aVar.r));
                o1aVar.E.setAlpha(o1aVar.r);
                o1aVar.s.invalidate();
                o1aVar.w.invalidate();
                return;
            case 17:
                z1a z1aVar = (z1a) obj;
                z1aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z1aVar.j();
                return;
            case 18:
                ((z1a) ((dj8) obj).b).invalidate();
                return;
            case 19:
                ((e2a) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 20:
                r3a r3aVar = (r3a) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r3aVar.G = floatValue6;
                r3aVar.setShown(floatValue6);
                r3aVar.b(false);
                return;
            case 21:
                SecretMediaViewer secretMediaViewer = ((d5a) obj).d;
                secretMediaViewer.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.Z.invalidate();
                return;
            case 22:
                SecretMediaViewer secretMediaViewer2 = ((d5a) obj).d;
                secretMediaViewer2.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.Z.invalidate();
                return;
            case 23:
                ((SecretMediaViewer) ((dj8) obj).b).Z.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 24:
                n5a n5aVar = (n5a) obj;
                n5aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (n5aVar.T) {
                    n5aVar.O.invalidate();
                    return;
                }
                return;
            case 25:
                ((h7a) obj).e.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 26:
                i7a i7aVar = (i7a) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i7aVar.r = floatValue7;
                View view2 = i7aVar.e;
                if (view2 != null) {
                    view2.setAlpha(floatValue7);
                    return;
                }
                jl3 jl3Var = i7aVar.d;
                if (jl3Var != null) {
                    jl3Var.invalidate();
                    return;
                }
                return;
            case 27:
                n8a n8aVar = (n8a) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n8aVar.M = floatValue8;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = n8aVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue8);
                gwb gwbVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(n63.g.getInterpolation(n8aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = ul.s(n8aVar.M, i, itemsCount, 4.0f);
                    gwbVar.getChildAt(i).setTranslationY((1.0f - s) * ul.M(-12.0f));
                    gwbVar.getChildAt(i).setAlpha(s);
                }
                return;
            case 28:
                ((eaa) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                uaa uaaVar = (uaa) obj;
                uaaVar.r = ((Float) uaaVar.x.getAnimatedValue()).floatValue();
                uaaVar.invalidate();
                return;
        }
    }
}
