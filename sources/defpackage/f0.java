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
                w7 w7Var = (w7) obj;
                w7Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w7Var.invalidate();
                return;
            case 2:
                a8 a8Var = (a8) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a8Var.setTextColor(ro2.f(floatValue, -1, -9194260));
                a8Var.setIconColor(ro2.f(floatValue, -1, -9194260));
                return;
            case 3:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < itemsCount) {
                    View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i);
                    if (!(childAt instanceof j8)) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.w) {
                            f = (itemsCount - 1) - i;
                        } else {
                            f = i;
                        }
                        float s = nm.s(floatValue2, f, itemsCount, 4.0f);
                        childAt.setTranslationY((1.0f - s) * nm.M(-6.0f));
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
                ib ibVar = (ib) obj;
                if (!ibVar.e) {
                    float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    if (ibVar.r) {
                        floatValue3 = 1.0f - floatValue3;
                    }
                    float z = (int) rh4.z(1.0f, floatValue3, ibVar.q, ibVar.p * floatValue3);
                    if (!(ibVar instanceof ha2)) {
                        ibVar.a.setTranslationY(z);
                    }
                    ibVar.e(-z, floatValue3, ibVar.s);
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
                Float f3 = (Float) valueAnimator.getAnimatedValue();
                f3.getClass();
                ((d8f) obj).a(f3);
                return;
            case 7:
                uo uoVar = (uo) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uoVar.q = floatValue4;
                h63 h63Var = uoVar.x;
                if (h63Var != null) {
                    floatValue4 = h63Var.getInterpolation(floatValue4);
                }
                uoVar.r = floatValue4;
                uoVar.invalidateSelf();
                Runnable runnable = uoVar.c0;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 8:
                ((zs) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 9:
                lx lxVar = (lx) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lxVar.d.setTextColor(ro2.f(floatValue5, -16777216, -1));
                lxVar.e.setTextColor(ro2.f(floatValue5, -16777216, -1));
                lxVar.f.setTextColor(ro2.f(floatValue5, -16777216, -1));
                return;
            case 10:
                kz kzVar = (kz) obj;
                kzVar.a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                kzVar.invalidate();
                return;
            case 11:
                ((uz) obj).invalidate();
                return;
            case 12:
                j40 j40Var = (j40) obj;
                j40Var.B1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                j40Var.E1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 13:
                td0 td0Var = (td0) obj;
                float W1 = nm.W1(valueAnimator.getAnimatedFraction(), td0Var.n);
                int i2 = (int) (255.0f * W1);
                td0Var.f.setAlpha(i2);
                td0Var.h.setAlpha(i2);
                td0Var.r.setAlpha((int) (66.0f * W1));
                td0Var.s.setAlpha((int) (85.0f * W1));
                td0Var.w.setAlpha(i2);
                td0Var.K = W1;
                td0Var.invalidate();
                return;
            case 14:
                he0 he0Var = (he0) obj;
                he0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                he0Var.d();
                return;
            case 15:
                cj0 cj0Var = (cj0) obj;
                cj0Var.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cj0Var.invalidateSelf();
                return;
            case 16:
                xn0 xn0Var = (xn0) obj;
                xn0Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xn0Var.b.invalidate();
                return;
            case 17:
                mo0 mo0Var = (mo0) obj;
                mo0Var.b = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                mo0Var.invalidate();
                return;
            case 18:
                sq0 sq0Var = (sq0) obj;
                sq0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sq0Var.a.run();
                return;
            case 19:
                ft0 ft0Var = (ft0) obj;
                ft0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ft0Var.r.setTranslationY(nm.Y1(ft0Var.x, -nm.M(42.0f), 0));
                ft0Var.n.setTranslationY(nm.Y1(ft0Var.x, 0, nm.M(42.0f)));
                return;
            case 20:
                ((kt0) obj).v0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 21:
                tm tmVar = (tm) obj;
                ((od0) tmVar.R1).a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                tmVar.invalidate();
                return;
            case 22:
                oz0 oz0Var = (oz0) obj;
                oz0Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Iterator it = oz0Var.M.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                oz0Var.invalidate();
                return;
            case 23:
                wz0 wz0Var = (wz0) obj;
                wz0Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wz0Var.b.invalidate();
                return;
            case 24:
                l61 l61Var = (l61) obj;
                l61Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l61Var.b();
                return;
            case 25:
                da1 da1Var = (da1) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < da1Var.b.getChildCount()) {
                    int i3 = aa1.H;
                    ((aa1) da1Var.b.getChildAt(i)).b(floatValue6);
                    i++;
                }
                return;
            case 26:
                ((CameraView) obj).lambda$showTexture$6(valueAnimator);
                return;
            case 27:
                ed1 ed1Var = (ed1) obj;
                ed1Var.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zc1 zc1Var = ed1Var.f;
                nx3 editText = zc1Var.getEditText();
                int M = nm.M(-26.0f);
                int M2 = nm.M(2.0f);
                editText.setTranslationX(nm.Y1(ed1Var.r0, ed1Var.getEditTextLeft() + M, M2));
                FrameLayout frameLayout = ed1Var.s;
                int M3 = nm.M(2.0f);
                frameLayout.setTranslationX(nm.Y1(ed1Var.r0, -nm.M(8.0f), M3));
                frameLayout.setTranslationY(nm.Y1(ed1Var.r0, -nm.M(8.0f), 0));
                zc1Var.getEmojiButton().setAlpha(ed1Var.r0);
                ed1Var.r.setAlpha((float) Math.pow(ed1Var.r0, 16.0d));
                ed1Var.u(ed1Var.r0);
                ad1 ad1Var = ed1Var.Q;
                if (ad1Var != null) {
                    ad1Var.setAlpha((float) Math.pow(ed1Var.r0, 4.0d));
                }
                zc1Var.getEditText().invalidate();
                ed1Var.invalidate();
                return;
            case 28:
                hm1 hm1Var = (hm1) obj;
                hm1Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hm1Var.g.a.invalidate();
                return;
            default:
                ((b63) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
