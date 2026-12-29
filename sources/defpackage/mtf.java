package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class mtf implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public mtf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((otf) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                ouf oufVar = (ouf) obj;
                oufVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oufVar.invalidate();
                return;
            case 2:
                quf qufVar = (quf) obj;
                Float f = (Float) valueAnimator.getAnimatedValue();
                qufVar.w = f.floatValue();
                qufVar.f.a(f);
                View view = qufVar.a;
                view.setAlpha(1.0f - quf.c(0.05f, 0.45f, qufVar.w));
                view.setScaleX(1.0f - (qufVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = qufVar.b;
                editTextBoldCursor.setAlpha(quf.c(0.3f, 0.9f, qufVar.w));
                editTextBoldCursor.setTranslationX((1.0f - qufVar.w) * h50.d(80.0f, qufVar.getWidth(), 0));
                qufVar.invalidate();
                return;
            case 3:
                ((gvf) obj).G0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                fvf fvfVar = (fvf) obj;
                fvfVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fvfVar.c();
                return;
            case 5:
                tvf tvfVar = (tvf) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF = tvfVar.n;
                RectF rectF2 = tvfVar.o;
                if (!tvfVar.s) {
                    tvfVar.e();
                    float interpolation = tvfVar.k.getInterpolation(Math.min(1.0f, floatValue * 2.0f));
                    w22 w22Var = tvfVar.a;
                    if (w22Var != null) {
                        w22Var.V0(interpolation);
                    } else {
                        View view2 = tvfVar.c;
                        view2.setTranslationY(view2.getHeight() * interpolation);
                    }
                    if (tvfVar.p != null && !rectF2.isEmpty()) {
                        btf pendingDiamond = tvfVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            r0f r0fVar = tvfVar.p;
                            TL_wallet.walletTransaction wallettransaction = tvfVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = r0fVar.c0;
                            if (wallettransaction2 != null && p0f.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF2.set(tvfVar.d(pendingDiamond));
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
                        tvfVar.c(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue) + rectF.width());
                        if (floatValue < 0.92f) {
                            tvfVar.j.g(centerX2, centerY);
                        }
                        tvfVar.h.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ryf ryfVar = (ryf) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ryfVar.b0 = floatValue2;
                ryfVar.c0.setAlpha(floatValue2);
                ryfVar.invalidate();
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
