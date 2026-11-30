package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class h2c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public h2c(Object obj, byte b) {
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
                ((i2c) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                c4c c4cVar = (c4c) obj;
                c4cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c4cVar.m();
                return;
            case 2:
                ((c5c) obj).g(valueAnimator);
                return;
            case 3:
                e8c e8cVar = (e8c) obj;
                e8cVar.l0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e8cVar.invalidate();
                return;
            case 4:
                pcc pccVar = (pcc) obj;
                pccVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pccVar.invalidate();
                return;
            case 5:
                mec mecVar = (mec) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mecVar.b = floatValue;
                mecVar.setTranslationY(floatValue);
                return;
            case 6:
                llc llcVar = (llc) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                llcVar.setAnimationIdicatorProgress(floatValue2);
                klc klcVar = llcVar.E;
                if (klcVar != null) {
                    klcVar.a(floatValue2);
                    return;
                }
                return;
            case 7:
                mmc mmcVar = (mmc) obj;
                mmcVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mmcVar.invalidate();
                return;
            case 8:
                enc encVar = (enc) obj;
                encVar.y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                encVar.x();
                return;
            case 9:
                wnc wncVar = (wnc) obj;
                wncVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wncVar.b.invalidate();
                return;
            case 10:
                etc etcVar = (etc) obj;
                etcVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                etcVar.invalidate();
                return;
            case 11:
                mtc mtcVar = (mtc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mtcVar.c.setRotationY(floatValue3);
                if (floatValue3 <= 90.0f) {
                    z = false;
                }
                FrameLayout frameLayout = mtcVar.d;
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                frameLayout.setVisibility(i);
                FrameLayout frameLayout2 = mtcVar.e;
                if (!z) {
                    i2 = 4;
                }
                frameLayout2.setVisibility(i2);
                return;
            case 12:
                iuc iucVar = (iuc) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                guc gucVar = iucVar.q;
                uuc uucVar = iucVar.i;
                RectF rectF = iucVar.n;
                RectF rectF2 = iucVar.o;
                if (!iucVar.v) {
                    iucVar.e();
                    float interpolation = iucVar.k.getInterpolation(Math.min(1.0f, floatValue4 * 2.0f));
                    s12 s12Var = iucVar.c;
                    if (s12Var != null) {
                        s12Var.t1(interpolation);
                    } else {
                        iucVar.b.setTranslationY(view.getHeight() * interpolation);
                    }
                    if (iucVar.p != null && !rectF2.isEmpty()) {
                        fl1 L6 = iucVar.e.L6(iucVar.f);
                        fl1 fl1Var = iucVar.p;
                        if (L6 != fl1Var) {
                            fl1Var.J0.i(false);
                            iucVar.p = L6;
                        } else {
                            L6 = fl1Var;
                        }
                        if (L6 != null && !iucVar.s) {
                            L6.J0.i(true);
                            src srcVar = iucVar.p.J0.m;
                            if (srcVar != null && srcVar.isAttachedToWindow()) {
                                rectF2.set(iucVar.c(srcVar));
                                iucVar.r = floatValue4;
                                float max = Math.max(0.0f, Math.min(1.0f, (floatValue4 - 0.25f) / 0.5f));
                                float B = mqb.B(max, 2.0f, 3.0f, max * max);
                                uucVar.setAlpha((1.0f - B) * iucVar.l);
                                gucVar.setAlpha(B);
                                iucVar.d();
                                float f = 1.0f - floatValue4;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - gl.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue4;
                                float f4 = floatValue4 * floatValue4;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                iucVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue4) + rectF.width());
                                if (floatValue4 < 0.92f) {
                                    iucVar.j.g(centerX2, centerY);
                                }
                                iucVar.h.invalidate();
                                return;
                            }
                            rectF2.setEmpty();
                            uucVar.setAlpha(0.0f);
                            gucVar.setAlpha(0.0f);
                            return;
                        }
                        rectF2.setEmpty();
                        uucVar.setAlpha(0.0f);
                        gucVar.setAlpha(0.0f);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                uuc uucVar2 = (uuc) obj;
                uucVar2.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uucVar2.b();
                return;
            case 14:
                ((hvc) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 15:
                fwc fwcVar = (fwc) obj;
                fwcVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fwcVar.invalidate();
                return;
            case 16:
                hwc hwcVar = (hwc) obj;
                Float f5 = (Float) valueAnimator.getAnimatedValue();
                hwcVar.w = f5.floatValue();
                hwcVar.f.a(f5);
                View view3 = hwcVar.a;
                view3.setAlpha(1.0f - hwc.c(0.05f, 0.45f, hwcVar.w));
                view3.setScaleX(1.0f - (hwcVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = hwcVar.b;
                editTextBoldCursor.setAlpha(hwc.c(0.3f, 0.9f, hwcVar.w));
                editTextBoldCursor.setTranslationX((1.0f - hwcVar.w) * b00.d(80.0f, hwcVar.getWidth(), 0));
                hwcVar.invalidate();
                return;
            case 17:
                ((zwc) obj).x0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 18:
                ywc ywcVar = (ywc) obj;
                ywcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ywcVar.c();
                return;
            case 19:
                lxc lxcVar = (lxc) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF3 = lxcVar.n;
                RectF rectF4 = lxcVar.o;
                if (!lxcVar.s) {
                    lxcVar.e();
                    float interpolation2 = lxcVar.k.getInterpolation(Math.min(1.0f, floatValue5 * 2.0f));
                    s12 s12Var2 = lxcVar.a;
                    if (s12Var2 != null) {
                        s12Var2.t1(interpolation2);
                    } else {
                        lxcVar.c.setTranslationY(view2.getHeight() * interpolation2);
                    }
                    if (lxcVar.p != null && !rectF4.isEmpty()) {
                        uuc pendingDiamond = lxcVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            c5c c5cVar = lxcVar.p;
                            TL_wallet.walletTransaction wallettransaction = lxcVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = c5cVar.S;
                            if (wallettransaction2 != null && a5c.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF4.set(lxcVar.d(pendingDiamond));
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
                        lxcVar.c(centerX4, centerY2, ((rectF4.width() - rectF3.width()) * floatValue5) + rectF3.width());
                        if (floatValue5 < 0.92f) {
                            lxcVar.j.g(centerX4, centerY2);
                        }
                        lxcVar.h.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 20:
                a0d a0dVar = (a0d) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a0dVar.V = floatValue6;
                a0dVar.W.setAlpha(floatValue6);
                a0dVar.invalidate();
                return;
            default:
                wt wtVar = (wt) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wtVar.b0 = floatValue7;
                wtVar.j(floatValue7);
                wtVar.c0.setAlpha(wtVar.b0);
                wtVar.S.setTranslationX(gl.M(56.0f) * wtVar.b0);
                wtVar.P.setTranslationX(gl.M(112.0f) * wtVar.b0);
                wtVar.invalidate();
                return;
        }
    }
}
