package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.widget.TextView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.v;
public final class mt7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public mt7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                nt7 nt7Var = (nt7) obj;
                nt7Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                nt7Var.invalidate();
                return;
            case 1:
                zz7 zz7Var = (zz7) obj;
                zz7Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zz7Var.invalidate();
                return;
            case 2:
                o08 o08Var = (o08) obj;
                o08Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o08Var.invalidate();
                return;
            case 3:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                passcodeActivity.w.setAlpha(floatValue);
                passcodeActivity.w.setTranslationY((1.0f - floatValue) * ol.M(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                return;
            case 4:
                e48 e48Var = ((x38) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e48Var.b0 = floatValue2;
                e48Var.h(floatValue2);
                return;
            case 5:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((lb8) obj).c;
                textViewArr[0].setAlpha(floatValue3);
                float f = 1.0f - floatValue3;
                textViewArr[0].setTranslationY((-ol.M(4.0f)) * f);
                textViewArr[1].setAlpha(f);
                textViewArr[1].setTranslationY(floatValue3 * ol.M(4.0f));
                return;
            case 6:
                ((dd8) obj).a();
                return;
            case 7:
                PhotoViewer photoViewer = ((mh8) obj).d;
                photoViewer.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.U1.invalidate();
                return;
            case 8:
                PhotoViewer photoViewer2 = ((mh8) obj).d;
                photoViewer2.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.U1.invalidate();
                return;
            case 9:
                ((PhotoViewer) ((oh8) obj).b).U1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 10:
                PhotoViewer photoViewer3 = ((v) obj).r;
                photoViewer3.l6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.H0();
                return;
            case 11:
                ((ci8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                ij8 ij8Var = (ij8) obj;
                ij8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ij8Var.f();
                return;
            case 13:
                uj8 uj8Var = (uj8) obj;
                uj8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uj8Var.invalidate();
                return;
            case 14:
                zn2 zn2Var = (zn2) obj;
                zn2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zn2Var.invalidate();
                return;
            case 15:
                up8 up8Var = (up8) obj;
                up8Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                up8Var.f.invalidate();
                sp8 sp8Var = up8Var.h;
                if (sp8Var != null) {
                    sp8Var.invalidate();
                    return;
                }
                return;
            case 16:
                pr8 pr8Var = (pr8) obj;
                pr8Var.getClass();
                pr8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pr8Var.e();
                return;
            case 17:
                or8 or8Var = (or8) obj;
                or8Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                or8Var.invalidate();
                return;
            case 18:
                kqc kqcVar = (kqc) obj;
                kqcVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = (ol.q.x - ol.M(36.0f)) - ol.M(52.0f);
                lt8 lt8Var = kqcVar.c;
                lt8Var.getLayoutParams().width = ol.M(52.0f) + ((int) (M * kqcVar.F));
                lt8Var.requestLayout();
                return;
            case 19:
                ((jv8) obj).G.a.invalidate();
                return;
            case 20:
                ProfileActivity profileActivity = ((qw8) obj).y2;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.J3();
                return;
            case 21:
                hx8 hx8Var = (hx8) obj;
                float[] fArr = hx8Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                hx8Var.G = animatedFraction;
                hx8Var.e(true, ol.T1(animatedFraction, fArr));
                return;
            case 22:
                ix8 ix8Var = (ix8) obj;
                float T1 = ol.T1(valueAnimator.getAnimatedFraction(), ix8Var.e);
                ProfileActivity profileActivity2 = ix8Var.n;
                ira iraVar = profileActivity2.U0;
                if (iraVar != null && !profileActivity2.q2) {
                    float f2 = 1.0f - T1;
                    iraVar.setScaleX(f2);
                    profileActivity2.U0.setScaleY(f2);
                    profileActivity2.U0.setAlpha(f2);
                }
                ix8Var.setScaleX(T1);
                ix8Var.setScaleY(T1);
                ix8Var.setAlpha(T1);
                return;
            case 23:
                jy8 jy8Var = (jy8) obj;
                jy8Var.I.E = ol.S1(jy8Var.K, 0.0f, valueAnimator.getAnimatedFraction());
                return;
            case 24:
                q09 q09Var = (q09) obj;
                q09Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q09Var.b();
                return;
            case 25:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.t0;
                rv8 rv8Var = profileStoriesView.h;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.H = floatValue4;
                rv8Var.S = floatValue4;
                rv8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 26:
                z29 z29Var = (z29) obj;
                z29Var.E = ol.T1(valueAnimator.getAnimatedFraction(), z29Var.F);
                z29Var.h.setTextColor(lo2.f(z29Var.E, xtb.w0(null, xtb.z6, false), xtb.w0(null, xtb.q6, false)));
                return;
            case 27:
                u49 u49Var = (u49) obj;
                u49Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u49Var.invalidate();
                return;
            case 28:
                ((c59) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                n89 n89Var = (n89) obj;
                n89Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n89Var.invalidate();
                return;
        }
    }
}
