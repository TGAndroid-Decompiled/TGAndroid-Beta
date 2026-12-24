package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
public final class usb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public usb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        View view;
        byte b = this.a;
        boolean z = true;
        int i2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                xsb xsbVar = (xsb) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xsbVar.r = floatValue;
                kyc kycVar = xsbVar.y;
                if (kycVar != null) {
                    kycVar.a(Float.valueOf(Utilities.i(floatValue, 1.0f, -1.0f)));
                }
                xsbVar.a.invalidate();
                return;
            case 1:
                ((rtb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                ((ttb) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                oyb oybVar = (oyb) obj;
                oybVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oybVar.a.invalidate();
                return;
            case 4:
                y6c y6cVar = (y6c) obj;
                y6cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y6cVar.C.invalidate();
                return;
            case 5:
                c9c c9cVar = (c9c) obj;
                c9cVar.getClass();
                c9cVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c9cVar.getTextView().setAlpha(c9cVar.I);
                c9cVar.requestLayout();
                c9cVar.invalidate();
                return;
            case 6:
                hbc hbcVar = (hbc) obj;
                hbcVar.getClass();
                hbcVar.t1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hbcVar.C0.invalidate();
                hbcVar.H0.invalidate();
                hbcVar.W1.setAlpha(hbcVar.t1);
                hbcVar.V1.invalidate();
                hbcVar.f1();
                return;
            case 7:
                hbc hbcVar2 = ((wac) obj).a;
                hbcVar2.t1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hbcVar2.C0.invalidate();
                hbcVar2.H0.invalidate();
                hbcVar2.W1.setAlpha(hbcVar2.t1);
                hbcVar2.V1.invalidate();
                hbcVar2.f1();
                return;
            case 8:
                jbc jbcVar = (jbc) ((js3) ((jb) obj).b).b;
                jbcVar.getTransitionParams().N1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jbcVar.invalidate();
                return;
            case 9:
                sbc sbcVar = (sbc) obj;
                sbcVar.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sbcVar.invalidate();
                return;
            case 10:
                aic aicVar = (aic) obj;
                aicVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = aicVar.a.getChildCount();
                while (i2 < childCount) {
                    int U = RecyclerView.U(aicVar.a.getChildAt(i2));
                    int i3 = aicVar.d.e;
                    if (U >= i3 && i3 > 0) {
                        aicVar.a.getChildAt(i2).setAlpha(aicVar.I);
                    } else {
                        aicVar.a.getChildAt(i2).setAlpha(1.0f);
                    }
                    i2++;
                }
                return;
            case 11:
                uic uicVar = (uic) obj;
                uicVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uicVar.invalidate();
                return;
            case 12:
                qkc qkcVar = (qkc) obj;
                qkcVar.getClass();
                qkcVar.e1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 13:
                nkc nkcVar = (nkc) obj;
                nkcVar.m5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nkcVar.l0();
                return;
            case 14:
                ((okc) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 15:
                imc imcVar = (imc) obj;
                imcVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                imcVar.m();
                return;
            case 16:
                ((inc) obj).g(valueAnimator);
                return;
            case 17:
                uqc uqcVar = (uqc) obj;
                uqcVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uqcVar.invalidate();
                return;
            case 18:
                ((usc) obj).D0(valueAnimator);
                return;
            case 19:
                ivc ivcVar = (ivc) obj;
                ivcVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ivcVar.f0 = valueAnimator.getAnimatedFraction();
                ivcVar.invalidate();
                return;
            case 20:
                pxc pxcVar = (pxc) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pxcVar.b = floatValue2;
                pxcVar.setTranslationY(floatValue2);
                return;
            case 21:
                y5d y5dVar = (y5d) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y5dVar.setAnimationIdicatorProgress(floatValue3);
                x5d x5dVar = y5dVar.H;
                if (x5dVar != null) {
                    x5dVar.a(floatValue3);
                    return;
                }
                return;
            case 22:
                z6d z6dVar = (z6d) obj;
                z6dVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z6dVar.invalidate();
                return;
            case 23:
                r7d r7dVar = (r7d) obj;
                r7dVar.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r7dVar.x();
                return;
            case 24:
                k8d k8dVar = (k8d) obj;
                k8dVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k8dVar.b.invalidate();
                return;
            case 25:
                ydd yddVar = (ydd) obj;
                yddVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yddVar.invalidate();
                return;
            case 26:
                ged gedVar = (ged) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gedVar.c.setRotationY(floatValue4);
                if (floatValue4 <= 90.0f) {
                    z = false;
                }
                FrameLayout frameLayout = gedVar.d;
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                frameLayout.setVisibility(i);
                FrameLayout frameLayout2 = gedVar.e;
                if (!z) {
                    i2 = 4;
                }
                frameLayout2.setVisibility(i2);
                return;
            case 27:
                dfd dfdVar = (dfd) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bfd bfdVar = dfdVar.q;
                ofd ofdVar = dfdVar.i;
                RectF rectF = dfdVar.n;
                RectF rectF2 = dfdVar.o;
                if (!dfdVar.v) {
                    dfdVar.e();
                    float interpolation = dfdVar.k.getInterpolation(Math.min(1.0f, floatValue5 * 2.0f));
                    a52 a52Var = dfdVar.c;
                    if (a52Var != null) {
                        a52Var.V0(interpolation);
                    } else {
                        dfdVar.b.setTranslationY(view.getHeight() * interpolation);
                    }
                    if (dfdVar.p != null && !rectF2.isEmpty()) {
                        sk2 T6 = dfdVar.e.T6(dfdVar.f);
                        sk2 sk2Var = dfdVar.p;
                        if (T6 != sk2Var) {
                            sk2Var.H0.q(false);
                            dfdVar.p = T6;
                        } else {
                            T6 = sk2Var;
                        }
                        if (T6 != null && !dfdVar.s) {
                            T6.H0.q(true);
                            lcd lcdVar = dfdVar.p.H0.m;
                            if (lcdVar != null && lcdVar.isAttachedToWindow()) {
                                rectF2.set(dfdVar.c(lcdVar));
                                dfdVar.r = floatValue5;
                                float j = ax2.j(floatValue5, 0.25f, 0.5f, 1.0f, 0.0f);
                                float B = xyb.B(j, 2.0f, 3.0f, j * j);
                                ofdVar.setAlpha((1.0f - B) * dfdVar.l);
                                bfdVar.setAlpha(B);
                                dfdVar.d();
                                float f = 1.0f - floatValue5;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - cn.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue5;
                                float f4 = floatValue5 * floatValue5;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                dfdVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue5) + rectF.width());
                                if (floatValue5 < 0.92f) {
                                    dfdVar.j.g(centerX2, centerY);
                                }
                                dfdVar.h.invalidate();
                                return;
                            }
                            rectF2.setEmpty();
                            ofdVar.setAlpha(0.0f);
                            bfdVar.setAlpha(0.0f);
                            return;
                        }
                        rectF2.setEmpty();
                        ofdVar.setAlpha(0.0f);
                        bfdVar.setAlpha(0.0f);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                ofd ofdVar2 = (ofd) obj;
                ofdVar2.m0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ofdVar2.b();
                return;
            default:
                ((agd) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
