package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class m02 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public m02(Object obj, float f, float f2, byte b) {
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
                ChatActivityEnterView chatActivityEnterView = ((n02) obj).d;
                chatActivityEnterView.K = f2 * floatValue;
                chatActivityEnterView.C2();
                chatActivityEnterView.U0.setTranslationX(f * floatValue);
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b15 b15Var = ((gr3) obj).a;
                b15Var.d = f2 * floatValue2;
                b15Var.i = f * floatValue2;
                return;
            case 2:
                t44 t44Var = (t44) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t44Var.O = floatValue3;
                t44Var.N = cm.U1(f2, f, floatValue3);
                t44Var.b.invalidate();
                return;
            case 3:
                ef4 ef4Var = (ef4) obj;
                if (ef4Var.h) {
                    DecelerateInterpolator decelerateInterpolator = wo.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    ef4Var.d((f * animatedFraction) + f2, animatedFraction);
                    return;
                }
                return;
            case 4:
                ((m55) obj).w.a(cm.U1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 5:
                zg5 zg5Var = (zg5) obj;
                if (zg5Var.e == 2) {
                    zg5Var.o(true, (float) Math.exp((((Float) valueAnimator.getAnimatedValue()).floatValue() * (f - f2)) + f2));
                    return;
                }
                return;
            case 6:
                ((b68) obj).g(((Float) valueAnimator.getAnimatedValue()).floatValue(), f2, f);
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
                photoViewer.G1.c.b(cm.U1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 8:
                c5d c5dVar = (c5d) obj;
                c5dVar.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = f2 + cm.M(28.0f);
                float M2 = f + cm.M(52.0f);
                float f4 = c5dVar.H;
                c5dVar.K = M - (M * f4);
                c5dVar.L = M2 - (f4 * M2);
                c5dVar.invalidate();
                return;
            case 9:
                qtb qtbVar = (qtb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qtbVar.r.setTranslationY(f2 * floatValue5);
                qtbVar.r.b(f * floatValue5);
                return;
            case 10:
                aad aadVar = (aad) obj;
                float floatValue6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aadVar.A = (f2 * floatValue6) + aadVar.p();
                aadVar.B = (f * floatValue6) + (aadVar.k.I * 0.14f);
                if (floatValue6 <= 0.0f) {
                    z = false;
                }
                aadVar.D = z;
                aadVar.a.invalidate();
                return;
            default:
                bcd bcdVar = (bcd) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bcdVar.R = f2 * floatValue7;
                bcdVar.S = f * floatValue7;
                return;
        }
    }
}
