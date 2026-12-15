package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.v;
public final class vf6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public vf6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((kg6) obj).invalidate();
                return;
            case 1:
                dg6 dg6Var = (dg6) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = dg6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (bm.U1(dg6Var.f, 1.0f, floatValue) * 255.0f));
                    dg6Var.h.invalidate();
                    return;
                }
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dg6 dg6Var2 = (dg6) ((sx4) obj).b;
                Drawable drawable2 = dg6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (bm.U1(1.0f, dg6Var2.f, floatValue2) * 255.0f));
                    dg6Var2.h.invalidate();
                    return;
                }
                return;
            case 3:
                ((qj6) obj).w0();
                return;
            case 4:
                ((al8) obj).L.f0.invalidate();
                return;
            case 5:
                qd7 qd7Var = (qd7) obj;
                qd7Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qd7Var.invalidate();
                return;
            case 6:
                ((bq7) obj).invalidate();
                return;
            case 7:
                cx7 cx7Var = (cx7) obj;
                cx7Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                cx7Var.invalidate();
                return;
            case 8:
                q38 q38Var = (q38) obj;
                q38Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q38Var.invalidate();
                return;
            case 9:
                g48 g48Var = (g48) obj;
                g48Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g48Var.invalidate();
                return;
            case 10:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                passcodeActivity.w.setAlpha(floatValue3);
                passcodeActivity.w.setTranslationY((1.0f - floatValue3) * bm.M(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                return;
            case 11:
                w78 w78Var = ((p78) obj).d;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w78Var.b0 = floatValue4;
                w78Var.h(floatValue4);
                return;
            case 12:
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((ef8) obj).c;
                textViewArr[0].setAlpha(floatValue5);
                float f = 1.0f - floatValue5;
                textViewArr[0].setTranslationY((-bm.M(4.0f)) * f);
                textViewArr[1].setAlpha(f);
                textViewArr[1].setTranslationY(floatValue5 * bm.M(4.0f));
                return;
            case 13:
                ((wg8) obj).b();
                return;
            case 14:
                PhotoViewer photoViewer = ((dl8) obj).d;
                photoViewer.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.U1.invalidate();
                return;
            case 15:
                PhotoViewer photoViewer2 = ((dl8) obj).d;
                photoViewer2.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.U1.invalidate();
                return;
            case 16:
                ((PhotoViewer) ((fl8) obj).b).U1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 17:
                PhotoViewer photoViewer3 = ((v) obj).r;
                photoViewer3.l6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.H0();
                return;
            case 18:
                ((vl8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 19:
                an8 an8Var = (an8) obj;
                an8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                an8Var.f();
                return;
            case 20:
                ln8 ln8Var = (ln8) obj;
                ln8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ln8Var.invalidate();
                return;
            case 21:
                uo2 uo2Var = (uo2) obj;
                uo2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uo2Var.invalidate();
                return;
            case 22:
                lt8 lt8Var = (lt8) obj;
                lt8Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lt8Var.f.invalidate();
                jt8 jt8Var = lt8Var.h;
                if (jt8Var != null) {
                    jt8Var.invalidate();
                    return;
                }
                return;
            case 23:
                hv8 hv8Var = (hv8) obj;
                hv8Var.getClass();
                hv8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hv8Var.e();
                return;
            case 24:
                gv8 gv8Var = (gv8) obj;
                gv8Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gv8Var.invalidate();
                return;
            case 25:
                uuc uucVar = (uuc) obj;
                uucVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = (bm.q.x - bm.M(36.0f)) - bm.M(52.0f);
                bx8 bx8Var = uucVar.c;
                bx8Var.getLayoutParams().width = bm.M(52.0f) + ((int) (M * uucVar.F));
                bx8Var.requestLayout();
                return;
            case 26:
                ProfileActivity profileActivity = ((zy8) obj).D2;
                RectF rectF = ProfileActivity.s7;
                profileActivity.U3();
                return;
            case 27:
                ((cz8) obj).G.a.invalidate();
                return;
            case 28:
                d19 d19Var = (d19) obj;
                float[] fArr = d19Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                d19Var.G = animatedFraction;
                d19Var.e(true, bm.V1(animatedFraction, fArr));
                return;
            default:
                e19 e19Var = (e19) obj;
                float V1 = bm.V1(valueAnimator.getAnimatedFraction(), e19Var.e);
                ProfileActivity profileActivity2 = e19Var.n;
                lva lvaVar = profileActivity2.U0;
                if (lvaVar != null && !profileActivity2.q2) {
                    float f2 = 1.0f - V1;
                    lvaVar.setScaleX(f2);
                    profileActivity2.U0.setScaleY(f2);
                    profileActivity2.U0.setAlpha(f2);
                }
                e19Var.setScaleX(V1);
                e19Var.setScaleY(V1);
                e19Var.setAlpha(V1);
                return;
        }
    }
}
