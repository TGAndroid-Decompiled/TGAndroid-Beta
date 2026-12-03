package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.widget.TextView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.v;
public final class lt7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public lt7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mt7 mt7Var = (mt7) obj;
                mt7Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                mt7Var.invalidate();
                return;
            case 1:
                yz7 yz7Var = (yz7) obj;
                yz7Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yz7Var.invalidate();
                return;
            case 2:
                n08 n08Var = (n08) obj;
                n08Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n08Var.invalidate();
                return;
            case 3:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                passcodeActivity.w.setAlpha(floatValue);
                passcodeActivity.w.setTranslationY((1.0f - floatValue) * ol.M(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                return;
            case 4:
                d48 d48Var = ((w38) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d48Var.b0 = floatValue2;
                d48Var.h(floatValue2);
                return;
            case 5:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((kb8) obj).c;
                textViewArr[0].setAlpha(floatValue3);
                float f = 1.0f - floatValue3;
                textViewArr[0].setTranslationY((-ol.M(4.0f)) * f);
                textViewArr[1].setAlpha(f);
                textViewArr[1].setTranslationY(floatValue3 * ol.M(4.0f));
                return;
            case 6:
                ((cd8) obj).a();
                return;
            case 7:
                PhotoViewer photoViewer = ((lh8) obj).d;
                photoViewer.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.U1.invalidate();
                return;
            case 8:
                PhotoViewer photoViewer2 = ((lh8) obj).d;
                photoViewer2.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.U1.invalidate();
                return;
            case 9:
                ((PhotoViewer) ((nh8) obj).b).U1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 10:
                PhotoViewer photoViewer3 = ((v) obj).r;
                photoViewer3.l6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.H0();
                return;
            case 11:
                ((bi8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                hj8 hj8Var = (hj8) obj;
                hj8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hj8Var.f();
                return;
            case 13:
                tj8 tj8Var = (tj8) obj;
                tj8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tj8Var.invalidate();
                return;
            case 14:
                zn2 zn2Var = (zn2) obj;
                zn2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zn2Var.invalidate();
                return;
            case 15:
                tp8 tp8Var = (tp8) obj;
                tp8Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tp8Var.f.invalidate();
                rp8 rp8Var = tp8Var.h;
                if (rp8Var != null) {
                    rp8Var.invalidate();
                    return;
                }
                return;
            case 16:
                or8 or8Var = (or8) obj;
                or8Var.getClass();
                or8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                or8Var.e();
                return;
            case 17:
                nr8 nr8Var = (nr8) obj;
                nr8Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nr8Var.invalidate();
                return;
            case 18:
                jqc jqcVar = (jqc) obj;
                jqcVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = (ol.q.x - ol.M(36.0f)) - ol.M(52.0f);
                kt8 kt8Var = jqcVar.c;
                kt8Var.getLayoutParams().width = ol.M(52.0f) + ((int) (M * jqcVar.F));
                kt8Var.requestLayout();
                return;
            case 19:
                ((iv8) obj).G.a.invalidate();
                return;
            case 20:
                ProfileActivity profileActivity = ((pw8) obj).y2;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.J3();
                return;
            case 21:
                gx8 gx8Var = (gx8) obj;
                float[] fArr = gx8Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                gx8Var.G = animatedFraction;
                gx8Var.e(true, ol.T1(animatedFraction, fArr));
                return;
            case 22:
                hx8 hx8Var = (hx8) obj;
                float T1 = ol.T1(valueAnimator.getAnimatedFraction(), hx8Var.e);
                ProfileActivity profileActivity2 = hx8Var.n;
                hra hraVar = profileActivity2.U0;
                if (hraVar != null && !profileActivity2.q2) {
                    float f2 = 1.0f - T1;
                    hraVar.setScaleX(f2);
                    profileActivity2.U0.setScaleY(f2);
                    profileActivity2.U0.setAlpha(f2);
                }
                hx8Var.setScaleX(T1);
                hx8Var.setScaleY(T1);
                hx8Var.setAlpha(T1);
                return;
            case 23:
                iy8 iy8Var = (iy8) obj;
                iy8Var.I.E = ol.S1(iy8Var.K, 0.0f, valueAnimator.getAnimatedFraction());
                return;
            case 24:
                p09 p09Var = (p09) obj;
                p09Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p09Var.b();
                return;
            case 25:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.t0;
                qv8 qv8Var = profileStoriesView.h;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.H = floatValue4;
                qv8Var.S = floatValue4;
                qv8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 26:
                y29 y29Var = (y29) obj;
                y29Var.E = ol.T1(valueAnimator.getAnimatedFraction(), y29Var.F);
                y29Var.h.setTextColor(lo2.f(y29Var.E, wtb.w0(null, wtb.z6, false), wtb.w0(null, wtb.q6, false)));
                return;
            case 27:
                t49 t49Var = (t49) obj;
                t49Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t49Var.invalidate();
                return;
            case 28:
                ((b59) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                m89 m89Var = (m89) obj;
                m89Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m89Var.invalidate();
                return;
        }
    }
}
