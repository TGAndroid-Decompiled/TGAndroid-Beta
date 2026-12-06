package defpackage;

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.Components.Crop.CropAreaView;
import org.telegram.ui.PhotoViewer;
public final class mg8 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final PhotoViewer b;

    public mg8(PhotoViewer photoViewer, byte b) {
        this.a = b;
        this.b = photoViewer;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        PhotoViewer photoViewer = this.b;
        switch (b) {
            case 0:
                Drawable[] drawableArr = PhotoViewer.e9;
                photoViewer.i3.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 1:
                Drawable[] drawableArr2 = PhotoViewer.e9;
                CropAreaView cropAreaView = photoViewer.D1.b.a;
                float T1 = ul.T1(photoViewer.Z5, photoViewer.d6, photoViewer.k6);
                float T12 = ul.T1(photoViewer.W5, photoViewer.b6, photoViewer.k6);
                float T13 = ul.T1(photoViewer.X5, photoViewer.c6, photoViewer.k6);
                cropAreaView.o0 = 0.0f;
                cropAreaView.p0 = T1;
                cropAreaView.q0 = T12;
                cropAreaView.r0 = T13;
                cropAreaView.invalidate();
                return;
            case 2:
                Drawable[] drawableArr3 = PhotoViewer.e9;
                photoViewer.M1.p0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 3:
                Drawable[] drawableArr4 = PhotoViewer.e9;
                photoViewer.M1.setOffsetTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 4:
                Drawable[] drawableArr5 = PhotoViewer.e9;
                photoViewer.D2();
                return;
            case 5:
                Drawable[] drawableArr6 = PhotoViewer.e9;
                photoViewer.l6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 6:
                Drawable[] drawableArr7 = PhotoViewer.e9;
                zi8 zi8Var = photoViewer.M1;
                if (zi8Var != null) {
                    zi8Var.D0.invalidate();
                    return;
                }
                return;
            case 7:
                Drawable[] drawableArr8 = PhotoViewer.e9;
                photoViewer.M1.p0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 8:
                Drawable[] drawableArr9 = PhotoViewer.e9;
                photoViewer.M1.setOffsetTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 9:
                Drawable[] drawableArr10 = PhotoViewer.e9;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.Y5 = floatValue;
                zi8 zi8Var2 = photoViewer.M1;
                if (zi8Var2 != null && Math.abs(floatValue - zi8Var2.x1) > 0.1f) {
                    zi8Var2.x1 = floatValue;
                    zi8Var2.r0(zi8Var2.i0, zi8Var2.j0, zi8Var2.k0, zi8Var2.n0, zi8Var2.o0);
                }
                photoViewer.f0.invalidate();
                return;
            case 10:
                Drawable[] drawableArr11 = PhotoViewer.e9;
                photoViewer.l6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.H0();
                return;
            case 11:
                Drawable[] drawableArr12 = PhotoViewer.e9;
                photoViewer.l6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 12:
                Drawable[] drawableArr13 = PhotoViewer.e9;
                photoViewer.l6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
            case 13:
                Drawable[] drawableArr14 = PhotoViewer.e9;
                photoViewer.X0[0].e(1, ((Float) valueAnimator.getAnimatedValue()).floatValue(), false);
                return;
            default:
                Drawable[] drawableArr15 = PhotoViewer.e9;
                photoViewer.l6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                return;
        }
    }
}
