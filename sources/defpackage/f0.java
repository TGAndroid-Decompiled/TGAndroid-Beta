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
                c8Var.setTextColor(gr2.f(floatValue, -1, -9194260));
                c8Var.setIconColor(gr2.f(floatValue, -1, -9194260));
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
                        float s = an.s(floatValue2, f, itemsCount, 4.0f);
                        childAt.setTranslationY((1.0f - s) * an.M(-6.0f));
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
                    float z = (int) kl4.z(1.0f, floatValue3, kbVar.q, kbVar.p * floatValue3);
                    if (!(kbVar instanceof jc2)) {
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
                ((qhe) obj).a(f3);
                return;
            case 7:
                hp hpVar = (hp) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hpVar.q = floatValue4;
                d93 d93Var = hpVar.x;
                if (d93Var != null) {
                    floatValue4 = d93Var.getInterpolation(floatValue4);
                }
                hpVar.r = floatValue4;
                hpVar.invalidateSelf();
                Runnable runnable = hpVar.c0;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 8:
                ((nt) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 9:
                zx zxVar = (zx) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zxVar.d.setTextColor(gr2.f(floatValue5, -16777216, -1));
                zxVar.e.setTextColor(gr2.f(floatValue5, -16777216, -1));
                zxVar.f.setTextColor(gr2.f(floatValue5, -16777216, -1));
                return;
            case 10:
                zz zzVar = (zz) obj;
                zzVar.a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                zzVar.invalidate();
                return;
            case 11:
                ((j00) obj).invalidate();
                return;
            case 12:
                y40 y40Var = (y40) obj;
                y40Var.B1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                y40Var.E1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 13:
                ke0 ke0Var = (ke0) obj;
                float W1 = an.W1(valueAnimator.getAnimatedFraction(), ke0Var.n);
                int i2 = (int) (255.0f * W1);
                ke0Var.f.setAlpha(i2);
                ke0Var.h.setAlpha(i2);
                ke0Var.r.setAlpha((int) (66.0f * W1));
                ke0Var.s.setAlpha((int) (85.0f * W1));
                ke0Var.w.setAlpha(i2);
                ke0Var.K = W1;
                ke0Var.invalidate();
                return;
            case 14:
                af0 af0Var = (af0) obj;
                af0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                af0Var.d();
                return;
            case 15:
                vj0 vj0Var = (vj0) obj;
                vj0Var.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vj0Var.invalidateSelf();
                return;
            case 16:
                to0 to0Var = (to0) obj;
                to0Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                to0Var.b.invalidate();
                return;
            case 17:
                ip0 ip0Var = (ip0) obj;
                ip0Var.b = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ip0Var.invalidate();
                return;
            case 18:
                qr0 qr0Var = (qr0) obj;
                qr0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qr0Var.a.run();
                return;
            case 19:
                cu0 cu0Var = (cu0) obj;
                cu0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cu0Var.r.setTranslationY(an.Y1(cu0Var.x, -an.M(42.0f), 0));
                cu0Var.n.setTranslationY(an.Y1(cu0Var.x, 0, an.M(42.0f)));
                return;
            case 20:
                ((iu0) obj).v0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 21:
                gn gnVar = (gn) obj;
                ((ee0) gnVar.R1).a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                gnVar.invalidate();
                return;
            case 22:
                p01 p01Var = (p01) obj;
                p01Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Iterator it = p01Var.M.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                p01Var.invalidate();
                return;
            case 23:
                w01 w01Var = (w01) obj;
                w01Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w01Var.b.invalidate();
                return;
            case 24:
                p71 p71Var = (p71) obj;
                p71Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p71Var.b();
                return;
            case 25:
                ib1 ib1Var = (ib1) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < ib1Var.b.getChildCount()) {
                    int i3 = fb1.H;
                    ((fb1) ib1Var.b.getChildAt(i)).b(floatValue6);
                    i++;
                }
                return;
            case 26:
                ((CameraView) obj).lambda$showTexture$6(valueAnimator);
                return;
            case 27:
                ne1 ne1Var = (ne1) obj;
                ne1Var.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                he1 he1Var = ne1Var.f;
                o04 editText = he1Var.getEditText();
                int M = an.M(-26.0f);
                int M2 = an.M(2.0f);
                editText.setTranslationX(an.Y1(ne1Var.r0, ne1Var.getEditTextLeft() + M, M2));
                FrameLayout frameLayout = ne1Var.s;
                int M3 = an.M(2.0f);
                frameLayout.setTranslationX(an.Y1(ne1Var.r0, -an.M(8.0f), M3));
                frameLayout.setTranslationY(an.Y1(ne1Var.r0, -an.M(8.0f), 0));
                he1Var.getEmojiButton().setAlpha(ne1Var.r0);
                ne1Var.r.setAlpha((float) Math.pow(ne1Var.r0, 16.0d));
                ne1Var.u(ne1Var.r0);
                je1 je1Var = ne1Var.Q;
                if (je1Var != null) {
                    je1Var.setAlpha((float) Math.pow(ne1Var.r0, 4.0d));
                }
                he1Var.getEditText().invalidate();
                ne1Var.invalidate();
                return;
            case 28:
                sn1 sn1Var = (sn1) obj;
                sn1Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sn1Var.g.a.invalidate();
                return;
            default:
                ((x83) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
