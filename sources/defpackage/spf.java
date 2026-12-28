package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class spf implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public spf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((upf) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                vqf vqfVar = (vqf) obj;
                vqfVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vqfVar.invalidate();
                return;
            case 2:
                xqf xqfVar = (xqf) obj;
                Float f = (Float) valueAnimator.getAnimatedValue();
                xqfVar.w = f.floatValue();
                xqfVar.f.a(f);
                View view = xqfVar.a;
                view.setAlpha(1.0f - xqf.c(0.05f, 0.45f, xqfVar.w));
                view.setScaleX(1.0f - (xqfVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = xqfVar.b;
                editTextBoldCursor.setAlpha(xqf.c(0.3f, 0.9f, xqfVar.w));
                editTextBoldCursor.setTranslationX((1.0f - xqfVar.w) * h50.d(80.0f, xqfVar.getWidth(), 0));
                xqfVar.invalidate();
                return;
            case 3:
                ((nrf) obj).G0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                mrf mrfVar = (mrf) obj;
                mrfVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mrfVar.c();
                return;
            case 5:
                asf asfVar = (asf) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF = asfVar.n;
                RectF rectF2 = asfVar.o;
                if (!asfVar.s) {
                    asfVar.e();
                    float interpolation = asfVar.k.getInterpolation(Math.min(1.0f, floatValue * 2.0f));
                    v22 v22Var = asfVar.a;
                    if (v22Var != null) {
                        v22Var.V0(interpolation);
                    } else {
                        View view2 = asfVar.c;
                        view2.setTranslationY(view2.getHeight() * interpolation);
                    }
                    if (asfVar.p != null && !rectF2.isEmpty()) {
                        hpf pendingDiamond = asfVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            oxe oxeVar = asfVar.p;
                            TL_wallet.walletTransaction wallettransaction = asfVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = oxeVar.c0;
                            if (wallettransaction2 != null && mxe.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF2.set(asfVar.d(pendingDiamond));
                            }
                        }
                        float f2 = 1.0f - floatValue;
                        float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                        float min = Math.min(rectF.centerY(), rectF2.centerY()) - nm.M(150.0f);
                        float f3 = f2 * f2;
                        float f4 = f2 * 2.0f * floatValue;
                        float f5 = floatValue * floatValue;
                        float centerX2 = (rectF2.centerX() * f5) + (centerX * f4) + (rectF.centerX() * f3);
                        float f6 = f4 * min;
                        float centerY = (rectF2.centerY() * f5) + f6 + (rectF.centerY() * f3);
                        asfVar.c(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue) + rectF.width());
                        if (floatValue < 0.92f) {
                            asfVar.j.g(centerX2, centerY);
                        }
                        asfVar.h.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                uuf uufVar = (uuf) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uufVar.b0 = floatValue2;
                uufVar.c0.setAlpha(floatValue2);
                uufVar.invalidate();
                return;
            default:
                fv fvVar = (fv) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fvVar.e0 = floatValue3;
                fvVar.j(floatValue3);
                fvVar.f0.setAlpha(fvVar.e0);
                fvVar.V.setTranslationX(nm.M(56.0f) * fvVar.e0);
                fvVar.S.setTranslationX(nm.M(112.0f) * fvVar.e0);
                fvVar.invalidate();
                return;
        }
    }
}
