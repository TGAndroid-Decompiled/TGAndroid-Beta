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
                au4 au4Var = ((lm3) obj).a;
                au4Var.d = f2 * floatValue2;
                au4Var.i = f * floatValue2;
                return;
            case 2:
                jz3 jz3Var = (jz3) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jz3Var.L = floatValue3;
                jz3Var.K = hl.S1(f2, f, floatValue3);
                jz3Var.b.invalidate();
                return;
            case 3:
                e94 e94Var = (e94) obj;
                if (e94Var.h) {
                    DecelerateInterpolator decelerateInterpolator = un.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    e94Var.d((f * animatedFraction) + f2, animatedFraction);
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
                photoViewer.D1.c.b(hl.S1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 5:
                hoc hocVar = (hoc) obj;
                hocVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = f2 + hl.M(28.0f);
                float M2 = f + hl.M(52.0f);
                float f4 = hocVar.E;
                hocVar.H = M - (M * f4);
                hocVar.I = M2 - (f4 * M2);
                hocVar.invalidate();
                return;
            case 6:
                qfb qfbVar = (qfb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qfbVar.r.setTranslationY(f2 * floatValue5);
                qfbVar.r.b(f * floatValue5);
                return;
            case 7:
                dtc dtcVar = (dtc) obj;
                float floatValue6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dtcVar.A = (f2 * floatValue6) + dtcVar.g();
                dtcVar.B = (f * floatValue6) + (dtcVar.k.F * 0.14f);
                if (floatValue6 > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                dtcVar.D = z;
                dtcVar.a.invalidate();
                return;
            default:
                fvc fvcVar = (fvc) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fvcVar.O = f2 * floatValue7;
                fvcVar.P = f * floatValue7;
                return;
        }
    }
}
