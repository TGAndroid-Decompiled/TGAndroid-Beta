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
                c8Var.setTextColor(vo2.f(floatValue, -1, -9194260));
                c8Var.setIconColor(vo2.f(floatValue, -1, -9194260));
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
                        float s = bm.s(floatValue2, f, itemsCount, 4.0f);
                        childAt.setTranslationY((1.0f - s) * bm.M(-6.0f));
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
                kb kbVar = (kb) obj;
                if (!kbVar.e) {
                    float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    if (kbVar.r) {
                        floatValue3 = 1.0f - floatValue3;
                    }
                    float A = (int) bh4.A(1.0f, floatValue3, kbVar.q, kbVar.p * floatValue3);
                    if (!(kbVar instanceof ma2)) {
                        kbVar.a.setTranslationY(A);
                    }
                    kbVar.e(-A, floatValue3, kbVar.s);
                    return;
                }
                return;
            case 5:
                Float f3 = (Float) valueAnimator.getAnimatedValue();
                f3.getClass();
                ((glc) obj).a(f3);
                return;
            case 6:
                ho hoVar = (ho) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hoVar.q = floatValue4;
                t63 t63Var = hoVar.x;
                if (t63Var != null) {
                    floatValue4 = t63Var.getInterpolation(floatValue4);
                }
                hoVar.r = floatValue4;
                hoVar.invalidateSelf();
                Runnable runnable = hoVar.c0;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 7:
                ((ms) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 8:
                zw zwVar = (zw) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zwVar.d.setTextColor(vo2.f(floatValue5, -16777216, -1));
                zwVar.e.setTextColor(vo2.f(floatValue5, -16777216, -1));
                zwVar.f.setTextColor(vo2.f(floatValue5, -16777216, -1));
                return;
            case 9:
                vy vyVar = (vy) obj;
                vyVar.a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                vyVar.invalidate();
                return;
            case 10:
                ((fz) obj).invalidate();
                return;
            case 11:
                q30 q30Var = (q30) obj;
                q30Var.y1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                q30Var.B1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 12:
                ((wc0) obj).o0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 13:
                ad0 ad0Var = (ad0) obj;
                float V1 = bm.V1(valueAnimator.getAnimatedFraction(), ad0Var.n);
                int i2 = (int) (255.0f * V1);
                ad0Var.f.setAlpha(i2);
                ad0Var.h.setAlpha(i2);
                ad0Var.r.setAlpha((int) (66.0f * V1));
                ad0Var.s.setAlpha((int) (85.0f * V1));
                ad0Var.w.setAlpha(i2);
                ad0Var.H = V1;
                ad0Var.invalidate();
                return;
            case 14:
                qd0 qd0Var = (qd0) obj;
                qd0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qd0Var.d();
                return;
            case 15:
                li0 li0Var = (li0) obj;
                li0Var.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                li0Var.invalidateSelf();
                return;
            case 16:
                fn0 fn0Var = (fn0) obj;
                fn0Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fn0Var.b.invalidate();
                return;
            case 17:
                un0 un0Var = (un0) obj;
                un0Var.b = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                un0Var.invalidate();
                return;
            case 18:
                eq0 eq0Var = (eq0) obj;
                eq0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eq0Var.a.run();
                return;
            case 19:
                ss0 ss0Var = (ss0) obj;
                ss0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ss0Var.r.setTranslationY(bm.X1(ss0Var.x, -bm.M(42.0f), 0));
                ss0Var.n.setTranslationY(bm.X1(ss0Var.x, 0, bm.M(42.0f)));
                return;
            case 20:
                ((zs0) obj).n0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 21:
                hm hmVar = (hm) obj;
                ((uc0) hmVar.L1).a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                hmVar.invalidate();
                return;
            case 22:
                hz0 hz0Var = (hz0) obj;
                hz0Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Iterator it = hz0Var.J.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                hz0Var.invalidate();
                return;
            case 23:
                oz0 oz0Var = (oz0) obj;
                oz0Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oz0Var.b.invalidate();
                return;
            case 24:
                e61 e61Var = (e61) obj;
                e61Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e61Var.b();
                return;
            case 25:
                v91 v91Var = (v91) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < v91Var.b.getChildCount()) {
                    int i3 = s91.E;
                    ((s91) v91Var.b.getChildAt(i)).b(floatValue6);
                    i++;
                }
                return;
            case 26:
                ((CameraView) obj).lambda$showTexture$6(valueAnimator);
                return;
            case 27:
                ad1 ad1Var = (ad1) obj;
                ad1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uc1 uc1Var = ad1Var.f;
                jw3 editText = uc1Var.getEditText();
                int M = bm.M(-26.0f);
                int M2 = bm.M(2.0f);
                editText.setTranslationX(bm.X1(ad1Var.o0, ad1Var.getEditTextLeft() + M, M2));
                FrameLayout frameLayout = ad1Var.s;
                int M3 = bm.M(2.0f);
                frameLayout.setTranslationX(bm.X1(ad1Var.o0, -bm.M(8.0f), M3));
                frameLayout.setTranslationY(bm.X1(ad1Var.o0, -bm.M(8.0f), 0));
                uc1Var.getEmojiButton().setAlpha(ad1Var.o0);
                ad1Var.r.setAlpha((float) Math.pow(ad1Var.o0, 16.0d));
                ad1Var.u(ad1Var.o0);
                wc1 wc1Var = ad1Var.N;
                if (wc1Var != null) {
                    wc1Var.setAlpha((float) Math.pow(ad1Var.o0, 4.0d));
                }
                uc1Var.getEditText().invalidate();
                ad1Var.invalidate();
                return;
            case 28:
                rj1 rj1Var = (rj1) obj;
                rj1Var.b.a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                rj1Var.b.invalidateSelf();
                return;
            default:
                em1 em1Var = (em1) obj;
                em1Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                em1Var.g.a.invalidate();
                return;
        }
    }
}
