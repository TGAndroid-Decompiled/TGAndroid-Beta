package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class f0 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public f0(Object obj, byte b) {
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
                h0 h0Var = (h0) obj;
                h0Var.getClass();
                h0Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h0Var.requestLayout();
                return;
            case 1:
                y7 y7Var = (y7) obj;
                y7Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y7Var.invalidate();
                return;
            case 2:
                c8 c8Var = (c8) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c8Var.setTextColor(mr2.f(floatValue, -1, -9194260));
                c8Var.setIconColor(mr2.f(floatValue, -1, -9194260));
                return;
            case 3:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < itemsCount) {
                    View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i);
                    if (!(childAt instanceof l8)) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.w) {
                            f = (itemsCount - 1) - i;
                        } else {
                            f = i;
                        }
                        float s = cn.s(floatValue2, f, itemsCount, 4.0f);
                        childAt.setTranslationY((1.0f - s) * cn.M(-6.0f));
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
                    float z = (int) pl4.z(1.0f, floatValue3, kbVar.q, kbVar.p * floatValue3);
                    if (!(kbVar instanceof pc2)) {
                        kbVar.a.setTranslationY(z);
                    }
                    kbVar.e(-z, floatValue3, kbVar.s);
                    return;
                }
                return;
            case 5:
                mc mcVar = (mc) obj;
                mcVar.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mcVar.a();
                mcVar.requestLayout();
                return;
            case 6:
                Float f3 = (Float) valueAnimator.getAnimatedValue();
                f3.getClass();
                ((cxc) obj).a(f3);
                return;
            case 7:
                jp jpVar = (jp) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jpVar.q = floatValue4;
                k93 k93Var = jpVar.x;
                if (k93Var != null) {
                    floatValue4 = k93Var.getInterpolation(floatValue4);
                }
                jpVar.r = floatValue4;
                jpVar.invalidateSelf();
                Runnable runnable = jpVar.c0;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 8:
                ((pt) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 9:
                cy cyVar = (cy) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cyVar.d.setTextColor(mr2.f(floatValue5, -16777216, -1));
                cyVar.e.setTextColor(mr2.f(floatValue5, -16777216, -1));
                cyVar.f.setTextColor(mr2.f(floatValue5, -16777216, -1));
                return;
            case 10:
                b00 b00Var = (b00) obj;
                b00Var.a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                b00Var.invalidate();
                return;
            case 11:
                ((l00) obj).invalidate();
                return;
            case 12:
                a50 a50Var = (a50) obj;
                a50Var.B1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                a50Var.E1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 13:
                me0 me0Var = (me0) obj;
                float W1 = cn.W1(valueAnimator.getAnimatedFraction(), me0Var.n);
                int i2 = (int) (255.0f * W1);
                me0Var.f.setAlpha(i2);
                me0Var.h.setAlpha(i2);
                me0Var.r.setAlpha((int) (66.0f * W1));
                me0Var.s.setAlpha((int) (85.0f * W1));
                me0Var.w.setAlpha(i2);
                me0Var.K = W1;
                me0Var.invalidate();
                return;
            case 14:
                cf0 cf0Var = (cf0) obj;
                cf0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cf0Var.d();
                return;
            case 15:
                yj0 yj0Var = (yj0) obj;
                yj0Var.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yj0Var.invalidateSelf();
                return;
            case 16:
                wo0 wo0Var = (wo0) obj;
                wo0Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wo0Var.b.invalidate();
                return;
            case 17:
                lp0 lp0Var = (lp0) obj;
                lp0Var.b = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                lp0Var.invalidate();
                return;
            case 18:
                ur0 ur0Var = (ur0) obj;
                ur0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ur0Var.a.run();
                return;
            case 19:
                gu0 gu0Var = (gu0) obj;
                gu0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gu0Var.r.setTranslationY(cn.Y1(gu0Var.x, -cn.M(42.0f), 0));
                gu0Var.n.setTranslationY(cn.Y1(gu0Var.x, 0, cn.M(42.0f)));
                return;
            case 20:
                ((mu0) obj).v0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 21:
                in inVar = (in) obj;
                ((ge0) inVar.R1).a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                inVar.invalidate();
                return;
            case 22:
                u01 u01Var = (u01) obj;
                u01Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Iterator it = u01Var.M.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                u01Var.invalidate();
                return;
            case 23:
                b11 b11Var = (b11) obj;
                b11Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b11Var.b.invalidate();
                return;
            case 24:
                t71 t71Var = (t71) obj;
                t71Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t71Var.b();
                return;
            case 25:
                mb1 mb1Var = (mb1) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < mb1Var.b.getChildCount()) {
                    int i3 = jb1.H;
                    ((jb1) mb1Var.b.getChildAt(i)).b(floatValue6);
                    i++;
                }
                return;
            case 26:
                ((CameraView) obj).lambda$showTexture$6(valueAnimator);
                return;
            case 27:
                re1 re1Var = (re1) obj;
                re1Var.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                le1 le1Var = re1Var.f;
                r04 editText = le1Var.getEditText();
                int M = cn.M(-26.0f);
                int M2 = cn.M(2.0f);
                editText.setTranslationX(cn.Y1(re1Var.r0, re1Var.getEditTextLeft() + M, M2));
                FrameLayout frameLayout = re1Var.s;
                int M3 = cn.M(2.0f);
                frameLayout.setTranslationX(cn.Y1(re1Var.r0, -cn.M(8.0f), M3));
                frameLayout.setTranslationY(cn.Y1(re1Var.r0, -cn.M(8.0f), 0));
                le1Var.getEmojiButton().setAlpha(re1Var.r0);
                re1Var.r.setAlpha((float) Math.pow(re1Var.r0, 16.0d));
                re1Var.u(re1Var.r0);
                ne1 ne1Var = re1Var.Q;
                if (ne1Var != null) {
                    ne1Var.setAlpha((float) Math.pow(re1Var.r0, 4.0d));
                }
                le1Var.getEditText().invalidate();
                re1Var.invalidate();
                return;
            case 28:
                wn1 wn1Var = (wn1) obj;
                wn1Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wn1Var.g.a.invalidate();
                return;
            default:
                ((e93) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
