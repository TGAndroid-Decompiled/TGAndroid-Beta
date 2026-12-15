package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class pi8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final PhotoViewer b;

    public pi8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.f9;
                photoViewer.i3.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.f9;
                CropAreaView cropAreaView = photoViewer.D1.b.a;
                float U1 = bm.U1(photoViewer.Z5, photoViewer.d6, photoViewer.k6);
                float U12 = bm.U1(photoViewer.W5, photoViewer.b6, photoViewer.k6);
                float U13 = bm.U1(photoViewer.X5, photoViewer.c6, photoViewer.k6);
                cropAreaView.o0 = 0.0f;
                cropAreaView.p0 = U1;
                cropAreaView.q0 = U12;
                cropAreaView.r0 = U13;
                cropAreaView.invalidate();
                return;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.f9;
                photoViewer.M1.p0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.f9;
                photoViewer.M1.setOffsetTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.f9;
                photoViewer.D2();
                return;
            case 5:
                Drawable[] drawableArr6 = PhotoViewer.f9;
                photoViewer.l6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 6:
                Drawable[] drawableArr7 = PhotoViewer.f9;
                bl8 bl8Var = photoViewer.M1;
                if (bl8Var != null) {
                    bl8Var.E0.invalidate();
                    return;
                }
                return;
            case 7:
                Drawable[] drawableArr8 = PhotoViewer.f9;
                photoViewer.M1.p0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 8:
                Drawable[] drawableArr9 = PhotoViewer.f9;
                photoViewer.M1.setOffsetTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 9:
                Drawable[] drawableArr10 = PhotoViewer.f9;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.Y5 = floatValue;
                bl8 bl8Var2 = photoViewer.M1;
                if (bl8Var2 != null && Math.abs(floatValue - bl8Var2.y1) > 0.1f) {
                    bl8Var2.y1 = floatValue;
                    bl8Var2.r0(bl8Var2.j0, bl8Var2.k0, bl8Var2.l0, bl8Var2.o0, bl8Var2.p0);
                }
                photoViewer.f0.invalidate();
                return;
            case 10:
                Drawable[] drawableArr11 = PhotoViewer.f9;
                photoViewer.l6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.H0();
                return;
            case 11:
                Drawable[] drawableArr12 = PhotoViewer.f9;
                photoViewer.l6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 12:
                Drawable[] drawableArr13 = PhotoViewer.f9;
                photoViewer.l6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 13:
                Drawable[] drawableArr14 = PhotoViewer.f9;
                photoViewer.X0[0].e(1, ((Float) valueAnimator.getAnimatedValue()).floatValue(), false);
                return;
            default:
                Drawable[] drawableArr15 = PhotoViewer.f9;
                photoViewer.l6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
