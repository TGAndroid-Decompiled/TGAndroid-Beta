package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SecretMediaViewer;
public final class o89 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public o89(Object obj, byte b) {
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
                x89 x89Var = (x89) obj;
                x89Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x89Var.e.setAlpha(floatValue);
                x89Var.h.setAlpha(1.0f - floatValue);
                return;
            case 1:
                q99 q99Var = (q99) obj;
                q99Var.C0 = ((Float) q99Var.z0.getAnimatedValue()).floatValue();
                eu euVar = q99Var.T;
                if (euVar != null) {
                    euVar.invalidate();
                }
                q99Var.invalidate();
                return;
            case 2:
                h73 h73Var = (h73) obj;
                h73Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h73Var.setScaleX(floatValue2);
                h73Var.setScaleY(floatValue2);
                ((q99) h73Var.c).T.invalidate();
                return;
            case 3:
                ((lv2) obj).accept((Float) valueAnimator.getAnimatedValue());
                return;
            case 4:
                o99 o99Var = (o99) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o99Var.J = floatValue3;
                n99 n99Var = o99Var.b;
                if (o99Var.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                n99Var.setScaleY(floatValue3 * f);
                float f3 = o99Var.J;
                if (o99Var.x) {
                    f2 = 0.76f;
                }
                n99Var.setScaleX(f3 * f2);
                return;
            case 5:
                hg9 hg9Var = (hg9) obj;
                hg9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hg9Var.invalidateSelf();
                return;
            case 6:
                uo9 uo9Var = (uo9) obj;
                uo9Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uo9Var.requestLayout();
                uo9Var.invalidate();
                return;
            case 7:
                np9 np9Var = (np9) obj;
                np9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                np9Var.t.run();
                return;
            case 8:
                dq9 dq9Var = (dq9) obj;
                dq9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = dq9Var.Y;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 9:
                jk3 jk3Var = (jk3) obj;
                jk3Var.getClass();
                jk3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jk3Var.g();
                return;
            case 10:
                zt9 zt9Var = (zt9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zt9Var.F = floatValue4;
                yt9 yt9Var = zt9Var.a;
                yt9Var.setScaleX(1.0f - floatValue4);
                yt9Var.setScaleY(1.0f - zt9Var.F);
                zt9Var.invalidate();
                return;
            case 11:
                ((mw9) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                vz9 vz9Var = (vz9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vz9Var.r = floatValue5;
                vz9Var.E.setScaleX(ol.S1(0.8f, 1.0f, floatValue5));
                vz9Var.E.setScaleY(ol.S1(0.8f, 1.0f, vz9Var.r));
                vz9Var.E.setAlpha(vz9Var.r);
                vz9Var.s.invalidate();
                vz9Var.w.invalidate();
                return;
            case 13:
                g0a g0aVar = (g0a) obj;
                g0aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g0aVar.j();
                return;
            case 14:
                ((g0a) ((nh8) obj).b).invalidate();
                return;
            case 15:
                ((l0a) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 16:
                z1a z1aVar = (z1a) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z1aVar.G = floatValue6;
                z1aVar.setShown(floatValue6);
                z1aVar.b(false);
                return;
            case 17:
                SecretMediaViewer secretMediaViewer = ((k3a) obj).d;
                secretMediaViewer.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.Z.invalidate();
                return;
            case 18:
                SecretMediaViewer secretMediaViewer2 = ((k3a) obj).d;
                secretMediaViewer2.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.Z.invalidate();
                return;
            case 19:
                ((SecretMediaViewer) ((nh8) obj).b).Z.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 20:
                u3a u3aVar = (u3a) obj;
                u3aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (u3aVar.T) {
                    u3aVar.O.invalidate();
                    return;
                }
                return;
            case 21:
                ((n5a) obj).e.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 22:
                o5a o5aVar = (o5a) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o5aVar.r = floatValue7;
                View view2 = o5aVar.e;
                if (view2 != null) {
                    view2.setAlpha(floatValue7);
                    return;
                }
                dl3 dl3Var = o5aVar.d;
                if (dl3Var != null) {
                    dl3Var.invalidate();
                    return;
                }
                return;
            case 23:
                t6a t6aVar = (t6a) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t6aVar.M = floatValue8;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = t6aVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue8);
                kub kubVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(j63.g.getInterpolation(t6aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = ol.s(t6aVar.M, i, itemsCount, 4.0f);
                    kubVar.getChildAt(i).setTranslationY((1.0f - s) * ol.M(-12.0f));
                    kubVar.getChildAt(i).setAlpha(s);
                }
                return;
            case 24:
                ((l8a) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 25:
                b9a b9aVar = (b9a) obj;
                b9aVar.r = ((Float) b9aVar.x.getAnimatedValue()).floatValue();
                b9aVar.invalidate();
                return;
            case 26:
                q9a q9aVar = (q9a) obj;
                q9aVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q9aVar.e.setTranslationY(((-q9aVar.d) + q9aVar.getMeasuredHeight()) - q9aVar.w);
                return;
            case 27:
                oda odaVar = (oda) obj;
                odaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                odaVar.invalidate();
                return;
            case 28:
                ((fha) obj).l0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                bja bjaVar = (bja) obj;
                yja yjaVar = bjaVar.b;
                yjaVar.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yjaVar.i1.invalidate();
                bjaVar.invalidate();
                return;
        }
    }
}
