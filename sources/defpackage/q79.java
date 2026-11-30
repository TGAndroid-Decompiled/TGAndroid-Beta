package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SecretMediaViewer;
public final class q79 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public q79(Object obj, byte b) {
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
                u79 u79Var = (u79) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u79Var.J = floatValue;
                t79 t79Var = u79Var.b;
                if (u79Var.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                t79Var.setScaleY(floatValue * f);
                float f3 = u79Var.J;
                if (u79Var.x) {
                    f2 = 0.76f;
                }
                t79Var.setScaleX(f3 * f2);
                return;
            case 1:
                ne9 ne9Var = (ne9) obj;
                ne9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ne9Var.invalidateSelf();
                return;
            case 2:
                bn9 bn9Var = (bn9) obj;
                bn9Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bn9Var.requestLayout();
                bn9Var.invalidate();
                return;
            case 3:
                tn9 tn9Var = (tn9) obj;
                tn9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tn9Var.t.run();
                return;
            case 4:
                jo9 jo9Var = (jo9) obj;
                jo9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = jo9Var.Y;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 5:
                xi3 xi3Var = (xi3) obj;
                xi3Var.getClass();
                xi3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xi3Var.g();
                return;
            case 6:
                hs9 hs9Var = (hs9) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hs9Var.F = floatValue2;
                fs9 fs9Var = hs9Var.a;
                fs9Var.setScaleX(1.0f - floatValue2);
                fs9Var.setScaleY(1.0f - hs9Var.F);
                hs9Var.invalidate();
                return;
            case 7:
                ((uu9) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 8:
                dy9 dy9Var = (dy9) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dy9Var.r = floatValue3;
                dy9Var.E.setScaleX(hl.S1(0.8f, 1.0f, floatValue3));
                dy9Var.E.setScaleY(hl.S1(0.8f, 1.0f, dy9Var.r));
                dy9Var.E.setAlpha(dy9Var.r);
                dy9Var.s.invalidate();
                dy9Var.w.invalidate();
                return;
            case 9:
                oy9 oy9Var = (oy9) obj;
                oy9Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oy9Var.j();
                return;
            case 10:
                ((oy9) ((tf8) obj).b).invalidate();
                return;
            case 11:
                ((ty9) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                g0a g0aVar = (g0a) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g0aVar.G = floatValue4;
                g0aVar.setShown(floatValue4);
                g0aVar.b(false);
                return;
            case 13:
                SecretMediaViewer secretMediaViewer = ((s1a) obj).d;
                secretMediaViewer.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.Z.invalidate();
                return;
            case 14:
                SecretMediaViewer secretMediaViewer2 = ((s1a) obj).d;
                secretMediaViewer2.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.Z.invalidate();
                return;
            case 15:
                ((SecretMediaViewer) ((tf8) obj).b).Z.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 16:
                c2a c2aVar = (c2a) obj;
                c2aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (c2aVar.T) {
                    c2aVar.O.invalidate();
                    return;
                }
                return;
            case 17:
                ((v3a) obj).e.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 18:
                w3a w3aVar = (w3a) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w3aVar.r = floatValue5;
                View view2 = w3aVar.e;
                if (view2 != null) {
                    view2.setAlpha(floatValue5);
                    return;
                }
                rj3 rj3Var = w3aVar.d;
                if (rj3Var != null) {
                    rj3Var.invalidate();
                    return;
                }
                return;
            case 19:
                b5a b5aVar = (b5a) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b5aVar.M = floatValue6;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = b5aVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue6);
                lsb lsbVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(v43.g.getInterpolation(b5aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = hl.s(b5aVar.M, i, itemsCount, 4.0f);
                    lsbVar.getChildAt(i).setTranslationY((1.0f - s) * hl.M(-12.0f));
                    lsbVar.getChildAt(i).setAlpha(s);
                }
                return;
            case 20:
                ((t6a) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 21:
                j7a j7aVar = (j7a) obj;
                j7aVar.r = ((Float) j7aVar.x.getAnimatedValue()).floatValue();
                j7aVar.invalidate();
                return;
            case 22:
                y7a y7aVar = (y7a) obj;
                y7aVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y7aVar.e.setTranslationY(((-y7aVar.d) + y7aVar.getMeasuredHeight()) - y7aVar.w);
                return;
            case 23:
                vba vbaVar = (vba) obj;
                vbaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vbaVar.invalidate();
                return;
            case 24:
                ((mfa) obj).k0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 25:
                hha hhaVar = (hha) obj;
                dia diaVar = hhaVar.b;
                diaVar.p2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                diaVar.m1.invalidate();
                hhaVar.invalidate();
                return;
            case 26:
                ((lu3) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 27:
                yma ymaVar = (yma) obj;
                ymaVar.T0(ymaVar.getTabProgress());
                return;
            case 28:
                ((tla) obj).h.invalidate();
                return;
            default:
                cna cnaVar = (cna) obj;
                cnaVar.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cnaVar.invalidate();
                return;
        }
    }
}
