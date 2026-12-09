package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.v;
public final class oe6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public oe6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pe6 pe6Var = (pe6) obj;
                pe6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pe6Var.invalidateSelf();
                return;
            case 1:
                wc8 wc8Var = (wc8) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wc8Var.c.setAlpha(floatValue);
                wc8Var.a.setAlpha(bm.U1(0.0f, 0.5f, floatValue));
                wc8Var.invalidate();
                return;
            case 2:
                ((kf6) obj).invalidate();
                return;
            case 3:
                df6 df6Var = (df6) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = df6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (bm.U1(df6Var.f, 1.0f, floatValue2) * 255.0f));
                    df6Var.h.invalidate();
                    return;
                }
                return;
            case 4:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                df6 df6Var2 = (df6) ((cx4) obj).b;
                Drawable drawable2 = df6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (bm.U1(1.0f, df6Var2.f, floatValue3) * 255.0f));
                    df6Var2.h.invalidate();
                    return;
                }
                return;
            case 5:
                ((qi6) obj).v0();
                return;
            case 6:
                ((dk8) obj).L.f0.invalidate();
                return;
            case 7:
                ((mp7) obj).invalidate();
                return;
            case 8:
                lw7 lw7Var = (lw7) obj;
                lw7Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                lw7Var.invalidate();
                return;
            case 9:
                t28 t28Var = (t28) obj;
                t28Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t28Var.invalidate();
                return;
            case 10:
                i38 i38Var = (i38) obj;
                i38Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i38Var.invalidate();
                return;
            case 11:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                passcodeActivity.w.setAlpha(floatValue4);
                passcodeActivity.w.setTranslationY((1.0f - floatValue4) * bm.M(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                return;
            case 12:
                b78 b78Var = ((u68) obj).d;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b78Var.b0 = floatValue5;
                b78Var.h(floatValue5);
                return;
            case 13:
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((fe8) obj).c;
                textViewArr[0].setAlpha(floatValue6);
                float f = 1.0f - floatValue6;
                textViewArr[0].setTranslationY((-bm.M(4.0f)) * f);
                textViewArr[1].setAlpha(f);
                textViewArr[1].setTranslationY(floatValue6 * bm.M(4.0f));
                return;
            case 14:
                ((xf8) obj).a();
                return;
            case 15:
                PhotoViewer photoViewer = ((gk8) obj).d;
                photoViewer.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.U1.invalidate();
                return;
            case 16:
                PhotoViewer photoViewer2 = ((gk8) obj).d;
                photoViewer2.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.U1.invalidate();
                return;
            case 17:
                ((PhotoViewer) ((ik8) obj).b).U1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 18:
                PhotoViewer photoViewer3 = ((v) obj).r;
                photoViewer3.l6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.H0();
                return;
            case 19:
                ((yk8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 20:
                em8 em8Var = (em8) obj;
                em8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                em8Var.f();
                return;
            case 21:
                pm8 pm8Var = (pm8) obj;
                pm8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pm8Var.invalidate();
                return;
            case 22:
                io2 io2Var = (io2) obj;
                io2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                io2Var.invalidate();
                return;
            case 23:
                ps8 ps8Var = (ps8) obj;
                ps8Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ps8Var.f.invalidate();
                ns8 ns8Var = ps8Var.h;
                if (ns8Var != null) {
                    ns8Var.invalidate();
                    return;
                }
                return;
            case 24:
                lu8 lu8Var = (lu8) obj;
                lu8Var.getClass();
                lu8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lu8Var.e();
                return;
            case 25:
                ku8 ku8Var = (ku8) obj;
                ku8Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ku8Var.invalidate();
                return;
            case 26:
                ysc yscVar = (ysc) obj;
                yscVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = (bm.q.x - bm.M(36.0f)) - bm.M(52.0f);
                fw8 fw8Var = yscVar.c;
                fw8Var.getLayoutParams().width = bm.M(52.0f) + ((int) (M * yscVar.F));
                fw8Var.requestLayout();
                return;
            case 27:
                ProfileActivity profileActivity = ((by8) obj).D2;
                RectF rectF = ProfileActivity.s7;
                profileActivity.T3();
                return;
            case 28:
                ((ey8) obj).G.a.invalidate();
                return;
            default:
                e09 e09Var = (e09) obj;
                float[] fArr = e09Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                e09Var.G = animatedFraction;
                e09Var.e(true, bm.V1(animatedFraction, fArr));
                return;
        }
    }
}
