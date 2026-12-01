package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class v1c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public v1c(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        View view;
        View view2;
        byte b = this.a;
        boolean z = true;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                c2c c2cVar = (c2c) obj;
                c2cVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = c2cVar.a.getChildCount();
                while (i2 < childCount) {
                    int S = RecyclerView.S(c2cVar.a.getChildAt(i2));
                    int i3 = c2cVar.d.e;
                    if (S >= i3 && i3 > 0) {
                        c2cVar.a.getChildAt(i2).setAlpha(c2cVar.F);
                    } else {
                        c2cVar.a.getChildAt(i2).setAlpha(1.0f);
                    }
                    i2++;
                }
                return;
            case 1:
                w2c w2cVar = (w2c) obj;
                w2cVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w2cVar.invalidate();
                return;
            case 2:
                t4c t4cVar = (t4c) obj;
                t4cVar.getClass();
                t4cVar.V0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                q4c q4cVar = (q4c) obj;
                q4cVar.k5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q4cVar.n0();
                return;
            case 4:
                ((r4c) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 5:
                l6c l6cVar = (l6c) obj;
                l6cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l6cVar.m();
                return;
            case 6:
                ((l7c) obj).g(valueAnimator);
                return;
            case 7:
                nac nacVar = (nac) obj;
                nacVar.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nacVar.invalidate();
                return;
            case 8:
                yec yecVar = (yec) obj;
                yecVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yecVar.invalidate();
                return;
            case 9:
                vgc vgcVar = (vgc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vgcVar.b = floatValue;
                vgcVar.setTranslationY(floatValue);
                return;
            case 10:
                tnc tncVar = (tnc) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tncVar.setAnimationIdicatorProgress(floatValue2);
                snc sncVar = tncVar.E;
                if (sncVar != null) {
                    sncVar.a(floatValue2);
                    return;
                }
                return;
            case 11:
                woc wocVar = (woc) obj;
                wocVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wocVar.invalidate();
                return;
            case 12:
                ppc ppcVar = (ppc) obj;
                ppcVar.y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ppcVar.x();
                return;
            case 13:
                gqc gqcVar = (gqc) obj;
                gqcVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gqcVar.b.invalidate();
                return;
            case 14:
                pvc pvcVar = (pvc) obj;
                pvcVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pvcVar.invalidate();
                return;
            case 15:
                xvc xvcVar = (xvc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xvcVar.c.setRotationY(floatValue3);
                if (floatValue3 <= 90.0f) {
                    z = false;
                }
                FrameLayout frameLayout = xvcVar.d;
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                frameLayout.setVisibility(i);
                FrameLayout frameLayout2 = xvcVar.e;
                if (!z) {
                    i2 = 4;
                }
                frameLayout2.setVisibility(i2);
                return;
            case 16:
                twc twcVar = (twc) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rwc rwcVar = twcVar.q;
                fxc fxcVar = twcVar.i;
                RectF rectF = twcVar.n;
                RectF rectF2 = twcVar.o;
                if (!twcVar.v) {
                    twcVar.e();
                    float interpolation = twcVar.k.getInterpolation(Math.min(1.0f, floatValue4 * 2.0f));
                    j22 j22Var = twcVar.c;
                    if (j22Var != null) {
                        j22Var.V0(interpolation);
                    } else {
                        twcVar.b.setTranslationY(view.getHeight() * interpolation);
                    }
                    if (twcVar.p != null && !rectF2.isEmpty()) {
                        rl1 L6 = twcVar.e.L6(twcVar.f);
                        rl1 rl1Var = twcVar.p;
                        if (L6 != rl1Var) {
                            rl1Var.J0.i(false);
                            twcVar.p = L6;
                        } else {
                            L6 = rl1Var;
                        }
                        if (L6 != null && !twcVar.s) {
                            L6.J0.i(true);
                            cuc cucVar = twcVar.p.J0.m;
                            if (cucVar != null && cucVar.isAttachedToWindow()) {
                                rectF2.set(twcVar.c(cucVar));
                                twcVar.r = floatValue4;
                                float max = Math.max(0.0f, Math.min(1.0f, (floatValue4 - 0.25f) / 0.5f));
                                float B = ksb.B(max, 2.0f, 3.0f, max * max);
                                fxcVar.setAlpha((1.0f - B) * twcVar.l);
                                rwcVar.setAlpha(B);
                                twcVar.d();
                                float f = 1.0f - floatValue4;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - gl.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue4;
                                float f4 = floatValue4 * floatValue4;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                twcVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue4) + rectF.width());
                                if (floatValue4 < 0.92f) {
                                    twcVar.j.g(centerX2, centerY);
                                }
                                twcVar.h.invalidate();
                                return;
                            }
                            rectF2.setEmpty();
                            fxcVar.setAlpha(0.0f);
                            rwcVar.setAlpha(0.0f);
                            return;
                        }
                        rectF2.setEmpty();
                        fxcVar.setAlpha(0.0f);
                        rwcVar.setAlpha(0.0f);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                fxc fxcVar2 = (fxc) obj;
                fxcVar2.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fxcVar2.b();
                return;
            case 18:
                ((sxc) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 19:
                ryc rycVar = (ryc) obj;
                rycVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rycVar.invalidate();
                return;
            case 20:
                tyc tycVar = (tyc) obj;
                Float f5 = (Float) valueAnimator.getAnimatedValue();
                tycVar.w = f5.floatValue();
                tycVar.f.a(f5);
                View view3 = tycVar.a;
                view3.setAlpha(1.0f - tyc.c(0.05f, 0.45f, tycVar.w));
                view3.setScaleX(1.0f - (tycVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = tycVar.b;
                editTextBoldCursor.setAlpha(tyc.c(0.3f, 0.9f, tycVar.w));
                editTextBoldCursor.setTranslationX((1.0f - tycVar.w) * m00.d(80.0f, tycVar.getWidth(), 0));
                tycVar.invalidate();
                return;
            case 21:
                ((kzc) obj).x0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 22:
                jzc jzcVar = (jzc) obj;
                jzcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jzcVar.c();
                return;
            case 23:
                xzc xzcVar = (xzc) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF3 = xzcVar.n;
                RectF rectF4 = xzcVar.o;
                if (!xzcVar.s) {
                    xzcVar.e();
                    float interpolation2 = xzcVar.k.getInterpolation(Math.min(1.0f, floatValue5 * 2.0f));
                    j22 j22Var2 = xzcVar.a;
                    if (j22Var2 != null) {
                        j22Var2.V0(interpolation2);
                    } else {
                        xzcVar.c.setTranslationY(view2.getHeight() * interpolation2);
                    }
                    if (xzcVar.p != null && !rectF4.isEmpty()) {
                        fxc pendingDiamond = xzcVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            l7c l7cVar = xzcVar.p;
                            TL_wallet.walletTransaction wallettransaction = xzcVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = l7cVar.W;
                            if (wallettransaction2 != null && j7c.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF4.set(xzcVar.d(pendingDiamond));
                            }
                        }
                        float f6 = 1.0f - floatValue5;
                        float centerX3 = ((rectF4.centerX() - rectF3.centerX()) * 0.35f) + rectF3.centerX();
                        float min2 = Math.min(rectF3.centerY(), rectF4.centerY()) - gl.M(150.0f);
                        float f7 = f6 * f6;
                        float f8 = f6 * 2.0f * floatValue5;
                        float f9 = floatValue5 * floatValue5;
                        float centerX4 = (rectF4.centerX() * f9) + (centerX3 * f8) + (rectF3.centerX() * f7);
                        float centerY2 = (rectF4.centerY() * f9) + (f8 * min2) + (rectF3.centerY() * f7);
                        xzcVar.c(centerX4, centerY2, ((rectF4.width() - rectF3.width()) * floatValue5) + rectF3.width());
                        if (floatValue5 < 0.92f) {
                            xzcVar.j.g(centerX4, centerY2);
                        }
                        xzcVar.h.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                r2d r2dVar = (r2d) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r2dVar.V = floatValue6;
                r2dVar.W.setAlpha(floatValue6);
                r2dVar.invalidate();
                return;
            default:
                vt vtVar = (vt) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vtVar.b0 = floatValue7;
                vtVar.j(floatValue7);
                vtVar.c0.setAlpha(vtVar.b0);
                vtVar.S.setTranslationX(gl.M(56.0f) * vtVar.b0);
                vtVar.P.setTranslationX(gl.M(112.0f) * vtVar.b0);
                vtVar.invalidate();
                return;
        }
    }
}
