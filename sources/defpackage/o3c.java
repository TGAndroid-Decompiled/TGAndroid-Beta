package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class o3c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public o3c(Object obj, byte b) {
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
                ((p3c) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                j5c j5cVar = (j5c) obj;
                j5cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j5cVar.m();
                return;
            case 2:
                ((j6c) obj).g(valueAnimator);
                return;
            case 3:
                l9c l9cVar = (l9c) obj;
                l9cVar.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l9cVar.invalidate();
                return;
            case 4:
                wdc wdcVar = (wdc) obj;
                wdcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wdcVar.invalidate();
                return;
            case 5:
                tfc tfcVar = (tfc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tfcVar.b = floatValue;
                tfcVar.setTranslationY(floatValue);
                return;
            case 6:
                tmc tmcVar = (tmc) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tmcVar.setAnimationIdicatorProgress(floatValue2);
                smc smcVar = tmcVar.E;
                if (smcVar != null) {
                    smcVar.a(floatValue2);
                    return;
                }
                return;
            case 7:
                vnc vncVar = (vnc) obj;
                vncVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vncVar.invalidate();
                return;
            case 8:
                noc nocVar = (noc) obj;
                nocVar.y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nocVar.x();
                return;
            case 9:
                fpc fpcVar = (fpc) obj;
                fpcVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fpcVar.b.invalidate();
                return;
            case 10:
                puc pucVar = (puc) obj;
                pucVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pucVar.invalidate();
                return;
            case 11:
                xuc xucVar = (xuc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xucVar.c.setRotationY(floatValue3);
                if (floatValue3 <= 90.0f) {
                    z = false;
                }
                FrameLayout frameLayout = xucVar.d;
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                frameLayout.setVisibility(i);
                FrameLayout frameLayout2 = xucVar.e;
                if (!z) {
                    i2 = 4;
                }
                frameLayout2.setVisibility(i2);
                return;
            case 12:
                tvc tvcVar = (tvc) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rvc rvcVar = tvcVar.q;
                ewc ewcVar = tvcVar.i;
                RectF rectF = tvcVar.n;
                RectF rectF2 = tvcVar.o;
                if (!tvcVar.v) {
                    tvcVar.e();
                    float interpolation = tvcVar.k.getInterpolation(Math.min(1.0f, floatValue4 * 2.0f));
                    s12 s12Var = tvcVar.c;
                    if (s12Var != null) {
                        s12Var.t1(interpolation);
                    } else {
                        tvcVar.b.setTranslationY(view.getHeight() * interpolation);
                    }
                    if (tvcVar.p != null && !rectF2.isEmpty()) {
                        fl1 L6 = tvcVar.e.L6(tvcVar.f);
                        fl1 fl1Var = tvcVar.p;
                        if (L6 != fl1Var) {
                            fl1Var.J0.i(false);
                            tvcVar.p = L6;
                        } else {
                            L6 = fl1Var;
                        }
                        if (L6 != null && !tvcVar.s) {
                            L6.J0.i(true);
                            ctc ctcVar = tvcVar.p.J0.m;
                            if (ctcVar != null && ctcVar.isAttachedToWindow()) {
                                rectF2.set(tvcVar.c(ctcVar));
                                tvcVar.r = floatValue4;
                                float max = Math.max(0.0f, Math.min(1.0f, (floatValue4 - 0.25f) / 0.5f));
                                float B = irb.B(max, 2.0f, 3.0f, max * max);
                                ewcVar.setAlpha((1.0f - B) * tvcVar.l);
                                rvcVar.setAlpha(B);
                                tvcVar.d();
                                float f = 1.0f - floatValue4;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - hl.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue4;
                                float f4 = floatValue4 * floatValue4;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                tvcVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue4) + rectF.width());
                                if (floatValue4 < 0.92f) {
                                    tvcVar.j.g(centerX2, centerY);
                                }
                                tvcVar.h.invalidate();
                                return;
                            }
                            rectF2.setEmpty();
                            ewcVar.setAlpha(0.0f);
                            rvcVar.setAlpha(0.0f);
                            return;
                        }
                        rectF2.setEmpty();
                        ewcVar.setAlpha(0.0f);
                        rvcVar.setAlpha(0.0f);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ewc ewcVar2 = (ewc) obj;
                ewcVar2.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ewcVar2.b();
                return;
            case 14:
                ((rwc) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 15:
                qxc qxcVar = (qxc) obj;
                qxcVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qxcVar.invalidate();
                return;
            case 16:
                sxc sxcVar = (sxc) obj;
                Float f5 = (Float) valueAnimator.getAnimatedValue();
                sxcVar.w = f5.floatValue();
                sxcVar.f.a(f5);
                View view3 = sxcVar.a;
                view3.setAlpha(1.0f - sxc.c(0.05f, 0.45f, sxcVar.w));
                view3.setScaleX(1.0f - (sxcVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = sxcVar.b;
                editTextBoldCursor.setAlpha(sxc.c(0.3f, 0.9f, sxcVar.w));
                editTextBoldCursor.setTranslationX((1.0f - sxcVar.w) * b00.d(80.0f, sxcVar.getWidth(), 0));
                sxcVar.invalidate();
                return;
            case 17:
                ((kyc) obj).x0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 18:
                jyc jycVar = (jyc) obj;
                jycVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jycVar.c();
                return;
            case 19:
                xyc xycVar = (xyc) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF3 = xycVar.n;
                RectF rectF4 = xycVar.o;
                if (!xycVar.s) {
                    xycVar.e();
                    float interpolation2 = xycVar.k.getInterpolation(Math.min(1.0f, floatValue5 * 2.0f));
                    s12 s12Var2 = xycVar.a;
                    if (s12Var2 != null) {
                        s12Var2.t1(interpolation2);
                    } else {
                        xycVar.c.setTranslationY(view2.getHeight() * interpolation2);
                    }
                    if (xycVar.p != null && !rectF4.isEmpty()) {
                        ewc pendingDiamond = xycVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            j6c j6cVar = xycVar.p;
                            TL_wallet.walletTransaction wallettransaction = xycVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = j6cVar.W;
                            if (wallettransaction2 != null && h6c.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF4.set(xycVar.d(pendingDiamond));
                            }
                        }
                        float f6 = 1.0f - floatValue5;
                        float centerX3 = ((rectF4.centerX() - rectF3.centerX()) * 0.35f) + rectF3.centerX();
                        float min2 = Math.min(rectF3.centerY(), rectF4.centerY()) - hl.M(150.0f);
                        float f7 = f6 * f6;
                        float f8 = f6 * 2.0f * floatValue5;
                        float f9 = floatValue5 * floatValue5;
                        float centerX4 = (rectF4.centerX() * f9) + (centerX3 * f8) + (rectF3.centerX() * f7);
                        float centerY2 = (rectF4.centerY() * f9) + (f8 * min2) + (rectF3.centerY() * f7);
                        xycVar.c(centerX4, centerY2, ((rectF4.width() - rectF3.width()) * floatValue5) + rectF3.width());
                        if (floatValue5 < 0.92f) {
                            xycVar.j.g(centerX4, centerY2);
                        }
                        xycVar.h.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 20:
                r1d r1dVar = (r1d) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r1dVar.V = floatValue6;
                r1dVar.W.setAlpha(floatValue6);
                r1dVar.invalidate();
                return;
            default:
                wt wtVar = (wt) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wtVar.b0 = floatValue7;
                wtVar.j(floatValue7);
                wtVar.c0.setAlpha(wtVar.b0);
                wtVar.S.setTranslationX(hl.M(56.0f) * wtVar.b0);
                wtVar.P.setTranslationX(hl.M(112.0f) * wtVar.b0);
                wtVar.invalidate();
                return;
        }
    }
}
