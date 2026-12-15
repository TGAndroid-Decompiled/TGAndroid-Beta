package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class h4d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public h4d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((v4d) obj).z0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                u4d u4dVar = (u4d) obj;
                u4dVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u4dVar.c();
                return;
            case 2:
                h5d h5dVar = (h5d) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF = h5dVar.n;
                RectF rectF2 = h5dVar.o;
                if (!h5dVar.s) {
                    h5dVar.e();
                    float interpolation = h5dVar.k.getInterpolation(Math.min(1.0f, floatValue * 2.0f));
                    b32 b32Var = h5dVar.a;
                    if (b32Var != null) {
                        b32Var.V0(interpolation);
                    } else {
                        View view = h5dVar.c;
                        view.setTranslationY(view.getHeight() * interpolation);
                    }
                    if (h5dVar.p != null && !rectF2.isEmpty()) {
                        q2d pendingDiamond = h5dVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            tcc tccVar = h5dVar.p;
                            TL_wallet.walletTransaction wallettransaction = h5dVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = tccVar.W;
                            if (wallettransaction2 != null && rcc.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF2.set(h5dVar.d(pendingDiamond));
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
                        h5dVar.c(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue) + rectF.width());
                        if (floatValue < 0.92f) {
                            h5dVar.j.g(centerX2, centerY);
                        }
                        h5dVar.h.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                g8d g8dVar = (g8d) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g8dVar.V = floatValue2;
                g8dVar.W.setAlpha(floatValue2);
                g8dVar.invalidate();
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
