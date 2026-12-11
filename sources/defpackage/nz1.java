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
                hw4 hw4Var = ((eo3) obj).a;
                hw4Var.d = f2 * floatValue2;
                hw4Var.i = f * floatValue2;
                return;
            case 2:
                i14 i14Var = (i14) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i14Var.L = floatValue3;
                i14Var.K = am.U1(f2, f, floatValue3);
                i14Var.b.invalidate();
                return;
            case 3:
                ab4 ab4Var = (ab4) obj;
                if (ab4Var.h) {
                    DecelerateInterpolator decelerateInterpolator = uo.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    ab4Var.d((f * animatedFraction) + f2, animatedFraction);
                    return;
                }
                return;
            case 4:
                ((q05) obj).w.a(am.U1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 5:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                CropAreaView cropAreaView = photoViewer.D1.b.a;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * f2;
                float f3 = photoViewer.Z5;
                cropAreaView.o0 = floatValue4;
                cropAreaView.p0 = ((photoViewer.d6 - f3) * photoViewer.k6) + f3;
                cropAreaView.q0 = 0.0f;
                cropAreaView.r0 = 0.0f;
                cropAreaView.invalidate();
                photoViewer.D1.c.b(am.U1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 6:
                psc pscVar = (psc) obj;
                pscVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = f2 + am.M(28.0f);
                float M2 = f + am.M(52.0f);
                float f4 = pscVar.E;
                pscVar.H = M - (M * f4);
                pscVar.I = M2 - (f4 * M2);
                pscVar.invalidate();
                return;
            case 7:
                bkb bkbVar = (bkb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bkbVar.r.setTranslationY(f2 * floatValue5);
                bkbVar.r.b(f * floatValue5);
                return;
            case 8:
                kxc kxcVar = (kxc) obj;
                float floatValue6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kxcVar.A = (f2 * floatValue6) + kxcVar.g();
                kxcVar.B = (f * floatValue6) + (kxcVar.k.F * 0.14f);
                if (floatValue6 > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                kxcVar.D = z;
                kxcVar.a.invalidate();
                return;
            default:
                nzc nzcVar = (nzc) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nzcVar.O = f2 * floatValue7;
                nzcVar.P = f * floatValue7;
                return;
        }
    }
}
