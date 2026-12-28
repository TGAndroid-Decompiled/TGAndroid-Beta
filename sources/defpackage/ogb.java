package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
public final class ogb implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public ogb(Object obj, byte b) {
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
                tgb tgbVar = (tgb) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tgbVar.H = floatValue;
                t1 t1Var = tgbVar.c;
                t1Var.setAlpha(floatValue);
                t1Var.setScaleX(nm.V1(0.9f, 1.0f, tgbVar.H));
                t1Var.setScaleY(nm.V1(0.9f, 1.0f, tgbVar.H));
                tgbVar.b.invalidate();
                return;
            case 1:
                fhb fhbVar = (fhb) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fhbVar.r = floatValue2;
                d8f d8fVar = fhbVar.y;
                if (d8fVar != null) {
                    d8fVar.a(Float.valueOf(Utilities.i(floatValue2, 1.0f, -1.0f)));
                }
                fhbVar.a.invalidate();
                return;
            case 2:
                ((xhb) obj).y.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                ((zhb) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                mmb mmbVar = (mmb) obj;
                mmbVar.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mmbVar.a.invalidate();
                return;
            case 5:
                ohe oheVar = (ohe) obj;
                oheVar.V = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oheVar.C.invalidate();
                return;
            case 6:
                rje rjeVar = (rje) obj;
                rjeVar.getClass();
                rjeVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rjeVar.getTextView().setAlpha(rjeVar.I);
                rjeVar.requestLayout();
                rjeVar.invalidate();
                return;
            case 7:
                ple pleVar = (ple) obj;
                pleVar.getClass();
                pleVar.t1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pleVar.C0.invalidate();
                pleVar.H0.invalidate();
                pleVar.W1.setAlpha(pleVar.t1);
                pleVar.V1.invalidate();
                pleVar.f1();
                return;
            case 8:
                ple pleVar2 = (ple) ((uv8) obj).b;
                pleVar2.t1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pleVar2.C0.invalidate();
                pleVar2.H0.invalidate();
                pleVar2.W1.setAlpha(pleVar2.t1);
                pleVar2.V1.invalidate();
                pleVar2.f1();
                return;
            case 9:
                rle rleVar = (rle) ((cp3) ((hb) obj).b).b;
                rleVar.getTransitionParams().N1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rleVar.invalidate();
                return;
            case 10:
                bme bmeVar = (bme) obj;
                bmeVar.Q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bmeVar.invalidate();
                return;
            case 11:
                dse dseVar = (dse) obj;
                dseVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int childCount = dseVar.a.getChildCount();
                while (i2 < childCount) {
                    int U = RecyclerView.U(dseVar.a.getChildAt(i2));
                    int i3 = dseVar.d.e;
                    if (U >= i3 && i3 > 0) {
                        dseVar.a.getChildAt(i2).setAlpha(dseVar.I);
                    } else {
                        dseVar.a.getChildAt(i2).setAlpha(1.0f);
                    }
                    i2++;
                }
                return;
            case 12:
                xse xseVar = (xse) obj;
                xseVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xseVar.invalidate();
                return;
            case 13:
                uue uueVar = (uue) obj;
                uueVar.getClass();
                uueVar.e1(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 14:
                rue rueVar = (rue) obj;
                rueVar.n5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rueVar.o0();
                return;
            case 15:
                ((sue) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 16:
                nwe nweVar = (nwe) obj;
                nweVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nweVar.m();
                return;
            case 17:
                ((oxe) obj).g(valueAnimator);
                return;
            case 18:
                v0f v0fVar = (v0f) obj;
                v0fVar.f0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v0fVar.invalidate();
                return;
            case 19:
                ((q2f) obj).D0(valueAnimator);
                return;
            case 20:
                e5f e5fVar = (e5f) obj;
                e5fVar.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e5fVar.f0 = valueAnimator.getAnimatedFraction();
                e5fVar.invalidate();
                return;
            case 21:
                i7f i7fVar = (i7f) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i7fVar.b = floatValue3;
                i7fVar.setTranslationY(floatValue3);
                return;
            case 22:
                sff sffVar = (sff) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sffVar.setAnimationIdicatorProgress(floatValue4);
                rff rffVar = sffVar.H;
                if (rffVar != null) {
                    rffVar.a(floatValue4);
                    return;
                }
                return;
            case 23:
                ugf ugfVar = (ugf) obj;
                ugfVar.O = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ugfVar.invalidate();
                return;
            case 24:
                lhf lhfVar = (lhf) obj;
                lhfVar.B0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lhfVar.x();
                return;
            case 25:
                eif eifVar = (eif) obj;
                eifVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eifVar.b.invalidate();
                return;
            case 26:
                rnf rnfVar = (rnf) obj;
                rnfVar.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rnfVar.invalidate();
                return;
            case 27:
                aof aofVar = (aof) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aofVar.c.setRotationY(floatValue5);
                if (floatValue5 <= 90.0f) {
                    z = false;
                }
                FrameLayout frameLayout = aofVar.d;
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                frameLayout.setVisibility(i);
                FrameLayout frameLayout2 = aofVar.e;
                if (!z) {
                    i2 = 4;
                }
                frameLayout2.setVisibility(i2);
                return;
            case 28:
                wof wofVar = (wof) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uof uofVar = wofVar.q;
                hpf hpfVar = wofVar.i;
                RectF rectF = wofVar.n;
                RectF rectF2 = wofVar.o;
                if (!wofVar.v) {
                    wofVar.e();
                    float interpolation = wofVar.k.getInterpolation(Math.min(1.0f, floatValue6 * 2.0f));
                    v22 v22Var = wofVar.c;
                    if (v22Var != null) {
                        v22Var.V0(interpolation);
                    } else {
                        wofVar.b.setTranslationY(view.getHeight() * interpolation);
                    }
                    if (wofVar.p != null && !rectF2.isEmpty()) {
                        wh2 W6 = wofVar.e.W6(wofVar.f);
                        wh2 wh2Var = wofVar.p;
                        if (W6 != wh2Var) {
                            wh2Var.H0.q(false);
                            wofVar.p = W6;
                        } else {
                            W6 = wh2Var;
                        }
                        if (W6 != null && !wofVar.s) {
                            W6.H0.q(true);
                            fmf fmfVar = wofVar.p.H0.m;
                            if (fmfVar != null && fmfVar.isAttachedToWindow()) {
                                rectF2.set(wofVar.c(fmfVar));
                                wofVar.r = floatValue6;
                                float j = du2.j(floatValue6, 0.25f, 0.5f, 1.0f, 0.0f);
                                float B = emb.B(j, 2.0f, 3.0f, j * j);
                                hpfVar.setAlpha((1.0f - B) * wofVar.l);
                                uofVar.setAlpha(B);
                                wofVar.d();
                                float f = 1.0f - floatValue6;
                                float centerX = ((rectF2.centerX() - rectF.centerX()) * 0.35f) + rectF.centerX();
                                float min = Math.min(rectF.centerY(), rectF2.centerY()) - nm.M(150.0f);
                                float f2 = f * f;
                                float f3 = f * 2.0f * floatValue6;
                                float f4 = floatValue6 * floatValue6;
                                float centerX2 = (rectF2.centerX() * f4) + (centerX * f3) + (rectF.centerX() * f2);
                                float centerY = (rectF2.centerY() * f4) + (f3 * min) + (rectF.centerY() * f2);
                                wofVar.b(centerX2, centerY, ((rectF2.width() - rectF.width()) * floatValue6) + rectF.width());
                                if (floatValue6 < 0.92f) {
                                    wofVar.j.g(centerX2, centerY);
                                }
                                wofVar.h.invalidate();
                                return;
                            }
                            rectF2.setEmpty();
                            hpfVar.setAlpha(0.0f);
                            uofVar.setAlpha(0.0f);
                            return;
                        }
                        rectF2.setEmpty();
                        hpfVar.setAlpha(0.0f);
                        uofVar.setAlpha(0.0f);
                        return;
                    }
                    return;
                }
                return;
            default:
                hpf hpfVar2 = (hpf) obj;
                hpfVar2.m0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hpfVar2.b();
                return;
        }
    }
}
