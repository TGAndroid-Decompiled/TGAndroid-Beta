package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SecretMediaViewer;
public final class t79 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public t79(Object obj, byte b) {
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
                c89 c89Var = (c89) obj;
                c89Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c89Var.e.setAlpha(floatValue);
                c89Var.h.setAlpha(1.0f - floatValue);
                return;
            case 1:
                w89 w89Var = (w89) obj;
                w89Var.C0 = ((Float) w89Var.z0.getAnimatedValue()).floatValue();
                rt rtVar = w89Var.T;
                if (rtVar != null) {
                    rtVar.invalidate();
                }
                w89Var.invalidate();
                return;
            case 2:
                o63 o63Var = (o63) obj;
                o63Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o63Var.setScaleX(floatValue2);
                o63Var.setScaleY(floatValue2);
                ((w89) o63Var.c).T.invalidate();
                return;
            case 3:
                ((su2) obj).accept((Float) valueAnimator.getAnimatedValue());
                return;
            case 4:
                u89 u89Var = (u89) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u89Var.J = floatValue3;
                t89 t89Var = u89Var.b;
                if (u89Var.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                t89Var.setScaleY(floatValue3 * f);
                float f3 = u89Var.J;
                if (u89Var.x) {
                    f2 = 0.76f;
                }
                t89Var.setScaleX(f3 * f2);
                return;
            case 5:
                of9 of9Var = (of9) obj;
                of9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                of9Var.invalidateSelf();
                return;
            case 6:
                bo9 bo9Var = (bo9) obj;
                bo9Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bo9Var.requestLayout();
                bo9Var.invalidate();
                return;
            case 7:
                to9 to9Var = (to9) obj;
                to9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                to9Var.t.run();
                return;
            case 8:
                jp9 jp9Var = (jp9) obj;
                jp9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = jp9Var.Y;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 9:
                qj3 qj3Var = (qj3) obj;
                qj3Var.getClass();
                qj3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qj3Var.g();
                return;
            case 10:
                gt9 gt9Var = (gt9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gt9Var.F = floatValue4;
                ft9 ft9Var = gt9Var.a;
                ft9Var.setScaleX(1.0f - floatValue4);
                ft9Var.setScaleY(1.0f - gt9Var.F);
                gt9Var.invalidate();
                return;
            case 11:
                ((tv9) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                cz9 cz9Var = (cz9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cz9Var.r = floatValue5;
                cz9Var.E.setScaleX(gl.S1(0.8f, 1.0f, floatValue5));
                cz9Var.E.setScaleY(gl.S1(0.8f, 1.0f, cz9Var.r));
                cz9Var.E.setAlpha(cz9Var.r);
                cz9Var.s.invalidate();
                cz9Var.w.invalidate();
                return;
            case 13:
                nz9 nz9Var = (nz9) obj;
                nz9Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nz9Var.j();
                return;
            case 14:
                ((nz9) ((ug8) obj).b).invalidate();
                return;
            case 15:
                ((sz9) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 16:
                g1a g1aVar = (g1a) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g1aVar.G = floatValue6;
                g1aVar.setShown(floatValue6);
                g1aVar.b(false);
                return;
            case 17:
                SecretMediaViewer secretMediaViewer = ((r2a) obj).d;
                secretMediaViewer.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.Z.invalidate();
                return;
            case 18:
                SecretMediaViewer secretMediaViewer2 = ((r2a) obj).d;
                secretMediaViewer2.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.Z.invalidate();
                return;
            case 19:
                ((SecretMediaViewer) ((ug8) obj).b).Z.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 20:
                b3a b3aVar = (b3a) obj;
                b3aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (b3aVar.T) {
                    b3aVar.O.invalidate();
                    return;
                }
                return;
            case 21:
                ((u4a) obj).e.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 22:
                v4a v4aVar = (v4a) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v4aVar.r = floatValue7;
                View view2 = v4aVar.e;
                if (view2 != null) {
                    view2.setAlpha(floatValue7);
                    return;
                }
                kk3 kk3Var = v4aVar.d;
                if (kk3Var != null) {
                    kk3Var.invalidate();
                    return;
                }
                return;
            case 23:
                a6a a6aVar = (a6a) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a6aVar.M = floatValue8;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = a6aVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue8);
                ntb ntbVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(q53.g.getInterpolation(a6aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = gl.s(a6aVar.M, i, itemsCount, 4.0f);
                    ntbVar.getChildAt(i).setTranslationY((1.0f - s) * gl.M(-12.0f));
                    ntbVar.getChildAt(i).setAlpha(s);
                }
                return;
            case 24:
                ((t7a) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 25:
                j8a j8aVar = (j8a) obj;
                j8aVar.r = ((Float) j8aVar.x.getAnimatedValue()).floatValue();
                j8aVar.invalidate();
                return;
            case 26:
                y8a y8aVar = (y8a) obj;
                y8aVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y8aVar.e.setTranslationY(((-y8aVar.d) + y8aVar.getMeasuredHeight()) - y8aVar.w);
                return;
            case 27:
                wca wcaVar = (wca) obj;
                wcaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wcaVar.invalidate();
                return;
            case 28:
                ((nga) obj).k0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                iia iiaVar = (iia) obj;
                fja fjaVar = iiaVar.b;
                fjaVar.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fjaVar.i1.invalidate();
                iiaVar.invalidate();
                return;
        }
    }
}
