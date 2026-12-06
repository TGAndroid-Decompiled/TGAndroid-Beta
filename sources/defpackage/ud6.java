package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.v;
public final class ud6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public ud6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yd6 yd6Var = (yd6) ((xw4) obj).b;
                Drawable drawable = yd6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (ul.T1(1.0f, yd6Var.f, floatValue) * 255.0f));
                    yd6Var.h.invalidate();
                    return;
                }
                return;
            case 1:
                ((lh6) obj).v0();
                return;
            case 2:
                ((yi8) obj).L.f0.invalidate();
                return;
            case 3:
                ((fo7) obj).invalidate();
                return;
            case 4:
                gv7 gv7Var = (gv7) obj;
                gv7Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                gv7Var.invalidate();
                return;
            case 5:
                n18 n18Var = (n18) obj;
                n18Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n18Var.invalidate();
                return;
            case 6:
                c28 c28Var = (c28) obj;
                c28Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c28Var.invalidate();
                return;
            case 7:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                passcodeActivity.w.setAlpha(floatValue2);
                passcodeActivity.w.setTranslationY((1.0f - floatValue2) * ul.M(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                return;
            case 8:
                v58 v58Var = ((o58) obj).d;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v58Var.b0 = floatValue3;
                v58Var.h(floatValue3);
                return;
            case 9:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((ad8) obj).c;
                textViewArr[0].setAlpha(floatValue4);
                float f = 1.0f - floatValue4;
                textViewArr[0].setTranslationY((-ul.M(4.0f)) * f);
                textViewArr[1].setAlpha(f);
                textViewArr[1].setTranslationY(floatValue4 * ul.M(4.0f));
                return;
            case 10:
                ((se8) obj).a();
                return;
            case 11:
                PhotoViewer photoViewer = ((bj8) obj).d;
                photoViewer.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.U1.invalidate();
                return;
            case 12:
                PhotoViewer photoViewer2 = ((bj8) obj).d;
                photoViewer2.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.U1.invalidate();
                return;
            case 13:
                ((PhotoViewer) ((dj8) obj).b).U1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 14:
                PhotoViewer photoViewer3 = ((v) obj).r;
                photoViewer3.l6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.H0();
                return;
            case 15:
                ((rj8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 16:
                xk8 xk8Var = (xk8) obj;
                xk8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xk8Var.f();
                return;
            case 17:
                il8 il8Var = (il8) obj;
                il8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                il8Var.invalidate();
                return;
            case 18:
                do2 do2Var = (do2) obj;
                do2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                do2Var.invalidate();
                return;
            case 19:
                kr8 kr8Var = (kr8) obj;
                kr8Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kr8Var.f.invalidate();
                ir8 ir8Var = kr8Var.h;
                if (ir8Var != null) {
                    ir8Var.invalidate();
                    return;
                }
                return;
            case 20:
                ft8 ft8Var = (ft8) obj;
                ft8Var.getClass();
                ft8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ft8Var.e();
                return;
            case 21:
                et8 et8Var = (et8) obj;
                et8Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                et8Var.invalidate();
                return;
            case 22:
                gsc gscVar = (gsc) obj;
                gscVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = (ul.q.x - ul.M(36.0f)) - ul.M(52.0f);
                av8 av8Var = gscVar.c;
                av8Var.getLayoutParams().width = ul.M(52.0f) + ((int) (M * gscVar.F));
                av8Var.requestLayout();
                return;
            case 23:
                ProfileActivity profileActivity = ((vw8) obj).D2;
                RectF rectF = ProfileActivity.s7;
                profileActivity.T3();
                return;
            case 24:
                ((yw8) obj).G.a.invalidate();
                return;
            case 25:
                wy8 wy8Var = (wy8) obj;
                float[] fArr = wy8Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                wy8Var.G = animatedFraction;
                wy8Var.e(true, ul.U1(animatedFraction, fArr));
                return;
            case 26:
                xy8 xy8Var = (xy8) obj;
                float U1 = ul.U1(valueAnimator.getAnimatedFraction(), xy8Var.e);
                ProfileActivity profileActivity2 = xy8Var.n;
                hta htaVar = profileActivity2.U0;
                if (htaVar != null && !profileActivity2.q2) {
                    float f2 = 1.0f - U1;
                    htaVar.setScaleX(f2);
                    profileActivity2.U0.setScaleY(f2);
                    profileActivity2.U0.setAlpha(f2);
                }
                xy8Var.setScaleX(U1);
                xy8Var.setScaleY(U1);
                xy8Var.setAlpha(U1);
                return;
            case 27:
                b09 b09Var = (b09) obj;
                b09Var.I.E = ul.T1(b09Var.K, 0.0f, valueAnimator.getAnimatedFraction());
                return;
            case 28:
                g29 g29Var = (g29) obj;
                g29Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g29Var.c();
                return;
            default:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.t0;
                gx8 gx8Var = profileStoriesView.h;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.H = floatValue5;
                gx8Var.S = floatValue5;
                gx8Var.invalidate();
                profileStoriesView.invalidate();
                return;
        }
    }
}
