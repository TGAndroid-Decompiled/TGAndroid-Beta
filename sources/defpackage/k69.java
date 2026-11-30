package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SecretMediaViewer;
public final class k69 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public k69(Object obj, byte b) {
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
                o69 o69Var = (o69) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o69Var.J = floatValue;
                n69 n69Var = o69Var.b;
                if (o69Var.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                n69Var.setScaleY(floatValue * f);
                float f3 = o69Var.J;
                if (o69Var.x) {
                    f2 = 0.76f;
                }
                n69Var.setScaleX(f3 * f2);
                return;
            case 1:
                gd9 gd9Var = (gd9) obj;
                gd9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gd9Var.invalidateSelf();
                return;
            case 2:
                ul9 ul9Var = (ul9) obj;
                ul9Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ul9Var.requestLayout();
                ul9Var.invalidate();
                return;
            case 3:
                mm9 mm9Var = (mm9) obj;
                mm9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mm9Var.t.run();
                return;
            case 4:
                cn9 cn9Var = (cn9) obj;
                cn9Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = cn9Var.W;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 5:
                ui3 ui3Var = (ui3) obj;
                ui3Var.getClass();
                ui3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ui3Var.g();
                return;
            case 6:
                ar9 ar9Var = (ar9) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ar9Var.F = floatValue2;
                yq9 yq9Var = ar9Var.a;
                yq9Var.setScaleX(1.0f - floatValue2);
                yq9Var.setScaleY(1.0f - ar9Var.F);
                ar9Var.invalidate();
                return;
            case 7:
                ((nt9) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 8:
                ww9 ww9Var = (ww9) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ww9Var.r = floatValue3;
                ww9Var.E.setScaleX(gl.S1(0.8f, 1.0f, floatValue3));
                ww9Var.E.setScaleY(gl.S1(0.8f, 1.0f, ww9Var.r));
                ww9Var.E.setAlpha(ww9Var.r);
                ww9Var.s.invalidate();
                ww9Var.w.invalidate();
                return;
            case 9:
                hx9 hx9Var = (hx9) obj;
                hx9Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hx9Var.j();
                return;
            case 10:
                ((hx9) ((le8) obj).b).invalidate();
                return;
            case 11:
                ((mx9) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                zy9 zy9Var = (zy9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zy9Var.G = floatValue4;
                zy9Var.setShown(floatValue4);
                zy9Var.b(false);
                return;
            case 13:
                SecretMediaViewer secretMediaViewer = ((l0a) obj).d;
                secretMediaViewer.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.Z.invalidate();
                return;
            case 14:
                SecretMediaViewer secretMediaViewer2 = ((l0a) obj).d;
                secretMediaViewer2.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.Z.invalidate();
                return;
            case 15:
                ((SecretMediaViewer) ((le8) obj).b).Z.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 16:
                v0a v0aVar = (v0a) obj;
                v0aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (v0aVar.T) {
                    v0aVar.O.invalidate();
                    return;
                }
                return;
            case 17:
                ((o2a) obj).e.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 18:
                p2a p2aVar = (p2a) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p2aVar.r = floatValue5;
                View view2 = p2aVar.e;
                if (view2 != null) {
                    view2.setAlpha(floatValue5);
                    return;
                }
                pj3 pj3Var = p2aVar.d;
                if (pj3Var != null) {
                    pj3Var.invalidate();
                    return;
                }
                return;
            case 19:
                u3a u3aVar = (u3a) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u3aVar.M = floatValue6;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = u3aVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue6);
                drb drbVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(t43.g.getInterpolation(u3aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = gl.s(u3aVar.M, i, itemsCount, 4.0f);
                    drbVar.getChildAt(i).setTranslationY((1.0f - s) * gl.M(-12.0f));
                    drbVar.getChildAt(i).setAlpha(s);
                }
                return;
            case 20:
                ((m5a) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 21:
                c6a c6aVar = (c6a) obj;
                c6aVar.r = ((Float) c6aVar.x.getAnimatedValue()).floatValue();
                c6aVar.invalidate();
                return;
            case 22:
                r6a r6aVar = (r6a) obj;
                r6aVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r6aVar.e.setTranslationY(((-r6aVar.d) + r6aVar.getMeasuredHeight()) - r6aVar.w);
                return;
            case 23:
                paa paaVar = (paa) obj;
                paaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                paaVar.invalidate();
                return;
            case 24:
                ((gea) obj).j0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 25:
                bga bgaVar = (bga) obj;
                xga xgaVar = bgaVar.b;
                xgaVar.p2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xgaVar.m1.invalidate();
                bgaVar.invalidate();
                return;
            case 26:
                ((hu3) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 27:
                sla slaVar = (sla) obj;
                slaVar.T0(slaVar.getTabProgress());
                return;
            case 28:
                ((nka) obj).h.invalidate();
                return;
            default:
                vla vlaVar = (vla) obj;
                vlaVar.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vlaVar.invalidate();
                return;
        }
    }
}
