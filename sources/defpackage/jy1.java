package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class jy1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public jy1(Object obj, float f, float f2, byte b) {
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
                ChatActivityEnterView chatActivityEnterView = ((ky1) obj).d;
                chatActivityEnterView.H = f2 * floatValue;
                chatActivityEnterView.B2();
                chatActivityEnterView.R0.setTranslationX(f * floatValue);
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vt4 vt4Var = ((jm3) obj).a;
                vt4Var.d = f2 * floatValue2;
                vt4Var.i = f * floatValue2;
                return;
            case 2:
                gz3 gz3Var = (gz3) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gz3Var.L = floatValue3;
                gz3Var.K = gl.S1(f2, f, floatValue3);
                gz3Var.b.invalidate();
                return;
            case 3:
                c94 c94Var = (c94) obj;
                if (c94Var.h) {
                    DecelerateInterpolator decelerateInterpolator = tn.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    c94Var.d((f * animatedFraction) + f2, animatedFraction);
                    return;
                }
                return;
            case 4:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.d9;
                CropAreaView cropAreaView = photoViewer.D1.b.a;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * f2;
                float f3 = photoViewer.Z5;
                cropAreaView.o0 = floatValue4;
                cropAreaView.p0 = ((photoViewer.d6 - f3) * photoViewer.k6) + f3;
                cropAreaView.q0 = 0.0f;
                cropAreaView.r0 = 0.0f;
                cropAreaView.invalidate();
                photoViewer.D1.c.b(gl.S1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 5:
                ymc ymcVar = (ymc) obj;
                ymcVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = f2 + gl.M(28.0f);
                float M2 = f + gl.M(52.0f);
                float f4 = ymcVar.E;
                ymcVar.H = M - (M * f4);
                ymcVar.I = M2 - (f4 * M2);
                ymcVar.invalidate();
                return;
            case 6:
                jeb jebVar = (jeb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jebVar.r.setTranslationY(f2 * floatValue5);
                jebVar.r.b(f * floatValue5);
                return;
            case 7:
                trc trcVar = (trc) obj;
                float floatValue6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                trcVar.A = (f2 * floatValue6) + trcVar.g();
                trcVar.B = (f * floatValue6) + (trcVar.k.F * 0.14f);
                if (floatValue6 > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                trcVar.D = z;
                trcVar.a.invalidate();
                return;
            default:
                utc utcVar = (utc) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                utcVar.O = f2 * floatValue7;
                utcVar.P = f * floatValue7;
                return;
        }
    }
}
