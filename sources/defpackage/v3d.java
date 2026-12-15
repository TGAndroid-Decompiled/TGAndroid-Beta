package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class v3d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public v3d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((j4d) obj).z0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                i4d i4dVar = (i4d) obj;
                i4dVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i4dVar.c();
                return;
            case 2:
                v4d v4dVar = (v4d) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF = v4dVar.n;
                RectF rectF2 = v4dVar.o;
                if (!v4dVar.s) {
                    v4dVar.e();
                    float interpolation = v4dVar.k.getInterpolation(Math.min(1.0f, floatValue * 2.0f));
                    b32 b32Var = v4dVar.a;
                    if (b32Var != null) {
                        b32Var.V0(interpolation);
                    } else {
                        View view = v4dVar.c;
                        view.setTranslationY(view.getHeight() * interpolation);
                    }
                    if (v4dVar.p != null && !rectF2.isEmpty()) {
                        f2d pendingDiamond = v4dVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            kcc kccVar = v4dVar.p;
                            TL_wallet.walletTransaction wallettransaction = v4dVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = kccVar.W;
                            if (wallettransaction2 != null && icc.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF2.set(v4dVar.d(pendingDiamond));
                            }
                        }
                        float f = 1.0f - floatValue;
                        float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                        float min = Math.min(rectF.centerY(), rectF2.centerY()) - bm.M(150.0f);
                        float f2 = f * f;
                        float f3 = f * 2.0f * floatValue;
                        float f4 = floatValue * floatValue;
                        float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                        float f5 = f3 * min;
                        float centerY = (rectF2.centerY() * f4) + f5 + (rectF.centerY() * f2);
                        v4dVar.c(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue) + rectF.width());
                        if (floatValue < 0.92f) {
                            v4dVar.j.g(centerX2, centerY);
                        }
                        v4dVar.h.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                u7d u7dVar = (u7d) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u7dVar.V = floatValue2;
                u7dVar.W.setAlpha(floatValue2);
                u7dVar.invalidate();
                return;
            default:
                tu tuVar = (tu) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tuVar.b0 = floatValue3;
                tuVar.j(floatValue3);
                tuVar.c0.setAlpha(tuVar.b0);
                tuVar.S.setTranslationX(bm.M(56.0f) * tuVar.b0);
                tuVar.P.setTranslationX(bm.M(112.0f) * tuVar.b0);
                tuVar.invalidate();
                return;
        }
    }
}
