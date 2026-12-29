package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.s;
public final class na6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public na6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                int i = LimitPreviewView.s0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue < 0.5f) {
                    f = (floatValue / 0.5f) * (-7.0f);
                } else {
                    f = (1.0f - ((floatValue - 0.5f) / 0.5f)) * (-7.0f);
                }
                limitPreviewView.f0 = f;
                return;
            case 1:
                tf6 tf6Var = (tf6) obj;
                tf6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tf6Var.invalidateSelf();
                return;
            case 2:
                if8 if8Var = (if8) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if8Var.c.setAlpha(floatValue2);
                if8Var.a.setAlpha(nm.V1(0.0f, 0.5f, floatValue2));
                if8Var.invalidate();
                return;
            case 3:
                ((og6) obj).invalidate();
                return;
            case 4:
                hg6 hg6Var = (hg6) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = hg6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (nm.V1(hg6Var.f, 1.0f, floatValue3) * 255.0f));
                    hg6Var.h.invalidate();
                    return;
                }
                return;
            case 5:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hg6 hg6Var2 = (hg6) ((ui4) obj).b;
                Drawable drawable2 = hg6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (nm.V1(1.0f, hg6Var2.f, floatValue4) * 255.0f));
                    hg6Var2.h.invalidate();
                    return;
                }
                return;
            case 6:
                ((lk6) obj).D0();
                return;
            case 7:
                ((im8) obj).O.i0.invalidate();
                return;
            case 8:
                le7 le7Var = (le7) obj;
                le7Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                le7Var.invalidate();
                return;
            case 9:
                ((ir7) obj).invalidate();
                return;
            case 10:
                ny7 ny7Var = (ny7) obj;
                ny7Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ny7Var.invalidate();
                return;
            case 11:
                o58 o58Var = (o58) obj;
                o58Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o58Var.invalidate();
                return;
            case 12:
                c68 c68Var = (c68) obj;
                c68Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c68Var.invalidate();
                return;
            case 13:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                passcodeActivity.w.setAlpha(floatValue5);
                passcodeActivity.w.setTranslationY((1.0f - floatValue5) * nm.M(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                return;
            case 14:
                r98 r98Var = ((k98) obj).d;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r98Var.e0 = floatValue6;
                r98Var.h(floatValue6);
                return;
            case 15:
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((qg8) obj).c;
                textViewArr[0].setAlpha(floatValue7);
                float f2 = 1.0f - floatValue7;
                textViewArr[0].setTranslationY((-nm.M(4.0f)) * f2);
                textViewArr[1].setAlpha(f2);
                textViewArr[1].setTranslationY(floatValue7 * nm.M(4.0f));
                return;
            case 16:
                ((ei8) obj).c();
                return;
            case 17:
                PhotoViewer photoViewer = ((lm8) obj).d;
                photoViewer.X1.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.X1.invalidate();
                return;
            case 18:
                PhotoViewer photoViewer2 = ((lm8) obj).d;
                photoViewer2.X1.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.X1.invalidate();
                return;
            case 19:
                ((PhotoViewer) ((nm8) obj).b).X1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 20:
                PhotoViewer photoViewer3 = ((s) obj).r;
                photoViewer3.o6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.I0();
                return;
            case 21:
                ((an8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 22:
                go8 go8Var = (go8) obj;
                go8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                go8Var.f();
                return;
            case 23:
                ro8 ro8Var = (ro8) obj;
                ro8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ro8Var.invalidate();
                return;
            case 24:
                fo2 fo2Var = (fo2) obj;
                fo2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fo2Var.invalidate();
                return;
            case 25:
                uu8 uu8Var = (uu8) obj;
                uu8Var.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uu8Var.n.invalidate();
                su8 su8Var = uu8Var.r;
                if (su8Var != null) {
                    su8Var.invalidate();
                    return;
                }
                return;
            case 26:
                pw8 pw8Var = (pw8) obj;
                pw8Var.getClass();
                pw8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pw8Var.e();
                return;
            case 27:
                ow8 ow8Var = (ow8) obj;
                ow8Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ow8Var.invalidate();
                return;
            case 28:
                flf flfVar = (flf) obj;
                flfVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = (nm.q.x - nm.M(36.0f)) - nm.M(52.0f);
                gy8 gy8Var = flfVar.c;
                gy8Var.getLayoutParams().width = nm.M(52.0f) + ((int) (M * flfVar.I));
                gy8Var.requestLayout();
                return;
            default:
                ProfileActivity profileActivity = ((e09) obj).o2;
                RectF rectF = ProfileActivity.o7;
                profileActivity.g4();
                return;
        }
    }
}
