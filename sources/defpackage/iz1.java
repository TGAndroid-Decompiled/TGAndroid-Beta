package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class iz1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public iz1(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        boolean z;
        byte b = this.a;
        float f = this.c;
        float f2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = ((jz1) obj).d;
                chatActivityEnterView.H = f2 * floatValue;
                chatActivityEnterView.B2();
                chatActivityEnterView.R0.setTranslationX(f * floatValue);
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pv4 pv4Var = ((wn3) obj).a;
                pv4Var.d = f2 * floatValue2;
                pv4Var.i = f * floatValue2;
                return;
            case 2:
                a14 a14Var = (a14) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a14Var.L = floatValue3;
                a14Var.K = ol.S1(f2, f, floatValue3);
                a14Var.b.invalidate();
                return;
            case 3:
                ta4 ta4Var = (ta4) obj;
                if (ta4Var.h) {
                    DecelerateInterpolator decelerateInterpolator = ho.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    ta4Var.d((f * animatedFraction) + f2, animatedFraction);
                    return;
                }
                return;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                CropAreaView cropAreaView = photoViewer.D1.b.a;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * f2;
                float f3 = photoViewer.Z5;
                cropAreaView.o0 = floatValue4;
                cropAreaView.p0 = ((photoViewer.d6 - f3) * photoViewer.k6) + f3;
                cropAreaView.q0 = 0.0f;
                cropAreaView.r0 = 0.0f;
                cropAreaView.invalidate();
                photoViewer.D1.c.b(ol.S1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 5:
                jqc jqcVar = (jqc) obj;
                jqcVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = f2 + ol.M(28.0f);
                float M2 = f + ol.M(52.0f);
                float f4 = jqcVar.E;
                jqcVar.H = M - (M * f4);
                jqcVar.I = M2 - (f4 * M2);
                jqcVar.invalidate();
                return;
            case 6:
                nhb nhbVar = (nhb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nhbVar.r.setTranslationY(f2 * floatValue5);
                nhbVar.r.b(f * floatValue5);
                return;
            case 7:
                cvc cvcVar = (cvc) obj;
                float floatValue6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cvcVar.A = (f2 * floatValue6) + cvcVar.g();
                cvcVar.B = (f * floatValue6) + (cvcVar.k.F * 0.14f);
                if (floatValue6 > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                cvcVar.D = z;
                cvcVar.a.invalidate();
                return;
            default:
                exc excVar = (exc) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                excVar.O = f2 * floatValue7;
                excVar.P = f * floatValue7;
                return;
        }
    }
}
