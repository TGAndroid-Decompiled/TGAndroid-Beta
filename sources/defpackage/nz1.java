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
        byte b = this.a;
        boolean z = true;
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
                uw4 uw4Var = ((ro3) obj).a;
                uw4Var.d = f2 * floatValue2;
                uw4Var.i = f * floatValue2;
                return;
            case 2:
                v14 v14Var = (v14) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v14Var.L = floatValue3;
                v14Var.K = bm.U1(f2, f, floatValue3);
                v14Var.b.invalidate();
                return;
            case 3:
                ob4 ob4Var = (ob4) obj;
                if (ob4Var.h) {
                    DecelerateInterpolator decelerateInterpolator = vo.a;
                    float animatedFraction = valueAnimator.getAnimatedFraction();
                    ob4Var.d((f * animatedFraction) + f2, animatedFraction);
                    return;
                }
                return;
            case 4:
                ((g15) obj).w.a(bm.U1(f2, f, ((Float) valueAnimator.getAnimatedValue()).floatValue()));
                return;
            case 5:
                dc5 dc5Var = (dc5) obj;
                if (dc5Var.e == 2) {
                    dc5Var.k(true, (float) Math.exp((((Float) valueAnimator.getAnimatedValue()).floatValue() * (f - f2)) + f2));
                    return;
                }
                return;
            case 6:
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
            case 7:
                iuc iucVar = (iuc) obj;
                iucVar.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float M = f2 + bm.M(28.0f);
                float M2 = f + bm.M(52.0f);
                float f4 = iucVar.E;
                iucVar.H = M - (M * f4);
                iucVar.I = M2 - (f4 * M2);
                iucVar.invalidate();
                return;
            case 8:
                nlb nlbVar = (nlb) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nlbVar.r.setTranslationY(f2 * floatValue5);
                nlbVar.r.b(f * floatValue5);
                return;
            case 9:
                dzc dzcVar = (dzc) obj;
                float floatValue6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dzcVar.A = (f2 * floatValue6) + dzcVar.p();
                dzcVar.B = (f * floatValue6) + (dzcVar.k.F * 0.14f);
                if (floatValue6 <= 0.0f) {
                    z = false;
                }
                dzcVar.D = z;
                dzcVar.a.invalidate();
                return;
            default:
                f1d f1dVar = (f1d) obj;
                float floatValue7 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f1dVar.O = f2 * floatValue7;
                f1dVar.P = f * floatValue7;
                return;
        }
    }
}
