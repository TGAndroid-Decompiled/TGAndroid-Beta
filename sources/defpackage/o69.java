package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SecretMediaViewer;
public final class o69 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public o69(Object obj, byte b) {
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
                p63 p63Var = (p63) obj;
                p63Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p63Var.setScaleX(floatValue);
                p63Var.setScaleY(floatValue);
                ((x69) p63Var.c).T.invalidate();
                return;
            case 1:
                ((uu2) obj).accept((Float) valueAnimator.getAnimatedValue());
                return;
            case 2:
                v69 v69Var = (v69) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v69Var.J = floatValue2;
                u69 u69Var = v69Var.b;
                if (v69Var.x) {
                    f = 0.76f;
                } else {
                    f = 1.0f;
                }
                u69Var.setScaleY(floatValue2 * f);
                float f3 = v69Var.J;
                if (v69Var.x) {
                    f2 = 0.76f;
                }
                u69Var.setScaleX(f3 * f2);
                return;
            case 3:
                qd9 qd9Var = (qd9) obj;
                qd9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qd9Var.invalidateSelf();
                return;
            case 4:
                em9 em9Var = (em9) obj;
                em9Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                em9Var.requestLayout();
                em9Var.invalidate();
                return;
            case 5:
                wm9 wm9Var = (wm9) obj;
                wm9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wm9Var.t.run();
                return;
            case 6:
                mn9 mn9Var = (mn9) obj;
                mn9Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = mn9Var.W;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 7:
                sj3 sj3Var = (sj3) obj;
                sj3Var.getClass();
                sj3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sj3Var.g();
                return;
            case 8:
                ir9 ir9Var = (ir9) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ir9Var.F = floatValue3;
                hr9 hr9Var = ir9Var.a;
                hr9Var.setScaleX(1.0f - floatValue3);
                hr9Var.setScaleY(1.0f - ir9Var.F);
                ir9Var.invalidate();
                return;
            case 9:
                ((vt9) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 10:
                ex9 ex9Var = (ex9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ex9Var.r = floatValue4;
                ex9Var.E.setScaleX(hm.R1(0.8f, 1.0f, floatValue4));
                ex9Var.E.setScaleY(hm.R1(0.8f, 1.0f, ex9Var.r));
                ex9Var.E.setAlpha(ex9Var.r);
                ex9Var.s.invalidate();
                ex9Var.w.invalidate();
                return;
            case 11:
                px9 px9Var = (px9) obj;
                px9Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                px9Var.j();
                return;
            case 12:
                ((px9) ((ve8) obj).b).invalidate();
                return;
            case 13:
                ((ux9) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 14:
                iz9 iz9Var = (iz9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iz9Var.G = floatValue5;
                iz9Var.setShown(floatValue5);
                iz9Var.b(false);
                return;
            case 15:
                SecretMediaViewer secretMediaViewer = ((t0a) obj).d;
                secretMediaViewer.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.Z.invalidate();
                return;
            case 16:
                SecretMediaViewer secretMediaViewer2 = ((t0a) obj).d;
                secretMediaViewer2.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.Z.invalidate();
                return;
            case 17:
                ((SecretMediaViewer) ((ve8) obj).b).Z.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 18:
                d1a d1aVar = (d1a) obj;
                d1aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (d1aVar.T) {
                    d1aVar.O.invalidate();
                    return;
                }
                return;
            case 19:
                ((w2a) obj).e.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 20:
                x2a x2aVar = (x2a) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x2aVar.r = floatValue6;
                View view2 = x2aVar.e;
                if (view2 != null) {
                    view2.setAlpha(floatValue6);
                    return;
                }
                mk3 mk3Var = x2aVar.d;
                if (mk3Var != null) {
                    mk3Var.invalidate();
                    return;
                }
                return;
            case 21:
                c4a c4aVar = (c4a) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c4aVar.M = floatValue7;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = c4aVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue7);
                qrb qrbVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(r53.g.getInterpolation(c4aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = hm.s(c4aVar.M, i, itemsCount, 4.0f);
                    qrbVar.getChildAt(i).setTranslationY((1.0f - s) * hm.L(-12.0f));
                    qrbVar.getChildAt(i).setAlpha(s);
                }
                return;
            case 22:
                ((t5a) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 23:
                j6a j6aVar = (j6a) obj;
                j6aVar.r = ((Float) j6aVar.x.getAnimatedValue()).floatValue();
                j6aVar.invalidate();
                return;
            case 24:
                y6a y6aVar = (y6a) obj;
                y6aVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y6aVar.e.setTranslationY(((-y6aVar.d) + y6aVar.getMeasuredHeight()) - y6aVar.w);
                return;
            case 25:
                vaa vaaVar = (vaa) obj;
                vaaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vaaVar.invalidate();
                return;
            case 26:
                ((mea) obj).l0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 27:
                hga hgaVar = (hga) obj;
                dha dhaVar = hgaVar.b;
                dhaVar.p2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dhaVar.m1.invalidate();
                hgaVar.invalidate();
                return;
            case 28:
                ((gv3) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                zla zlaVar = (zla) obj;
                zlaVar.T0(zlaVar.getTabProgress());
                return;
        }
    }
}
