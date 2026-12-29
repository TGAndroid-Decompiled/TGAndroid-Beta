package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class jz1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public jz1(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        boolean z = true;
        float f = this.c;
        float f2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = ((kz1) obj).d;
                chatActivityEnterView.K = f2 * floatValue;
                chatActivityEnterView.I2();
                chatActivityEnterView.U0.setTranslationX(f * floatValue);
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                by4 by4Var = ((ep3) obj).a;
                by4Var.d = f2 * floatValue2;
                by4Var.i = f * floatValue2;
                return;
            case 2:
                r24 r24Var = (r24) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r24Var.O = floatValue3;
                r24Var.N = nm.V1(f2, f, floatValue3);
                r24Var.b.invalidate();
                return;
            case 3:
                mc4 mc4Var = (mc4) obj;
                if (mc4Var.h) {
                    DecelerateInterpolator decelerateInterpolator = hp.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    mc4Var.d((f * animatedFraction) + f2, animatedFraction);
                    return;
                }
                return;
            case 4:
                ((n25) obj).w.a(nm.V1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 5:
                vd5 vd5Var = (vd5) obj;
                if (vd5Var.e == 2) {
                    vd5Var.o(true, (float) Math.exp((((Float) valueAnimator.getAnimatedValue()).floatValue() * (f - f2)) + f2));
                    return;
                }
                return;
            case 6:
                ((m18) obj).g(((Float) valueAnimator.getAnimatedValue()).floatValue(), f2, f);
                return;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                CropAreaView cropAreaView = photoViewer.G1.b.a;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * f2;
                float f3 = photoViewer.c6;
                cropAreaView.r0 = floatValue4;
                cropAreaView.s0 = ((photoViewer.g6 - f3) * photoViewer.n6) + f3;
                cropAreaView.t0 = 0.0f;
                cropAreaView.u0 = 0.0f;
                cropAreaView.invalidate();
                photoViewer.G1.c.b(nm.V1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 8:
                flf flfVar = (flf) obj;
                flfVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = f2 + nm.M(28.0f);
                float M2 = f + nm.M(52.0f);
                float f4 = flfVar.H;
                flfVar.K = M - (M * f4);
                flfVar.L = M2 - (f4 * M2);
                flfVar.invalidate();
                return;
            case 9:
                rlb rlbVar = (rlb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rlbVar.r.setTranslationY(f2 * floatValue5);
                rlbVar.r.b(f * floatValue5);
                return;
            case 10:
                aqf aqfVar = (aqf) obj;
                float floatValue6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aqfVar.A = (f2 * floatValue6) + aqfVar.p();
                aqfVar.B = (f * floatValue6) + (aqfVar.k.I * 0.14f);
                if (floatValue6 <= 0.0f) {
                    z = false;
                }
                aqfVar.D = z;
                aqfVar.a.invalidate();
                return;
            default:
                csf csfVar = (csf) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                csfVar.R = f2 * floatValue7;
                csfVar.S = f * floatValue7;
                return;
        }
    }
}
