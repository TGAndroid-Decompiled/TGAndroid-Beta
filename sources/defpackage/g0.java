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
                w7 w7Var = (w7) obj;
                w7Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w7Var.invalidate();
                return;
            case 2:
                a8 a8Var = (a8) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a8Var.setTextColor(co2.f(floatValue, -1, -9194260));
                a8Var.setIconColor(co2.f(floatValue, -1, -9194260));
                return;
            case 3:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < itemsCount) {
                    View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i);
                    if (!(childAt instanceof j8)) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.w) {
                            f = (itemsCount - 1) - i;
                        } else {
                            f = i;
                        }
                        float s = hm.s(floatValue2, f, itemsCount, 4.0f);
                        childAt.setTranslationY((1.0f - s) * hm.L(-6.0f));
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
                hb hbVar = (hb) obj;
                if (!hbVar.e) {
                    float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    if (hbVar.r) {
                        floatValue3 = 1.0f - floatValue3;
                    }
                    float A = (int) te4.A(1.0f, floatValue3, hbVar.q, hbVar.p * floatValue3);
                    if (!(hbVar instanceof s92)) {
                        hbVar.a.setTranslationY(A);
                    }
                    hbVar.e(-A, floatValue3, hbVar.s);
                    return;
                }
                return;
            case 5:
                jc jcVar = (jc) obj;
                jcVar.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jcVar.a();
                jcVar.requestLayout();
                return;
            case 6:
                io ioVar = (io) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ioVar.q = floatValue4;
                r53 r53Var = ioVar.x;
                if (r53Var != null) {
                    floatValue4 = r53Var.getInterpolation(floatValue4);
                }
                ioVar.r = floatValue4;
                ioVar.invalidateSelf();
                Runnable runnable = ioVar.c0;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 7:
                ((ns) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 8:
                cx cxVar = (cx) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cxVar.d.setTextColor(co2.f(floatValue5, -16777216, -1));
                cxVar.e.setTextColor(co2.f(floatValue5, -16777216, -1));
                cxVar.f.setTextColor(co2.f(floatValue5, -16777216, -1));
                return;
            case 9:
                yy yyVar = (yy) obj;
                yyVar.a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                yyVar.invalidate();
                return;
            case 10:
                i30 i30Var = (i30) obj;
                i30Var.C1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                i30Var.F1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 11:
                ((oc0) obj).o0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                sc0 sc0Var = (sc0) obj;
                float S1 = hm.S1(valueAnimator.getAnimatedFraction(), sc0Var.n);
                int i2 = (int) (255.0f * S1);
                sc0Var.f.setAlpha(i2);
                sc0Var.h.setAlpha(i2);
                sc0Var.r.setAlpha((int) (66.0f * S1));
                sc0Var.s.setAlpha((int) (85.0f * S1));
                sc0Var.w.setAlpha(i2);
                sc0Var.H = S1;
                sc0Var.invalidate();
                return;
            case 13:
                id0 id0Var = (id0) obj;
                id0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                id0Var.d();
                return;
            case 14:
                di0 di0Var = (di0) obj;
                di0Var.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                di0Var.invalidateSelf();
                return;
            case 15:
                xm0 xm0Var = (xm0) obj;
                xm0Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xm0Var.b.invalidate();
                return;
            case 16:
                mn0 mn0Var = (mn0) obj;
                mn0Var.b = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                mn0Var.invalidate();
                return;
            case 17:
                wp0 wp0Var = (wp0) obj;
                wp0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wp0Var.a.run();
                return;
            case 18:
                ks0 ks0Var = (ks0) obj;
                ks0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ks0Var.r.setTranslationY(hm.U1(ks0Var.x, -hm.L(42.0f), 0));
                ks0Var.n.setTranslationY(hm.U1(ks0Var.x, 0, hm.L(42.0f)));
                return;
            case 19:
                ((rs0) obj).n0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 20:
                nm nmVar = (nm) obj;
                ((mc0) nmVar.L1).a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                nmVar.invalidate();
                return;
            case 21:
                yy0 yy0Var = (yy0) obj;
                yy0Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Iterator it = yy0Var.J.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                yy0Var.invalidate();
                return;
            case 22:
                fz0 fz0Var = (fz0) obj;
                fz0Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fz0Var.b.invalidate();
                return;
            case 23:
                v51 v51Var = (v51) obj;
                v51Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v51Var.b();
                return;
            case 24:
                m91 m91Var = (m91) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < m91Var.b.getChildCount()) {
                    int i3 = j91.E;
                    ((j91) m91Var.b.getChildAt(i)).b(floatValue6);
                    i++;
                }
                return;
            case 25:
                ((CameraView) obj).lambda$showTexture$6(valueAnimator);
                return;
            case 26:
                rc1 rc1Var = (rc1) obj;
                rc1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lc1 lc1Var = rc1Var.f;
                gv3 editText = lc1Var.getEditText();
                int L = hm.L(-26.0f);
                int L2 = hm.L(2.0f);
                editText.setTranslationX(hm.U1(rc1Var.o0, rc1Var.getEditTextLeft() + L, L2));
                FrameLayout frameLayout = rc1Var.s;
                int L3 = hm.L(2.0f);
                frameLayout.setTranslationX(hm.U1(rc1Var.o0, -hm.L(8.0f), L3));
                frameLayout.setTranslationY(hm.U1(rc1Var.o0, -hm.L(8.0f), 0));
                lc1Var.getEmojiButton().setAlpha(rc1Var.o0);
                rc1Var.r.setAlpha((float) Math.pow(rc1Var.o0, 16.0d));
                rc1Var.u(rc1Var.o0);
                nc1 nc1Var = rc1Var.N;
                if (nc1Var != null) {
                    nc1Var.setAlpha((float) Math.pow(rc1Var.o0, 4.0d));
                }
                lc1Var.getEditText().invalidate();
                rc1Var.invalidate();
                return;
            case 27:
                gj1 gj1Var = (gj1) obj;
                gj1Var.b.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                gj1Var.b.invalidateSelf();
                return;
            case 28:
                sl1 sl1Var = (sl1) obj;
                sl1Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sl1Var.g.a.invalidate();
                return;
            default:
                ((l53) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
