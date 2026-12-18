package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public final class grb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public grb(Object obj, byte b) {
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
                ((prb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                ((rrb) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 2:
                nwb nwbVar = (nwb) obj;
                nwbVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nwbVar.a.invalidate();
                return;
            case 3:
                w4c w4cVar = (w4c) obj;
                w4cVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w4cVar.C.invalidate();
                return;
            case 4:
                b7c b7cVar = (b7c) obj;
                b7cVar.getClass();
                b7cVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b7cVar.getTextView().setAlpha(b7cVar.I);
                b7cVar.requestLayout();
                b7cVar.invalidate();
                return;
            case 5:
                f9c f9cVar = (f9c) obj;
                f9cVar.getClass();
                f9cVar.t1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f9cVar.C0.invalidate();
                f9cVar.H0.invalidate();
                f9cVar.W1.setAlpha(f9cVar.t1);
                f9cVar.V1.invalidate();
                f9cVar.f1();
                return;
            case 6:
                f9c f9cVar2 = ((u8c) obj).a;
                f9cVar2.t1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f9cVar2.C0.invalidate();
                f9cVar2.H0.invalidate();
                f9cVar2.W1.setAlpha(f9cVar2.t1);
                f9cVar2.V1.invalidate();
                f9cVar2.f1();
                return;
            case 7:
                h9c h9cVar = (h9c) ((fr3) ((jb) obj).b).b;
                h9cVar.getTransitionParams().L1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h9cVar.invalidate();
                return;
            case 8:
                q9c q9cVar = (q9c) obj;
                q9cVar.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q9cVar.invalidate();
                return;
            case 9:
                ufc ufcVar = (ufc) obj;
                ufcVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = ufcVar.a.getChildCount();
                while (i2 < childCount) {
                    int U = RecyclerView.U(ufcVar.a.getChildAt(i2));
                    int i3 = ufcVar.d.e;
                    if (U >= i3 && i3 > 0) {
                        ufcVar.a.getChildAt(i2).setAlpha(ufcVar.I);
                    } else {
                        ufcVar.a.getChildAt(i2).setAlpha(1.0f);
                    }
                    i2++;
                }
                return;
            case 10:
                ogc ogcVar = (ogc) obj;
                ogcVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ogcVar.invalidate();
                return;
            case 11:
                lic licVar = (lic) obj;
                licVar.getClass();
                licVar.e1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                iic iicVar = (iic) obj;
                iicVar.m5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iicVar.m0();
                return;
            case 13:
                ((jic) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 14:
                ekc ekcVar = (ekc) obj;
                ekcVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ekcVar.m();
                return;
            case 15:
                ((elc) obj).g(valueAnimator);
                return;
            case 16:
                poc pocVar = (poc) obj;
                pocVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pocVar.invalidate();
                return;
            case 17:
                ((mqc) obj).D0(valueAnimator);
                return;
            case 18:
                atc atcVar = (atc) obj;
                atcVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                atcVar.f0 = valueAnimator.getAnimatedFraction();
                atcVar.invalidate();
                return;
            case 19:
                cvc cvcVar = (cvc) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cvcVar.b = floatValue;
                cvcVar.setTranslationY(floatValue);
                return;
            case 20:
                o3d o3dVar = (o3d) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o3dVar.setAnimationIdicatorProgress(floatValue2);
                n3d n3dVar = o3dVar.H;
                if (n3dVar != null) {
                    n3dVar.a(floatValue2);
                    return;
                }
                return;
            case 21:
                q4d q4dVar = (q4d) obj;
                q4dVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q4dVar.invalidate();
                return;
            case 22:
                i5d i5dVar = (i5d) obj;
                i5dVar.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i5dVar.x();
                return;
            case 23:
                a6d a6dVar = (a6d) obj;
                a6dVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a6dVar.b.invalidate();
                return;
            case 24:
                lbd lbdVar = (lbd) obj;
                lbdVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lbdVar.invalidate();
                return;
            case 25:
                tbd tbdVar = (tbd) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tbdVar.c.setRotationY(floatValue3);
                if (floatValue3 <= 90.0f) {
                    z = false;
                }
                FrameLayout frameLayout = tbdVar.d;
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                frameLayout.setVisibility(i);
                FrameLayout frameLayout2 = tbdVar.e;
                if (!z) {
                    i2 = 4;
                }
                frameLayout2.setVisibility(i2);
                return;
            case 26:
                pcd pcdVar = (pcd) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ncd ncdVar = pcdVar.q;
                add addVar = pcdVar.i;
                RectF rectF = pcdVar.n;
                RectF rectF2 = pcdVar.o;
                if (!pcdVar.v) {
                    pcdVar.e();
                    float interpolation = pcdVar.k.getInterpolation(Math.min(1.0f, floatValue4 * 2.0f));
                    d42 d42Var = pcdVar.c;
                    if (d42Var != null) {
                        d42Var.V0(interpolation);
                    } else {
                        pcdVar.b.setTranslationY(view.getHeight() * interpolation);
                    }
                    if (pcdVar.p != null && !rectF2.isEmpty()) {
                        oj2 S6 = pcdVar.e.S6(pcdVar.f);
                        oj2 oj2Var = pcdVar.p;
                        if (S6 != oj2Var) {
                            oj2Var.H0.q(false);
                            pcdVar.p = S6;
                        } else {
                            S6 = oj2Var;
                        }
                        if (S6 != null && !pcdVar.s) {
                            S6.H0.q(true);
                            z9d z9dVar = pcdVar.p.H0.m;
                            if (z9dVar != null && z9dVar.isAttachedToWindow()) {
                                rectF2.set(pcdVar.c(z9dVar));
                                pcdVar.r = floatValue4;
                                float j = xv2.j(floatValue4, 0.25f, 0.5f, 1.0f, 0.0f);
                                float B = cyb.B(j, 2.0f, 3.0f, j * j);
                                addVar.setAlpha((1.0f - B) * pcdVar.l);
                                ncdVar.setAlpha(B);
                                pcdVar.d();
                                float f = 1.0f - floatValue4;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - cm.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue4;
                                float f4 = floatValue4 * floatValue4;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                pcdVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue4) + rectF.width());
                                if (floatValue4 < 0.92f) {
                                    pcdVar.j.g(centerX2, centerY);
                                }
                                pcdVar.h.invalidate();
                                return;
                            }
                            rectF2.setEmpty();
                            addVar.setAlpha(0.0f);
                            ncdVar.setAlpha(0.0f);
                            return;
                        }
                        rectF2.setEmpty();
                        addVar.setAlpha(0.0f);
                        ncdVar.setAlpha(0.0f);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                add addVar2 = (add) obj;
                addVar2.m0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                addVar2.b();
                return;
            case 28:
                ((mdd) obj).n(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                med medVar = (med) obj;
                medVar.x = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                medVar.invalidate();
                return;
        }
    }
}
