package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SecretMediaViewer;
public final class p89 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public p89(Object obj, byte b) {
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
                y89 y89Var = (y89) obj;
                y89Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y89Var.e.setAlpha(floatValue);
                y89Var.h.setAlpha(1.0f - floatValue);
                return;
            case 1:
                s99 s99Var = (s99) obj;
                s99Var.C0 = ((Float) s99Var.z0.getAnimatedValue()).floatValue();
                fu fuVar = s99Var.T;
                if (fuVar != null) {
                    fuVar.invalidate();
                }
                s99Var.invalidate();
                return;
            case 2:
                i73 i73Var = (i73) obj;
                i73Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i73Var.setScaleX(floatValue2);
                i73Var.setScaleY(floatValue2);
                ((s99) i73Var.c).T.invalidate();
                return;
            case 3:
                ((mv2) obj).accept((Float) valueAnimator.getAnimatedValue());
                return;
            case 4:
                q99 q99Var = (q99) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q99Var.J = floatValue3;
                p99 p99Var = q99Var.b;
                if (q99Var.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                p99Var.setScaleY(floatValue3 * f);
                float f3 = q99Var.J;
                if (q99Var.x) {
                    f2 = 0.76f;
                }
                p99Var.setScaleX(f3 * f2);
                return;
            case 5:
                ig9 ig9Var = (ig9) obj;
                ig9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ig9Var.invalidateSelf();
                return;
            case 6:
                uo9 uo9Var = (uo9) obj;
                uo9Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uo9Var.requestLayout();
                uo9Var.invalidate();
                return;
            case 7:
                op9 op9Var = (op9) obj;
                op9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                op9Var.t.run();
                return;
            case 8:
                eq9 eq9Var = (eq9) obj;
                eq9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = eq9Var.Y;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 9:
                kk3 kk3Var = (kk3) obj;
                kk3Var.getClass();
                kk3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kk3Var.g();
                return;
            case 10:
                au9 au9Var = (au9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                au9Var.F = floatValue4;
                zt9 zt9Var = au9Var.a;
                zt9Var.setScaleX(1.0f - floatValue4);
                zt9Var.setScaleY(1.0f - au9Var.F);
                au9Var.invalidate();
                return;
            case 11:
                ((nw9) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                wz9 wz9Var = (wz9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wz9Var.r = floatValue5;
                wz9Var.E.setScaleX(pl.T1(0.8f, 1.0f, floatValue5));
                wz9Var.E.setScaleY(pl.T1(0.8f, 1.0f, wz9Var.r));
                wz9Var.E.setAlpha(wz9Var.r);
                wz9Var.s.invalidate();
                wz9Var.w.invalidate();
                return;
            case 13:
                h0a h0aVar = (h0a) obj;
                h0aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h0aVar.j();
                return;
            case 14:
                ((h0a) ((oh8) obj).b).invalidate();
                return;
            case 15:
                ((m0a) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 16:
                a2a a2aVar = (a2a) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a2aVar.G = floatValue6;
                a2aVar.setShown(floatValue6);
                a2aVar.b(false);
                return;
            case 17:
                SecretMediaViewer secretMediaViewer = ((l3a) obj).d;
                secretMediaViewer.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.Z.invalidate();
                return;
            case 18:
                SecretMediaViewer secretMediaViewer2 = ((l3a) obj).d;
                secretMediaViewer2.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.Z.invalidate();
                return;
            case 19:
                ((SecretMediaViewer) ((oh8) obj).b).Z.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 20:
                v3a v3aVar = (v3a) obj;
                v3aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (v3aVar.T) {
                    v3aVar.O.invalidate();
                    return;
                }
                return;
            case 21:
                ((o5a) obj).e.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 22:
                p5a p5aVar = (p5a) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p5aVar.r = floatValue7;
                View view2 = p5aVar.e;
                if (view2 != null) {
                    view2.setAlpha(floatValue7);
                    return;
                }
                el3 el3Var = p5aVar.d;
                if (el3Var != null) {
                    el3Var.invalidate();
                    return;
                }
                return;
            case 23:
                u6a u6aVar = (u6a) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u6aVar.M = floatValue8;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = u6aVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue8);
                kub kubVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(k63.g.getInterpolation(u6aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = pl.s(u6aVar.M, i, itemsCount, 4.0f);
                    kubVar.getChildAt(i).setTranslationY((1.0f - s) * pl.M(-12.0f));
                    kubVar.getChildAt(i).setAlpha(s);
                }
                return;
            case 24:
                ((m8a) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 25:
                c9a c9aVar = (c9a) obj;
                c9aVar.r = ((Float) c9aVar.x.getAnimatedValue()).floatValue();
                c9aVar.invalidate();
                return;
            case 26:
                r9a r9aVar = (r9a) obj;
                r9aVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r9aVar.e.setTranslationY(((-r9aVar.d) + r9aVar.getMeasuredHeight()) - r9aVar.w);
                return;
            case 27:
                pda pdaVar = (pda) obj;
                pdaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pdaVar.invalidate();
                return;
            case 28:
                ((gha) obj).l0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                cja cjaVar = (cja) obj;
                zja zjaVar = cjaVar.b;
                zjaVar.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zjaVar.i1.invalidate();
                cjaVar.invalidate();
                return;
        }
    }
}
