package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class j4d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public j4d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((x4d) obj).z0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                w4d w4dVar = (w4d) obj;
                w4dVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w4dVar.c();
                return;
            case 2:
                j5d j5dVar = (j5d) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF = j5dVar.n;
                RectF rectF2 = j5dVar.o;
                if (!j5dVar.s) {
                    j5dVar.e();
                    float interpolation = j5dVar.k.getInterpolation(Math.min(1.0f, floatValue * 2.0f));
                    b32 b32Var = j5dVar.a;
                    if (b32Var != null) {
                        b32Var.V0(interpolation);
                    } else {
                        View view = j5dVar.c;
                        view.setTranslationY(view.getHeight() * interpolation);
                    }
                    if (j5dVar.p != null && !rectF2.isEmpty()) {
                        t2d pendingDiamond = j5dVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            vcc vccVar = j5dVar.p;
                            TL_wallet.walletTransaction wallettransaction = j5dVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = vccVar.W;
                            if (wallettransaction2 != null && tcc.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF2.set(j5dVar.d(pendingDiamond));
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
                        j5dVar.c(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue) + rectF.width());
                        if (floatValue < 0.92f) {
                            j5dVar.j.g(centerX2, centerY);
                        }
                        j5dVar.h.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                i8d i8dVar = (i8d) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i8dVar.V = floatValue2;
                i8dVar.W.setAlpha(floatValue2);
                i8dVar.invalidate();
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
