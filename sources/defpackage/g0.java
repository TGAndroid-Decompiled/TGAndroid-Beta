package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class g0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public g0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        float f2;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                i0 i0Var = (i0) obj;
                i0Var.getClass();
                i0Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i0Var.requestLayout();
                return;
            case 1:
                y7 y7Var = (y7) obj;
                y7Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y7Var.invalidate();
                return;
            case 2:
                c8 c8Var = (c8) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c8Var.setTextColor(qo2.f(floatValue, -1, -9194260));
                c8Var.setIconColor(qo2.f(floatValue, -1, -9194260));
                return;
            case 3:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < itemsCount) {
                    View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i);
                    if (!(childAt instanceof l8)) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.w) {
                            f = (itemsCount - 1) - i;
                        } else {
                            f = i;
                        }
                        float s = ul.s(floatValue2, f, itemsCount, 4.0f);
                        childAt.setTranslationY((1.0f - s) * ul.M(-6.0f));
                        if (childAt.isEnabled()) {
                            f2 = 1.0f;
                        } else {
                            f2 = 0.5f;
                        }
                        childAt.setAlpha(s * f2);
                    }
                    i++;
                }
                return;
            case 4:
                jb jbVar = (jb) obj;
                if (!jbVar.e) {
                    float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    if (jbVar.r) {
                        floatValue3 = 1.0f - floatValue3;
                    }
                    float A = (int) xg4.A(1.0f, floatValue3, jbVar.q, jbVar.p * floatValue3);
                    if (!(jbVar instanceof ia2)) {
                        jbVar.a.setTranslationY(A);
                    }
                    jbVar.e(-A, floatValue3, jbVar.s);
                    return;
                }
                return;
            case 5:
                zn znVar = (zn) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                znVar.q = floatValue4;
                n63 n63Var = znVar.x;
                if (n63Var != null) {
                    floatValue4 = n63Var.getInterpolation(floatValue4);
                }
                znVar.r = floatValue4;
                znVar.invalidateSelf();
                Runnable runnable = znVar.c0;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 6:
                ((fs) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 7:
                uw uwVar = (uw) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uwVar.d.setTextColor(qo2.f(floatValue5, -16777216, -1));
                uwVar.e.setTextColor(qo2.f(floatValue5, -16777216, -1));
                uwVar.f.setTextColor(qo2.f(floatValue5, -16777216, -1));
                return;
            case 8:
                qy qyVar = (qy) obj;
                qyVar.a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                qyVar.invalidate();
                return;
            case 9:
                ((zy) obj).invalidate();
                return;
            case 10:
                l30 l30Var = (l30) obj;
                l30Var.y1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                l30Var.B1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 11:
                ((rc0) obj).o0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                vc0 vc0Var = (vc0) obj;
                float U1 = ul.U1(valueAnimator.getAnimatedFraction(), vc0Var.n);
                int i2 = (int) (255.0f * U1);
                vc0Var.f.setAlpha(i2);
                vc0Var.h.setAlpha(i2);
                vc0Var.r.setAlpha((int) (66.0f * U1));
                vc0Var.s.setAlpha((int) (85.0f * U1));
                vc0Var.w.setAlpha(i2);
                vc0Var.H = U1;
                vc0Var.invalidate();
                return;
            case 13:
                ld0 ld0Var = (ld0) obj;
                ld0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ld0Var.d();
                return;
            case 14:
                gi0 gi0Var = (gi0) obj;
                gi0Var.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gi0Var.invalidateSelf();
                return;
            case 15:
                an0 an0Var = (an0) obj;
                an0Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                an0Var.b.invalidate();
                return;
            case 16:
                pn0 pn0Var = (pn0) obj;
                pn0Var.b = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                pn0Var.invalidate();
                return;
            case 17:
                zp0 zp0Var = (zp0) obj;
                zp0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zp0Var.a.run();
                return;
            case 18:
                ns0 ns0Var = (ns0) obj;
                ns0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ns0Var.r.setTranslationY(ul.W1(ns0Var.x, -ul.M(42.0f), 0));
                ns0Var.n.setTranslationY(ul.W1(ns0Var.x, 0, ul.M(42.0f)));
                return;
            case 19:
                ((us0) obj).n0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 20:
                am amVar = (am) obj;
                ((pc0) amVar.L1).a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                amVar.invalidate();
                return;
            case 21:
                cz0 cz0Var = (cz0) obj;
                cz0Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Iterator it = cz0Var.J.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                cz0Var.invalidate();
                return;
            case 22:
                jz0 jz0Var = (jz0) obj;
                jz0Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jz0Var.b.invalidate();
                return;
            case 23:
                z51 z51Var = (z51) obj;
                z51Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z51Var.b();
                return;
            case 24:
                p91 p91Var = (p91) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < p91Var.b.getChildCount()) {
                    int i3 = m91.E;
                    ((m91) p91Var.b.getChildAt(i)).b(floatValue6);
                    i++;
                }
                return;
            case 25:
                ((CameraView) obj).lambda$showTexture$6(valueAnimator);
                return;
            case 26:
                vc1 vc1Var = (vc1) obj;
                vc1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pc1 pc1Var = vc1Var.f;
                fw3 editText = pc1Var.getEditText();
                int M = ul.M(-26.0f);
                int M2 = ul.M(2.0f);
                editText.setTranslationX(ul.W1(vc1Var.o0, vc1Var.getEditTextLeft() + M, M2));
                FrameLayout frameLayout = vc1Var.s;
                int M3 = ul.M(2.0f);
                frameLayout.setTranslationX(ul.W1(vc1Var.o0, -ul.M(8.0f), M3));
                frameLayout.setTranslationY(ul.W1(vc1Var.o0, -ul.M(8.0f), 0));
                pc1Var.getEmojiButton().setAlpha(vc1Var.o0);
                vc1Var.r.setAlpha((float) Math.pow(vc1Var.o0, 16.0d));
                vc1Var.u(vc1Var.o0);
                rc1 rc1Var = vc1Var.N;
                if (rc1Var != null) {
                    rc1Var.setAlpha((float) Math.pow(vc1Var.o0, 4.0d));
                }
                pc1Var.getEditText().invalidate();
                vc1Var.invalidate();
                return;
            case 27:
                nj1 nj1Var = (nj1) obj;
                nj1Var.b.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                nj1Var.b.invalidateSelf();
                return;
            case 28:
                zl1 zl1Var = (zl1) obj;
                zl1Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zl1Var.g.a.invalidate();
                return;
            default:
                ((h63) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
