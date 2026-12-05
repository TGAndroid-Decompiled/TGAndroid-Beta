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
                x7 x7Var = (x7) obj;
                x7Var.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x7Var.invalidate();
                return;
            case 2:
                b8 b8Var = (b8) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b8Var.setTextColor(mo2.f(floatValue, -1, -9194260));
                b8Var.setIconColor(mo2.f(floatValue, -1, -9194260));
                return;
            case 3:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < itemsCount) {
                    View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i);
                    if (!(childAt instanceof k8)) {
                        if (actionBarPopupWindow$ActionBarPopupWindowLayout.w) {
                            f = (itemsCount - 1) - i;
                        } else {
                            f = i;
                        }
                        float s = pl.s(floatValue2, f, itemsCount, 4.0f);
                        childAt.setTranslationY((1.0f - s) * pl.M(-6.0f));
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
                    float A = (int) tg4.A(1.0f, floatValue3, hbVar.q, hbVar.p * floatValue3);
                    if (!(hbVar instanceof da2)) {
                        hbVar.a.setTranslationY(A);
                    }
                    hbVar.e(-A, floatValue3, hbVar.s);
                    return;
                }
                return;
            case 5:
                un unVar = (un) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                unVar.q = floatValue4;
                j63 j63Var = unVar.x;
                if (j63Var != null) {
                    floatValue4 = j63Var.getInterpolation(floatValue4);
                }
                unVar.r = floatValue4;
                unVar.invalidateSelf();
                Runnable runnable = unVar.c0;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 6:
                ((as) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 7:
                pw pwVar = (pw) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pwVar.d.setTextColor(mo2.f(floatValue5, -16777216, -1));
                pwVar.e.setTextColor(mo2.f(floatValue5, -16777216, -1));
                pwVar.f.setTextColor(mo2.f(floatValue5, -16777216, -1));
                return;
            case 8:
                ly lyVar = (ly) obj;
                lyVar.a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                lyVar.invalidate();
                return;
            case 9:
                ((uy) obj).invalidate();
                return;
            case 10:
                g30 g30Var = (g30) obj;
                g30Var.y1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                g30Var.B1.setCustomPaddingRight(((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 11:
                ((mc0) obj).o0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                qc0 qc0Var = (qc0) obj;
                float U1 = pl.U1(valueAnimator.getAnimatedFraction(), qc0Var.n);
                int i2 = (int) (255.0f * U1);
                qc0Var.f.setAlpha(i2);
                qc0Var.h.setAlpha(i2);
                qc0Var.r.setAlpha((int) (66.0f * U1));
                qc0Var.s.setAlpha((int) (85.0f * U1));
                qc0Var.w.setAlpha(i2);
                qc0Var.H = U1;
                qc0Var.invalidate();
                return;
            case 13:
                gd0 gd0Var = (gd0) obj;
                gd0Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gd0Var.d();
                return;
            case 14:
                bi0 bi0Var = (bi0) obj;
                bi0Var.g = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bi0Var.invalidateSelf();
                return;
            case 15:
                vm0 vm0Var = (vm0) obj;
                vm0Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vm0Var.b.invalidate();
                return;
            case 16:
                kn0 kn0Var = (kn0) obj;
                kn0Var.b = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                kn0Var.invalidate();
                return;
            case 17:
                up0 up0Var = (up0) obj;
                up0Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                up0Var.a.run();
                return;
            case 18:
                is0 is0Var = (is0) obj;
                is0Var.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                is0Var.r.setTranslationY(pl.W1(is0Var.x, -pl.M(42.0f), 0));
                is0Var.n.setTranslationY(pl.W1(is0Var.x, 0, pl.M(42.0f)));
                return;
            case 19:
                ((ps0) obj).n0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 20:
                vl vlVar = (vl) obj;
                ((kc0) vlVar.L1).a.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                vlVar.invalidate();
                return;
            case 21:
                xy0 xy0Var = (xy0) obj;
                xy0Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Iterator it = xy0Var.J.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
                xy0Var.invalidate();
                return;
            case 22:
                ez0 ez0Var = (ez0) obj;
                ez0Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ez0Var.b.invalidate();
                return;
            case 23:
                u51 u51Var = (u51) obj;
                u51Var.j = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u51Var.b();
                return;
            case 24:
                k91 k91Var = (k91) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < k91Var.b.getChildCount()) {
                    int i3 = h91.E;
                    ((h91) k91Var.b.getChildAt(i)).b(floatValue6);
                    i++;
                }
                return;
            case 25:
                ((CameraView) obj).lambda$showTexture$6(valueAnimator);
                return;
            case 26:
                qc1 qc1Var = (qc1) obj;
                qc1Var.o0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kc1 kc1Var = qc1Var.f;
                bw3 editText = kc1Var.getEditText();
                int M = pl.M(-26.0f);
                int M2 = pl.M(2.0f);
                editText.setTranslationX(pl.W1(qc1Var.o0, qc1Var.getEditTextLeft() + M, M2));
                FrameLayout frameLayout = qc1Var.s;
                int M3 = pl.M(2.0f);
                frameLayout.setTranslationX(pl.W1(qc1Var.o0, -pl.M(8.0f), M3));
                frameLayout.setTranslationY(pl.W1(qc1Var.o0, -pl.M(8.0f), 0));
                kc1Var.getEmojiButton().setAlpha(qc1Var.o0);
                qc1Var.r.setAlpha((float) Math.pow(qc1Var.o0, 16.0d));
                qc1Var.u(qc1Var.o0);
                mc1 mc1Var = qc1Var.N;
                if (mc1Var != null) {
                    mc1Var.setAlpha((float) Math.pow(qc1Var.o0, 4.0d));
                }
                kc1Var.getEditText().invalidate();
                qc1Var.invalidate();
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
