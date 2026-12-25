package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class i12 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public i12(Object obj, float f, float f2, byte b) {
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
                ChatActivityEnterView chatActivityEnterView = ((j12) obj).d;
                chatActivityEnterView.K = f2 * floatValue;
                chatActivityEnterView.I2();
                chatActivityEnterView.U0.setTranslationX(f * floatValue);
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e25 e25Var = ((is3) obj).a;
                e25Var.d = f2 * floatValue2;
                e25Var.i = f * floatValue2;
                return;
            case 2:
                y54 y54Var = (y54) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y54Var.O = floatValue3;
                y54Var.N = cn.V1(f2, f, floatValue3);
                y54Var.b.invalidate();
                return;
            case 3:
                gg4 gg4Var = (gg4) obj;
                if (gg4Var.h) {
                    DecelerateInterpolator decelerateInterpolator = wp.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    gg4Var.d((f * animatedFraction) + f2, animatedFraction);
                    return;
                }
                return;
            case 4:
                ((q65) obj).w.a(cn.V1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 5:
                ci5 ci5Var = (ci5) obj;
                if (ci5Var.e == 2) {
                    ci5Var.o(true, (float) Math.exp((((Float) valueAnimator.getAnimatedValue()).floatValue() * (f - f2)) + f2));
                    return;
                }
                return;
            case 6:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                CropAreaView cropAreaView = photoViewer.G1.b.a;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * f2;
                float f3 = photoViewer.c6;
                cropAreaView.r0 = floatValue4;
                cropAreaView.s0 = ((photoViewer.g6 - f3) * photoViewer.n6) + f3;
                cropAreaView.t0 = 0.0f;
                cropAreaView.u0 = 0.0f;
                cropAreaView.invalidate();
                photoViewer.G1.c.b(cn.V1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 7:
                b6d b6dVar = (b6d) obj;
                b6dVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = f2 + cn.M(28.0f);
                float M2 = f + cn.M(52.0f);
                float f4 = b6dVar.H;
                b6dVar.K = M - (M * f4);
                b6dVar.L = M2 - (f4 * M2);
                b6dVar.invalidate();
                return;
            case 8:
                uub uubVar = (uub) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uubVar.r.setTranslationY(f2 * floatValue5);
                uubVar.r.b(f * floatValue5);
                return;
            case 9:
                cbd cbdVar = (cbd) obj;
                float floatValue6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cbdVar.A = (f2 * floatValue6) + cbdVar.p();
                cbdVar.B = (f * floatValue6) + (cbdVar.k.I * 0.14f);
                if (floatValue6 <= 0.0f) {
                    z = false;
                }
                cbdVar.D = z;
                cbdVar.a.invalidate();
                return;
            default:
                edd eddVar = (edd) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eddVar.R = f2 * floatValue7;
                eddVar.S = f * floatValue7;
                return;
        }
    }
}
