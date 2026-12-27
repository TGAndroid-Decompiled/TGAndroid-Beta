package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class d12 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public d12(Object obj, float f, float f2, byte b) {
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
                ChatActivityEnterView chatActivityEnterView = ((e12) obj).d;
                chatActivityEnterView.K = f2 * floatValue;
                chatActivityEnterView.I2();
                chatActivityEnterView.U0.setTranslationX(f * floatValue);
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a25 a25Var = ((es3) obj).a;
                a25Var.d = f2 * floatValue2;
                a25Var.i = f * floatValue2;
                return;
            case 2:
                u54 u54Var = (u54) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u54Var.O = floatValue3;
                u54Var.N = an.V1(f2, f, floatValue3);
                u54Var.b.invalidate();
                return;
            case 3:
                bg4 bg4Var = (bg4) obj;
                if (bg4Var.h) {
                    DecelerateInterpolator decelerateInterpolator = up.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    bg4Var.d((f * animatedFraction) + f2, animatedFraction);
                    return;
                }
                return;
            case 4:
                ((n65) obj).w.a(an.V1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 5:
                xh5 xh5Var = (xh5) obj;
                if (xh5Var.e == 2) {
                    xh5Var.o(true, (float) Math.exp((((Float) valueAnimator.getAnimatedValue()).floatValue() * (f - f2)) + f2));
                    return;
                }
                return;
            case 6:
                ((l78) obj).g(((Float) valueAnimator.getAnimatedValue()).floatValue(), f2, f);
                return;
            case 7:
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
                photoViewer.G1.c.b(an.V1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 8:
                sqe sqeVar = (sqe) obj;
                sqeVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = f2 + an.M(28.0f);
                float M2 = f + an.M(52.0f);
                float f4 = sqeVar.H;
                sqeVar.K = M - (M * f4);
                sqeVar.L = M2 - (f4 * M2);
                sqeVar.invalidate();
                return;
            case 9:
                lvb lvbVar = (lvb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lvbVar.r.setTranslationY(f2 * floatValue5);
                lvbVar.r.b(f * floatValue5);
                return;
            case 10:
                tve tveVar = (tve) obj;
                float floatValue6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tveVar.A = (f2 * floatValue6) + tveVar.p();
                tveVar.B = (f * floatValue6) + (tveVar.k.I * 0.14f);
                if (floatValue6 <= 0.0f) {
                    z = false;
                }
                tveVar.D = z;
                tveVar.a.invalidate();
                return;
            default:
                vxe vxeVar = (vxe) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vxeVar.R = f2 * floatValue7;
                vxeVar.S = f * floatValue7;
                return;
        }
    }
}
