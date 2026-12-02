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
                a8Var.setTextColor(lo2.f(floatValue, -1, -9194260));
                a8Var.setIconColor(lo2.f(floatValue, -1, -9194260));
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
                        float s = ol.s(floatValue2, f, itemsCount, 4.0f);
                        childAt.setTranslationY((1.0f - s) * ol.M(-6.0f));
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
                    float A = (int) jg4.A(1.0f, floatValue3, hbVar.q, hbVar.p * floatValue3);
                    if (!(hbVar instanceof da2)) {
                        hbVar.a.setTranslationY(A);
                    }
                    hbVar.e(-A, floatValue3, hbVar.s);
                    return;
                }
                return;
            case 5:
                tn tnVar = (tn) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tnVar.q = floatValue4;
                j63 j63Var = tnVar.x;
                if (j63Var != null) {
                    floatValue4 = j63Var.getInterpolation(floatValue4);
                }
                tnVar.r = floatValue4;
                tnVar.invalidateSelf();
                Runnable runnable = tnVar.c0;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 6:
                ((zr) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 7:
                ow owVar = (ow) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                owVar.d.setTextColor(lo2.f(floatValue5, -16777216, -1));
                owVar.e.setTextColor(lo2.f(floatValue5, -16777216, -1));
                owVar.f.setTextColor(lo2.f(floatValue5, -16777216, -1));
                return;
            case 8:
                ky kyVar = (ky) obj;
                kyVar.a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                kyVar.invalidate();
                return;
            case 9:
                ((ty) obj).invalidate();
                return;
            case 10:
                f30 f30Var = (f30) obj;
                f30Var.y1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                f30Var.B1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 11:
                ((lc0) obj).o0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                pc0 pc0Var = (pc0) obj;
                float T1 = ol.T1(valueAnimator.getAnimatedFraction(), pc0Var.n);
                int i2 = (int) (255.0f * T1);
                pc0Var.f.setAlpha(i2);
                pc0Var.h.setAlpha(i2);
                pc0Var.r.setAlpha((int) (66.0f * T1));
                pc0Var.s.setAlpha((int) (85.0f * T1));
                pc0Var.w.setAlpha(i2);
                pc0Var.H = T1;
                pc0Var.invalidate();
                return;
            case 13:
                fd0 fd0Var = (fd0) obj;
                fd0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fd0Var.d();
                return;
            case 14:
                ai0 ai0Var = (ai0) obj;
                ai0Var.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ai0Var.invalidateSelf();
                return;
            case 15:
                um0 um0Var = (um0) obj;
                um0Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                um0Var.b.invalidate();
                return;
            case 16:
                jn0 jn0Var = (jn0) obj;
                jn0Var.b = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                jn0Var.invalidate();
                return;
            case 17:
                tp0 tp0Var = (tp0) obj;
                tp0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tp0Var.a.run();
                return;
            case 18:
                hs0 hs0Var = (hs0) obj;
                hs0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hs0Var.r.setTranslationY(ol.V1(hs0Var.x, -ol.M(42.0f), 0));
                hs0Var.n.setTranslationY(ol.V1(hs0Var.x, 0, ol.M(42.0f)));
                return;
            case 19:
                ((os0) obj).n0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 20:
                ul ulVar = (ul) obj;
                ((jc0) ulVar.L1).a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ulVar.invalidate();
                return;
            case 21:
                wy0 wy0Var = (wy0) obj;
                wy0Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Iterator it = wy0Var.J.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                wy0Var.invalidate();
                return;
            case 22:
                dz0 dz0Var = (dz0) obj;
                dz0Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dz0Var.b.invalidate();
                return;
            case 23:
                t51 t51Var = (t51) obj;
                t51Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t51Var.b();
                return;
            case 24:
                j91 j91Var = (j91) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < j91Var.b.getChildCount()) {
                    int i3 = g91.E;
                    ((g91) j91Var.b.getChildAt(i)).b(floatValue6);
                    i++;
                }
                return;
            case 25:
                ((CameraView) obj).lambda$showTexture$6(valueAnimator);
                return;
            case 26:
                pc1 pc1Var = (pc1) obj;
                pc1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jc1 jc1Var = pc1Var.f;
                zv3 editText = jc1Var.getEditText();
                int M = ol.M(-26.0f);
                int M2 = ol.M(2.0f);
                editText.setTranslationX(ol.V1(pc1Var.o0, pc1Var.getEditTextLeft() + M, M2));
                FrameLayout frameLayout = pc1Var.s;
                int M3 = ol.M(2.0f);
                frameLayout.setTranslationX(ol.V1(pc1Var.o0, -ol.M(8.0f), M3));
                frameLayout.setTranslationY(ol.V1(pc1Var.o0, -ol.M(8.0f), 0));
                jc1Var.getEmojiButton().setAlpha(pc1Var.o0);
                pc1Var.r.setAlpha((float) Math.pow(pc1Var.o0, 16.0d));
                pc1Var.u(pc1Var.o0);
                lc1 lc1Var = pc1Var.N;
                if (lc1Var != null) {
                    lc1Var.setAlpha((float) Math.pow(pc1Var.o0, 4.0d));
                }
                jc1Var.getEditText().invalidate();
                pc1Var.invalidate();
                return;
            case 27:
                hj1 hj1Var = (hj1) obj;
                hj1Var.b.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                hj1Var.b.invalidateSelf();
                return;
            case 28:
                tl1 tl1Var = (tl1) obj;
                tl1Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tl1Var.g.a.invalidate();
                return;
            default:
                ((d63) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
