package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class f4d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public f4d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((t4d) obj).z0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                s4d s4dVar = (s4d) obj;
                s4dVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s4dVar.c();
                return;
            case 2:
                f5d f5dVar = (f5d) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF = f5dVar.n;
                RectF rectF2 = f5dVar.o;
                if (!f5dVar.s) {
                    f5dVar.e();
                    float interpolation = f5dVar.k.getInterpolation(Math.min(1.0f, floatValue * 2.0f));
                    b32 b32Var = f5dVar.a;
                    if (b32Var != null) {
                        b32Var.V0(interpolation);
                    } else {
                        View view = f5dVar.c;
                        view.setTranslationY(view.getHeight() * interpolation);
                    }
                    if (f5dVar.p != null && !rectF2.isEmpty()) {
                        o2d pendingDiamond = f5dVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            rcc rccVar = f5dVar.p;
                            TL_wallet.walletTransaction wallettransaction = f5dVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = rccVar.W;
                            if (wallettransaction2 != null && pcc.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF2.set(f5dVar.d(pendingDiamond));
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
                        f5dVar.c(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue) + rectF.width());
                        if (floatValue < 0.92f) {
                            f5dVar.j.g(centerX2, centerY);
                        }
                        f5dVar.h.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                e8d e8dVar = (e8d) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e8dVar.V = floatValue2;
                e8dVar.W.setAlpha(floatValue2);
                e8dVar.invalidate();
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
