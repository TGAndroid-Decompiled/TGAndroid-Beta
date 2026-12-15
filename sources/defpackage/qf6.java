package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.v;
public final class qf6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public qf6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fg6) obj).invalidate();
                return;
            case 1:
                yf6 yf6Var = (yf6) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = yf6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (bm.U1(yf6Var.f, 1.0f, floatValue) * 255.0f));
                    yf6Var.h.invalidate();
                    return;
                }
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yf6 yf6Var2 = (yf6) ((nx4) obj).b;
                Drawable drawable2 = yf6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (bm.U1(1.0f, yf6Var2.f, floatValue2) * 255.0f));
                    yf6Var2.h.invalidate();
                    return;
                }
                return;
            case 3:
                ((lj6) obj).w0();
                return;
            case 4:
                ((uk8) obj).L.f0.invalidate();
                return;
            case 5:
                kd7 kd7Var = (kd7) obj;
                kd7Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kd7Var.invalidate();
                return;
            case 6:
                ((vp7) obj).invalidate();
                return;
            case 7:
                ww7 ww7Var = (ww7) obj;
                ww7Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ww7Var.invalidate();
                return;
            case 8:
                j38 j38Var = (j38) obj;
                j38Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j38Var.invalidate();
                return;
            case 9:
                z38 z38Var = (z38) obj;
                z38Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z38Var.invalidate();
                return;
            case 10:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                passcodeActivity.w.setAlpha(floatValue3);
                passcodeActivity.w.setTranslationY((1.0f - floatValue3) * bm.M(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                return;
            case 11:
                q78 q78Var = ((j78) obj).d;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q78Var.b0 = floatValue4;
                q78Var.h(floatValue4);
                return;
            case 12:
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((ye8) obj).c;
                textViewArr[0].setAlpha(floatValue5);
                float f = 1.0f - floatValue5;
                textViewArr[0].setTranslationY((-bm.M(4.0f)) * f);
                textViewArr[1].setAlpha(f);
                textViewArr[1].setTranslationY(floatValue5 * bm.M(4.0f));
                return;
            case 13:
                ((qg8) obj).b();
                return;
            case 14:
                PhotoViewer photoViewer = ((xk8) obj).d;
                photoViewer.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.U1.invalidate();
                return;
            case 15:
                PhotoViewer photoViewer2 = ((xk8) obj).d;
                photoViewer2.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.U1.invalidate();
                return;
            case 16:
                ((PhotoViewer) ((zk8) obj).b).U1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 17:
                PhotoViewer photoViewer3 = ((v) obj).r;
                photoViewer3.l6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.H0();
                return;
            case 18:
                ((pl8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 19:
                um8 um8Var = (um8) obj;
                um8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                um8Var.f();
                return;
            case 20:
                fn8 fn8Var = (fn8) obj;
                fn8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fn8Var.invalidate();
                return;
            case 21:
                uo2 uo2Var = (uo2) obj;
                uo2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uo2Var.invalidate();
                return;
            case 22:
                ft8 ft8Var = (ft8) obj;
                ft8Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ft8Var.f.invalidate();
                dt8 dt8Var = ft8Var.h;
                if (dt8Var != null) {
                    dt8Var.invalidate();
                    return;
                }
                return;
            case 23:
                bv8 bv8Var = (bv8) obj;
                bv8Var.getClass();
                bv8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bv8Var.e();
                return;
            case 24:
                av8 av8Var = (av8) obj;
                av8Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                av8Var.invalidate();
                return;
            case 25:
                iuc iucVar = (iuc) obj;
                iucVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = (bm.q.x - bm.M(36.0f)) - bm.M(52.0f);
                vw8 vw8Var = iucVar.c;
                vw8Var.getLayoutParams().width = bm.M(52.0f) + ((int) (M * iucVar.F));
                vw8Var.requestLayout();
                return;
            case 26:
                ProfileActivity profileActivity = ((sy8) obj).D2;
                RectF rectF = ProfileActivity.s7;
                profileActivity.U3();
                return;
            case 27:
                ((vy8) obj).G.a.invalidate();
                return;
            case 28:
                x09 x09Var = (x09) obj;
                float[] fArr = x09Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                x09Var.G = animatedFraction;
                x09Var.e(true, bm.V1(animatedFraction, fArr));
                return;
            default:
                y09 y09Var = (y09) obj;
                float V1 = bm.V1(valueAnimator.getAnimatedFraction(), y09Var.e);
                ProfileActivity profileActivity2 = y09Var.n;
                fva fvaVar = profileActivity2.U0;
                if (fvaVar != null && !profileActivity2.q2) {
                    float f2 = 1.0f - V1;
                    fvaVar.setScaleX(f2);
                    profileActivity2.U0.setScaleY(f2);
                    profileActivity2.U0.setAlpha(f2);
                }
                y09Var.setScaleX(V1);
                y09Var.setScaleY(V1);
                y09Var.setAlpha(V1);
                return;
        }
    }
}
