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
                c8Var.setTextColor(lq2.f(floatValue, -1, -9194260));
                c8Var.setIconColor(lq2.f(floatValue, -1, -9194260));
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
                        float s = cm.s(floatValue2, f, itemsCount, 4.0f);
                        childAt.setTranslationY((1.0f - s) * cm.M(-6.0f));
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
                    float z = (int) nk4.z(1.0f, floatValue3, kbVar.q, kbVar.p * floatValue3);
                    if (!(kbVar instanceof qb2)) {
                        kbVar.a.setTranslationY(z);
                    }
                    kbVar.e(-z, floatValue3, kbVar.s);
                    return;
                }
                return;
            case 5:
                Float f3 = (Float) valueAnimator.getAnimatedValue();
                f3.getClass();
                ((yvc) obj).a(f3);
                return;
            case 6:
                jo joVar = (jo) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                joVar.q = floatValue4;
                i83 i83Var = joVar.x;
                if (i83Var != null) {
                    floatValue4 = i83Var.getInterpolation(floatValue4);
                }
                joVar.r = floatValue4;
                joVar.invalidateSelf();
                Runnable runnable = joVar.c0;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 7:
                ((os) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 8:
                bx bxVar = (bx) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bxVar.d.setTextColor(lq2.f(floatValue5, -16777216, -1));
                bxVar.e.setTextColor(lq2.f(floatValue5, -16777216, -1));
                bxVar.f.setTextColor(lq2.f(floatValue5, -16777216, -1));
                return;
            case 9:
                az azVar = (az) obj;
                azVar.a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                azVar.invalidate();
                return;
            case 10:
                ((jz) obj).invalidate();
                return;
            case 11:
                z30 z30Var = (z30) obj;
                z30Var.B1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                z30Var.E1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 12:
                md0 md0Var = (md0) obj;
                float V1 = cm.V1(valueAnimator.getAnimatedFraction(), md0Var.n);
                int i2 = (int) (255.0f * V1);
                md0Var.f.setAlpha(i2);
                md0Var.h.setAlpha(i2);
                md0Var.r.setAlpha((int) (66.0f * V1));
                md0Var.s.setAlpha((int) (85.0f * V1));
                md0Var.w.setAlpha(i2);
                md0Var.K = V1;
                md0Var.invalidate();
                return;
            case 13:
                ce0 ce0Var = (ce0) obj;
                ce0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ce0Var.d();
                return;
            case 14:
                yi0 yi0Var = (yi0) obj;
                yi0Var.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yi0Var.invalidateSelf();
                return;
            case 15:
                xn0 xn0Var = (xn0) obj;
                xn0Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xn0Var.b.invalidate();
                return;
            case 16:
                mo0 mo0Var = (mo0) obj;
                mo0Var.b = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                mo0Var.invalidate();
                return;
            case 17:
                vq0 vq0Var = (vq0) obj;
                vq0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vq0Var.a.run();
                return;
            case 18:
                ht0 ht0Var = (ht0) obj;
                ht0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ht0Var.r.setTranslationY(cm.X1(ht0Var.x, -cm.M(42.0f), 0));
                ht0Var.n.setTranslationY(cm.X1(ht0Var.x, 0, cm.M(42.0f)));
                return;
            case 19:
                ((nt0) obj).u0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 20:
                im imVar = (im) obj;
                ((gd0) imVar.R1).a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                imVar.invalidate();
                return;
            case 21:
                vz0 vz0Var = (vz0) obj;
                vz0Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Iterator it = vz0Var.M.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                vz0Var.invalidate();
                return;
            case 22:
                c01 c01Var = (c01) obj;
                c01Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c01Var.b.invalidate();
                return;
            case 23:
                v61 v61Var = (v61) obj;
                v61Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v61Var.b();
                return;
            case 24:
                pa1 pa1Var = (pa1) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < pa1Var.b.getChildCount()) {
                    int i3 = ma1.H;
                    ((ma1) pa1Var.b.getChildAt(i)).b(floatValue6);
                    i++;
                }
                return;
            case 25:
                ((CameraView) obj).lambda$showTexture$6(valueAnimator);
                return;
            case 26:
                ud1 ud1Var = (ud1) obj;
                ud1Var.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                od1 od1Var = ud1Var.f;
                lz3 editText = od1Var.getEditText();
                int M = cm.M(-26.0f);
                int M2 = cm.M(2.0f);
                editText.setTranslationX(cm.X1(ud1Var.r0, ud1Var.getEditTextLeft() + M, M2));
                FrameLayout frameLayout = ud1Var.s;
                int M3 = cm.M(2.0f);
                frameLayout.setTranslationX(cm.X1(ud1Var.r0, -cm.M(8.0f), M3));
                frameLayout.setTranslationY(cm.X1(ud1Var.r0, -cm.M(8.0f), 0));
                od1Var.getEmojiButton().setAlpha(ud1Var.r0);
                ud1Var.r.setAlpha((float) Math.pow(ud1Var.r0, 16.0d));
                ud1Var.u(ud1Var.r0);
                qd1 qd1Var = ud1Var.Q;
                if (qd1Var != null) {
                    qd1Var.setAlpha((float) Math.pow(ud1Var.r0, 4.0d));
                }
                od1Var.getEditText().invalidate();
                ud1Var.invalidate();
                return;
            case 27:
                an1 an1Var = (an1) obj;
                an1Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                an1Var.g.a.invalidate();
                return;
            case 28:
                ((c83) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                fu1 fu1Var = (fu1) obj;
                fu1Var.setBubbleOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                fu1Var.invalidate();
                return;
        }
    }
}
