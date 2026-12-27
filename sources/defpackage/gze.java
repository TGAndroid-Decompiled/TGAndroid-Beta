package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class gze implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public gze(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ize) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                i0f i0fVar = (i0f) obj;
                i0fVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i0fVar.invalidate();
                return;
            case 2:
                k0f k0fVar = (k0f) obj;
                Float f = (Float) valueAnimator.getAnimatedValue();
                k0fVar.w = f.floatValue();
                k0fVar.f.a(f);
                View view = k0fVar.a;
                view.setAlpha(1.0f - k0f.c(0.05f, 0.45f, k0fVar.w));
                view.setScaleX(1.0f - (k0fVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = k0fVar.b;
                editTextBoldCursor.setAlpha(k0f.c(0.3f, 0.9f, k0fVar.w));
                editTextBoldCursor.setTranslationX((1.0f - k0fVar.w) * w50.d(80.0f, k0fVar.getWidth(), 0));
                k0fVar.invalidate();
                return;
            case 3:
                ((c1f) obj).G0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                b1f b1fVar = (b1f) obj;
                b1fVar.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b1fVar.c();
                return;
            case 5:
                o1f o1fVar = (o1f) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF = o1fVar.n;
                RectF rectF2 = o1fVar.o;
                if (!o1fVar.s) {
                    o1fVar.e();
                    float interpolation = o1fVar.k.getInterpolation(Math.min(1.0f, floatValue * 2.0f));
                    t42 t42Var = o1fVar.a;
                    if (t42Var != null) {
                        t42Var.V0(interpolation);
                    } else {
                        View view2 = o1fVar.c;
                        view2.setTranslationY(view2.getHeight() * interpolation);
                    }
                    if (o1fVar.p != null && !rectF2.isEmpty()) {
                        vye pendingDiamond = o1fVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            m6e m6eVar = o1fVar.p;
                            TL_wallet.walletTransaction wallettransaction = o1fVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = m6eVar.c0;
                            if (wallettransaction2 != null && k6e.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF2.set(o1fVar.d(pendingDiamond));
                            }
                        }
                        float f2 = 1.0f - floatValue;
                        float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                        float min = Math.min(rectF.centerY(), rectF2.centerY()) - an.M(150.0f);
                        float f3 = f2 * f2;
                        float f4 = f2 * 2.0f * floatValue;
                        float f5 = floatValue * floatValue;
                        float centerX2 = (rectF2.centerX() * f5) + (centerX * f4) + (rectF.centerX() * f3);
                        float f6 = f4 * min;
                        float centerY = (rectF2.centerY() * f5) + f6 + (rectF.centerY() * f3);
                        o1fVar.c(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue) + rectF.width());
                        if (floatValue < 0.92f) {
                            o1fVar.j.g(centerX2, centerY);
                        }
                        o1fVar.h.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                l4f l4fVar = (l4f) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l4fVar.b0 = floatValue2;
                l4fVar.c0.setAlpha(floatValue2);
                l4fVar.invalidate();
                return;
            default:
                tv tvVar = (tv) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tvVar.e0 = floatValue3;
                tvVar.j(floatValue3);
                tvVar.f0.setAlpha(tvVar.e0);
                tvVar.V.setTranslationX(an.M(56.0f) * tvVar.e0);
                tvVar.S.setTranslationX(an.M(112.0f) * tvVar.e0);
                tvVar.invalidate();
                return;
        }
    }
}
