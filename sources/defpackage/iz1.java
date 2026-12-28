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
        byte b = this.a;
        boolean z = true;
        float f = this.c;
        float f2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ChatActivityEnterView chatActivityEnterView = ((jz1) obj).d;
                chatActivityEnterView.K = f2 * floatValue;
                chatActivityEnterView.I2();
                chatActivityEnterView.U0.setTranslationX(f * floatValue);
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ay4 ay4Var = ((dp3) obj).a;
                ay4Var.d = f2 * floatValue2;
                ay4Var.i = f * floatValue2;
                return;
            case 2:
                q24 q24Var = (q24) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q24Var.O = floatValue3;
                q24Var.N = nm.V1(f2, f, floatValue3);
                q24Var.b.invalidate();
                return;
            case 3:
                lc4 lc4Var = (lc4) obj;
                if (lc4Var.h) {
                    DecelerateInterpolator decelerateInterpolator = hp.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    lc4Var.d((f * animatedFraction) + f2, animatedFraction);
                    return;
                }
                return;
            case 4:
                ((m25) obj).w.a(nm.V1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 5:
                td5 td5Var = (td5) obj;
                if (td5Var.e == 2) {
                    td5Var.o(true, (float) Math.exp((((Float) valueAnimator.getAnimatedValue()).floatValue() * (f - f2)) + f2));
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
                photoViewer.G1.c.b(nm.V1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 7:
                hhf hhfVar = (hhf) obj;
                hhfVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = f2 + nm.M(28.0f);
                float M2 = f + nm.M(52.0f);
                float f4 = hhfVar.H;
                hhfVar.K = M - (M * f4);
                hhfVar.L = M2 - (f4 * M2);
                hhfVar.invalidate();
                return;
            case 8:
                xjb xjbVar = (xjb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xjbVar.r.setTranslationY(f2 * floatValue5);
                xjbVar.r.b(f * floatValue5);
                return;
            case 9:
                gmf gmfVar = (gmf) obj;
                float floatValue6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gmfVar.A = (f2 * floatValue6) + gmfVar.p();
                gmfVar.B = (f * floatValue6) + (gmfVar.k.I * 0.14f);
                if (floatValue6 <= 0.0f) {
                    z = false;
                }
                gmfVar.D = z;
                gmfVar.a.invalidate();
                return;
            default:
                iof iofVar = (iof) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iofVar.R = f2 * floatValue7;
                iofVar.S = f * floatValue7;
                return;
        }
    }
}
