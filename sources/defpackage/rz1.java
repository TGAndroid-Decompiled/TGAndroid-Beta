package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class rz1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public rz1(Object obj, float f, float f2, byte b) {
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
                ChatActivityEnterView chatActivityEnterView = ((sz1) obj).d;
                chatActivityEnterView.H = f2 * floatValue;
                chatActivityEnterView.z2();
                chatActivityEnterView.R0.setTranslationX(f * floatValue);
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jw4 jw4Var = ((fo3) obj).a;
                jw4Var.d = f2 * floatValue2;
                jw4Var.i = f * floatValue2;
                return;
            case 2:
                k14 k14Var = (k14) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k14Var.L = floatValue3;
                k14Var.K = bm.U1(f2, f, floatValue3);
                k14Var.b.invalidate();
                return;
            case 3:
                bb4 bb4Var = (bb4) obj;
                if (bb4Var.h) {
                    DecelerateInterpolator decelerateInterpolator = uo.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    bb4Var.d((f * animatedFraction) + f2, animatedFraction);
                    return;
                }
                return;
            case 4:
                ((q05) obj).w.a(bm.U1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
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
                photoViewer.D1.c.b(bm.U1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 6:
                ysc yscVar = (ysc) obj;
                yscVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = f2 + bm.M(28.0f);
                float M2 = f + bm.M(52.0f);
                float f4 = yscVar.E;
                yscVar.H = M - (M * f4);
                yscVar.I = M2 - (f4 * M2);
                yscVar.invalidate();
                return;
            case 7:
                gkb gkbVar = (gkb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gkbVar.r.setTranslationY(f2 * floatValue5);
                gkbVar.r.b(f * floatValue5);
                return;
            case 8:
                txc txcVar = (txc) obj;
                float floatValue6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                txcVar.A = (f2 * floatValue6) + txcVar.g();
                txcVar.B = (f * floatValue6) + (txcVar.k.F * 0.14f);
                if (floatValue6 > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                txcVar.D = z;
                txcVar.a.invalidate();
                return;
            default:
                vzc vzcVar = (vzc) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vzcVar.O = f2 * floatValue7;
                vzcVar.P = f * floatValue7;
                return;
        }
    }
}
