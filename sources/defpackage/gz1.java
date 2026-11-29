package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.animation.DecelerateInterpolator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class gz1 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public gz1(Object obj, float f, float f2, byte b) {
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
                ChatActivityEnterView chatActivityEnterView = ((hz1) obj).d;
                chatActivityEnterView.H = f2 * floatValue;
                chatActivityEnterView.F2();
                chatActivityEnterView.R0.setTranslationX(f * floatValue);
                return;
            case 1:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                au4 au4Var = ((gn3) obj).a;
                au4Var.d = f2 * floatValue2;
                au4Var.i = f * floatValue2;
                return;
            case 2:
                c04 c04Var = (c04) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c04Var.L = floatValue3;
                c04Var.K = hm.R1(f2, f, floatValue3);
                c04Var.b.invalidate();
                return;
            case 3:
                w94 w94Var = (w94) obj;
                if (w94Var.h) {
                    DecelerateInterpolator decelerateInterpolator = vo.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    w94Var.d((f * animatedFraction) + f2, animatedFraction);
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
                photoViewer.D1.c.b(hm.R1(f, 0.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 5:
                jnc jncVar = (jnc) obj;
                jncVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float L = f2 + hm.L(28.0f);
                float L2 = f + hm.L(52.0f);
                float f4 = jncVar.E;
                jncVar.H = L - (L * f4);
                jncVar.I = L2 - (f4 * L2);
                jncVar.invalidate();
                return;
            case 6:
                seb sebVar = (seb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sebVar.r.setTranslationY(f2 * floatValue5);
                sebVar.r.b(f * floatValue5);
                return;
            case 7:
                dsc dscVar = (dsc) obj;
                float floatValue6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dscVar.A = (f2 * floatValue6) + dscVar.g();
                dscVar.B = (f * floatValue6) + (dscVar.k.F * 0.14f);
                if (floatValue6 > 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                dscVar.D = z;
                dscVar.a.invalidate();
                return;
            default:
                euc eucVar = (euc) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eucVar.O = f2 * floatValue7;
                eucVar.P = f * floatValue7;
                return;
        }
    }
}
