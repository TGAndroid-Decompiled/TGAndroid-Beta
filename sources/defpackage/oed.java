package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class oed implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public oed(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ped pedVar = (ped) obj;
                Float f = (Float) valueAnimator.getAnimatedValue();
                pedVar.w = f.floatValue();
                pedVar.f.a(f);
                View view = pedVar.a;
                view.setAlpha(1.0f - ped.c(0.05f, 0.45f, pedVar.w));
                view.setScaleX(1.0f - (pedVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = pedVar.b;
                editTextBoldCursor.setAlpha(ped.c(0.3f, 0.9f, pedVar.w));
                editTextBoldCursor.setTranslationX((1.0f - pedVar.w) * y40.d(80.0f, pedVar.getWidth(), 0));
                pedVar.invalidate();
                return;
            case 1:
                ((ffd) obj).G0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                efd efdVar = (efd) obj;
                efdVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                efdVar.c();
                return;
            case 3:
                rfd rfdVar = (rfd) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF = rfdVar.n;
                RectF rectF2 = rfdVar.o;
                if (!rfdVar.s) {
                    rfdVar.e();
                    float interpolation = rfdVar.k.getInterpolation(Math.min(1.0f, floatValue * 2.0f));
                    d42 d42Var = rfdVar.a;
                    if (d42Var != null) {
                        d42Var.V0(interpolation);
                    } else {
                        View view2 = rfdVar.c;
                        view2.setTranslationY(view2.getHeight() * interpolation);
                    }
                    if (rfdVar.p != null && !rectF2.isEmpty()) {
                        add pendingDiamond = rfdVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            elc elcVar = rfdVar.p;
                            TL_wallet.walletTransaction wallettransaction = rfdVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = elcVar.c0;
                            if (wallettransaction2 != null && clc.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF2.set(rfdVar.d(pendingDiamond));
                            }
                        }
                        float f2 = 1.0f - floatValue;
                        float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                        float min = Math.min(rectF.centerY(), rectF2.centerY()) - cm.M(150.0f);
                        float f3 = f2 * f2;
                        float f4 = f2 * 2.0f * floatValue;
                        float f5 = floatValue * floatValue;
                        float centerX2 = (rectF2.centerX() * f5) + (centerX * f4) + (rectF.centerX() * f3);
                        float f6 = f4 * min;
                        float centerY = (rectF2.centerY() * f5) + f6 + (rectF.centerY() * f3);
                        rfdVar.c(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue) + rectF.width());
                        if (floatValue < 0.92f) {
                            rfdVar.j.g(centerX2, centerY);
                        }
                        rfdVar.h.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 4:
                pid pidVar = (pid) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pidVar.b0 = floatValue2;
                pidVar.c0.setAlpha(floatValue2);
                pidVar.invalidate();
                return;
            default:
                vu vuVar = (vu) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vuVar.e0 = floatValue3;
                vuVar.j(floatValue3);
                vuVar.f0.setAlpha(vuVar.e0);
                vuVar.V.setTranslationX(cm.M(56.0f) * vuVar.e0);
                vuVar.S.setTranslationX(cm.M(112.0f) * vuVar.e0);
                vuVar.invalidate();
                return;
        }
    }
}
