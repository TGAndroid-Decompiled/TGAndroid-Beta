package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
public final class p7d implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public p7d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((e8d) obj).z0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                d8d d8dVar = (d8d) obj;
                d8dVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d8dVar.c();
                return;
            case 2:
                q8d q8dVar = (q8d) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF = q8dVar.n;
                RectF rectF2 = q8dVar.o;
                if (!q8dVar.s) {
                    q8dVar.e();
                    float interpolation = q8dVar.k.getInterpolation(Math.min(1.0f, floatValue * 2.0f));
                    u22 u22Var = q8dVar.a;
                    if (u22Var != null) {
                        u22Var.V0(interpolation);
                    } else {
                        View view = q8dVar.c;
                        view.setTranslationY(view.getHeight() * interpolation);
                    }
                    if (q8dVar.p != null && !rectF2.isEmpty()) {
                        y5d pendingDiamond = q8dVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            jfc jfcVar = q8dVar.p;
                            TL_wallet.walletTransaction wallettransaction = q8dVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = jfcVar.W;
                            if (wallettransaction2 != null && hfc.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF2.set(q8dVar.d(pendingDiamond));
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
                        q8dVar.c(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue) + rectF.width());
                        if (floatValue < 0.92f) {
                            q8dVar.j.g(centerX2, centerY);
                        }
                        q8dVar.h.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                pbd pbdVar = (pbd) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pbdVar.V = floatValue2;
                pbdVar.W.setAlpha(floatValue2);
                pbdVar.invalidate();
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
