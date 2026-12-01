package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class a2c implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public a2c(Object obj, byte b) {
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
                h2c h2cVar = (h2c) obj;
                h2cVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = h2cVar.a.getChildCount();
                while (i2 < childCount) {
                    int S = RecyclerView.S(h2cVar.a.getChildAt(i2));
                    int i3 = h2cVar.d.e;
                    if (S >= i3 && i3 > 0) {
                        h2cVar.a.getChildAt(i2).setAlpha(h2cVar.F);
                    } else {
                        h2cVar.a.getChildAt(i2).setAlpha(1.0f);
                    }
                    i2++;
                }
                return;
            case 1:
                b3c b3cVar = (b3c) obj;
                b3cVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b3cVar.invalidate();
                return;
            case 2:
                y4c y4cVar = (y4c) obj;
                y4cVar.getClass();
                y4cVar.W0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                v4c v4cVar = (v4c) obj;
                v4cVar.k5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v4cVar.n0();
                return;
            case 4:
                ((w4c) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 5:
                q6c q6cVar = (q6c) obj;
                q6cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q6cVar.m();
                return;
            case 6:
                ((q7c) obj).g(valueAnimator);
                return;
            case 7:
                tac tacVar = (tac) obj;
                tacVar.r0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tacVar.invalidate();
                return;
            case 8:
                dfc dfcVar = (dfc) obj;
                dfcVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dfcVar.invalidate();
                return;
            case 9:
                bhc bhcVar = (bhc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bhcVar.b = floatValue;
                bhcVar.setTranslationY(floatValue);
                return;
            case 10:
                aoc aocVar = (aoc) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aocVar.setAnimationIdicatorProgress(floatValue2);
                znc zncVar = aocVar.E;
                if (zncVar != null) {
                    zncVar.a(floatValue2);
                    return;
                }
                return;
            case 11:
                cpc cpcVar = (cpc) obj;
                cpcVar.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cpcVar.invalidate();
                return;
            case 12:
                vpc vpcVar = (vpc) obj;
                vpcVar.y0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vpcVar.x();
                return;
            case 13:
                mqc mqcVar = (mqc) obj;
                mqcVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mqcVar.b.invalidate();
                return;
            case 14:
                tvc tvcVar = (tvc) obj;
                tvcVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tvcVar.invalidate();
                return;
            case 15:
                bwc bwcVar = (bwc) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bwcVar.c.setRotationY(floatValue3);
                if (floatValue3 <= 90.0f) {
                    z = false;
                }
                FrameLayout frameLayout = bwcVar.d;
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                frameLayout.setVisibility(i);
                FrameLayout frameLayout2 = bwcVar.e;
                if (!z) {
                    i2 = 4;
                }
                frameLayout2.setVisibility(i2);
                return;
            case 16:
                xwc xwcVar = (xwc) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vwc vwcVar = xwcVar.q;
                jxc jxcVar = xwcVar.i;
                RectF rectF = xwcVar.n;
                RectF rectF2 = xwcVar.o;
                if (!xwcVar.v) {
                    xwcVar.e();
                    float interpolation = xwcVar.k.getInterpolation(Math.min(1.0f, floatValue4 * 2.0f));
                    j22 j22Var = xwcVar.c;
                    if (j22Var != null) {
                        j22Var.V0(interpolation);
                    } else {
                        xwcVar.b.setTranslationY(view.getHeight() * interpolation);
                    }
                    if (xwcVar.p != null && !rectF2.isEmpty()) {
                        rl1 M6 = xwcVar.e.M6(xwcVar.f);
                        rl1 rl1Var = xwcVar.p;
                        if (M6 != rl1Var) {
                            rl1Var.J0.i(false);
                            xwcVar.p = M6;
                        } else {
                            M6 = rl1Var;
                        }
                        if (M6 != null && !xwcVar.s) {
                            M6.J0.i(true);
                            huc hucVar = xwcVar.p.J0.m;
                            if (hucVar != null && hucVar.isAttachedToWindow()) {
                                rectF2.set(xwcVar.c(hucVar));
                                xwcVar.r = floatValue4;
                                float max = Math.max(0.0f, Math.min(1.0f, (floatValue4 - 0.25f) / 0.5f));
                                float B = psb.B(max, 2.0f, 3.0f, max * max);
                                jxcVar.setAlpha((1.0f - B) * xwcVar.l);
                                vwcVar.setAlpha(B);
                                xwcVar.d();
                                float f = 1.0f - floatValue4;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - gl.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue4;
                                float f4 = floatValue4 * floatValue4;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                xwcVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue4) + rectF.width());
                                if (floatValue4 < 0.92f) {
                                    xwcVar.j.g(centerX2, centerY);
                                }
                                xwcVar.h.invalidate();
                                return;
                            }
                            rectF2.setEmpty();
                            jxcVar.setAlpha(0.0f);
                            vwcVar.setAlpha(0.0f);
                            return;
                        }
                        rectF2.setEmpty();
                        jxcVar.setAlpha(0.0f);
                        vwcVar.setAlpha(0.0f);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                jxc jxcVar2 = (jxc) obj;
                jxcVar2.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jxcVar2.b();
                return;
            case 18:
                ((wxc) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 19:
                wyc wycVar = (wyc) obj;
                wycVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wycVar.invalidate();
                return;
            case 20:
                yyc yycVar = (yyc) obj;
                Float f5 = (Float) valueAnimator.getAnimatedValue();
                yycVar.w = f5.floatValue();
                yycVar.f.a(f5);
                View view3 = yycVar.a;
                view3.setAlpha(1.0f - yyc.c(0.05f, 0.45f, yycVar.w));
                view3.setScaleX(1.0f - (yycVar.w * 0.06f));
                EditTextBoldCursor editTextBoldCursor = yycVar.b;
                editTextBoldCursor.setAlpha(yyc.c(0.3f, 0.9f, yycVar.w));
                editTextBoldCursor.setTranslationX((1.0f - yycVar.w) * m00.d(80.0f, yycVar.getWidth(), 0));
                yycVar.invalidate();
                return;
            case 21:
                ((pzc) obj).y0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 22:
                ozc ozcVar = (ozc) obj;
                ozcVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ozcVar.c();
                return;
            case 23:
                b0d b0dVar = (b0d) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                RectF rectF3 = b0dVar.n;
                RectF rectF4 = b0dVar.o;
                if (!b0dVar.s) {
                    b0dVar.e();
                    float interpolation2 = b0dVar.k.getInterpolation(Math.min(1.0f, floatValue5 * 2.0f));
                    j22 j22Var2 = b0dVar.a;
                    if (j22Var2 != null) {
                        j22Var2.V0(interpolation2);
                    } else {
                        b0dVar.c.setTranslationY(view2.getHeight() * interpolation2);
                    }
                    if (b0dVar.p != null && !rectF4.isEmpty()) {
                        jxc pendingDiamond = b0dVar.p.getPendingDiamond();
                        if (pendingDiamond != null) {
                            q7c q7cVar = b0dVar.p;
                            TL_wallet.walletTransaction wallettransaction = b0dVar.f;
                            TL_wallet.walletTransaction wallettransaction2 = q7cVar.W;
                            if (wallettransaction2 != null && o7c.j(wallettransaction2, wallettransaction) && pendingDiamond.isAttachedToWindow()) {
                                rectF4.set(b0dVar.d(pendingDiamond));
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
                        b0dVar.c(centerX4, centerY2, ((rectF4.width() - rectF3.width()) * floatValue5) + rectF3.width());
                        if (floatValue5 < 0.92f) {
                            b0dVar.j.g(centerX4, centerY2);
                        }
                        b0dVar.h.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 24:
                v2d v2dVar = (v2d) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v2dVar.V = floatValue6;
                v2dVar.W.setAlpha(floatValue6);
                v2dVar.invalidate();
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
