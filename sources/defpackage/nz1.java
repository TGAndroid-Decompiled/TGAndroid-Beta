package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class nz1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public nz1(Object obj, float f, float f2, byte b) {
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
                ChatActivityEnterView chatActivityEnterView = ((oz1) obj).d;
                chatActivityEnterView.H = f2 * floatValue;
                chatActivityEnterView.z2();
                chatActivityEnterView.R0.setTranslationX(f * floatValue);
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ew4 ew4Var = ((co3) obj).a;
                ew4Var.d = f2 * floatValue2;
                ew4Var.i = f * floatValue2;
                return;
            case 2:
                f14 f14Var = (f14) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f14Var.L = floatValue3;
                f14Var.K = ul.T1(f2, f, floatValue3);
                f14Var.b.invalidate();
                return;
            case 3:
                xa4 xa4Var = (xa4) obj;
                if (xa4Var.h) {
                    DecelerateInterpolator decelerateInterpolator = no.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    xa4Var.d((f * animatedFraction) + f2, animatedFraction);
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
                photoViewer.D1.c.b(ul.T1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 5:
                gsc gscVar = (gsc) obj;
                gscVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = f2 + ul.M(28.0f);
                float M2 = f + ul.M(52.0f);
                float f4 = gscVar.E;
                gscVar.H = M - (M * f4);
                gscVar.I = M2 - (f4 * M2);
                gscVar.invalidate();
                return;
            case 6:
                kjb kjbVar = (kjb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kjbVar.r.setTranslationY(f2 * floatValue5);
                kjbVar.r.b(f * floatValue5);
                return;
            case 7:
                axc axcVar = (axc) obj;
                float floatValue6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                axcVar.A = (f2 * floatValue6) + axcVar.g();
                axcVar.B = (f * floatValue6) + (axcVar.k.F * 0.14f);
                if (floatValue6 > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                axcVar.D = z;
                axcVar.a.invalidate();
                return;
            default:
                dzc dzcVar = (dzc) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dzcVar.O = f2 * floatValue7;
                dzcVar.P = f * floatValue7;
                return;
        }
    }
}
