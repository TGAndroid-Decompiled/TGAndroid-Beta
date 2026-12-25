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
                ((qed) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                sfd sfdVar = (sfd) obj;
                sfdVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sfdVar.invalidate();
                return;
            case 2:
                ufd ufdVar = (ufd) obj;
                Float f = (Float) valueAnimator.getAnimatedValue();
                ufdVar.w = f.floatValue();
                ufdVar.f.a(f);
                View view = ufdVar.a;
                view.setAlpha(1.0f - ufd.c(0.05f, 0.45f, ufdVar.w));
                view.setScaleX(1.0f - (ufdVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = ufdVar.b;
                editTextBoldCursor.setAlpha(ufd.c(0.3f, 0.9f, ufdVar.w));
                editTextBoldCursor.setTranslationX((1.0f - ufdVar.w) * y50.d(80.0f, ufdVar.getWidth(), 0));
                ufdVar.invalidate();
                return;
            case 3:
                ((kgd) obj).G0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                jgd jgdVar = (jgd) obj;
                jgdVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jgdVar.c();
                return;
            case 5:
                xgd xgdVar = (xgd) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF = xgdVar.n;
                RectF rectF2 = xgdVar.o;
                if (!xgdVar.s) {
                    xgdVar.e();
                    float interpolation = xgdVar.k.getInterpolation(Math.min(1.0f, floatValue * 2.0f));
                    y42 y42Var = xgdVar.a;
                    if (y42Var != null) {
                        y42Var.V0(interpolation);
                    } else {
                        View view2 = xgdVar.c;
                        view2.setTranslationY(view2.getHeight() * interpolation);
                    }
                    if (xgdVar.p != null && !rectF2.isEmpty()) {
                        ded pendingDiamond = xgdVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            amc amcVar = xgdVar.p;
                            TL_wallet.walletTransaction wallettransaction = xgdVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = amcVar.c0;
                            if (wallettransaction2 != null && ylc.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF2.set(xgdVar.d(pendingDiamond));
                            }
                        }
                        float f2 = 1.0f - floatValue;
                        float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                        float min = Math.min(rectF.centerY(), rectF2.centerY()) - cn.M(150.0f);
                        float f3 = f2 * f2;
                        float f4 = f2 * 2.0f * floatValue;
                        float f5 = floatValue * floatValue;
                        float centerX2 = (rectF2.centerX() * f5) + (centerX * f4) + (rectF.centerX() * f3);
                        float f6 = f4 * min;
                        float centerY = (rectF2.centerY() * f5) + f6 + (rectF.centerY() * f3);
                        xgdVar.c(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue) + rectF.width());
                        if (floatValue < 0.92f) {
                            xgdVar.j.g(centerX2, centerY);
                        }
                        xgdVar.h.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ujd ujdVar = (ujd) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ujdVar.b0 = floatValue2;
                ujdVar.c0.setAlpha(floatValue2);
                ujdVar.invalidate();
                return;
            default:
                vv vvVar = (vv) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vvVar.e0 = floatValue3;
                vvVar.j(floatValue3);
                vvVar.f0.setAlpha(vvVar.e0);
                vvVar.V.setTranslationX(cn.M(56.0f) * vvVar.e0);
                vvVar.S.setTranslationX(cn.M(112.0f) * vvVar.e0);
                vvVar.invalidate();
                return;
        }
    }
}
