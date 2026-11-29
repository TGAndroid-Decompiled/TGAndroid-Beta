package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.widget.TextView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.v;
public final class fx7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public fx7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ix7 ix7Var = (ix7) obj;
                ix7Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ix7Var.invalidate();
                return;
            case 1:
                xx7 xx7Var = (xx7) obj;
                xx7Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xx7Var.invalidate();
                return;
            case 2:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                passcodeActivity.w.setAlpha(floatValue);
                passcodeActivity.w.setTranslationY((1.0f - floatValue) * hm.L(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                return;
            case 3:
                o18 o18Var = ((h18) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o18Var.b0 = floatValue2;
                o18Var.h(floatValue2);
                return;
            case 4:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((u88) obj).c;
                textViewArr[0].setAlpha(floatValue3);
                float f = 1.0f - floatValue3;
                textViewArr[0].setTranslationY((-hm.L(4.0f)) * f);
                textViewArr[1].setAlpha(f);
                textViewArr[1].setTranslationY(floatValue3 * hm.L(4.0f));
                return;
            case 5:
                PhotoViewer photoViewer = ((te8) obj).d;
                photoViewer.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.U1.invalidate();
                return;
            case 6:
                PhotoViewer photoViewer2 = ((te8) obj).d;
                photoViewer2.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.U1.invalidate();
                return;
            case 7:
                ((PhotoViewer) ((ve8) obj).b).U1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 8:
                PhotoViewer photoViewer3 = ((v) obj).r;
                photoViewer3.l6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.H0();
                return;
            case 9:
                ((jf8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 10:
                og8 og8Var = (og8) obj;
                og8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                og8Var.f();
                return;
            case 11:
                zg8 zg8Var = (zg8) obj;
                zg8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zg8Var.invalidate();
                return;
            case 12:
                pn2 pn2Var = (pn2) obj;
                pn2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pn2Var.invalidate();
                return;
            case 13:
                an8 an8Var = (an8) obj;
                an8Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                an8Var.f.invalidate();
                ym8 ym8Var = an8Var.h;
                if (ym8Var != null) {
                    ym8Var.invalidate();
                    return;
                }
                return;
            case 14:
                wo8 wo8Var = (wo8) obj;
                wo8Var.getClass();
                wo8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wo8Var.e();
                return;
            case 15:
                vo8 vo8Var = (vo8) obj;
                vo8Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vo8Var.invalidate();
                return;
            case 16:
                jnc jncVar = (jnc) obj;
                jncVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int L = (hm.q.x - hm.L(36.0f)) - hm.L(52.0f);
                qq8 qq8Var = jncVar.c;
                qq8Var.getLayoutParams().width = hm.L(52.0f) + ((int) (L * jncVar.F));
                qq8Var.requestLayout();
                return;
            case 17:
                ((ps8) obj).G.a.invalidate();
                return;
            case 18:
                ProfileActivity profileActivity = ((vt8) obj).y2;
                RectF rectF = ProfileActivity.e7;
                profileActivity.M3();
                return;
            case 19:
                mu8 mu8Var = (mu8) obj;
                float[] fArr = mu8Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                mu8Var.G = animatedFraction;
                mu8Var.e(true, hm.S1(animatedFraction, fArr));
                return;
            case 20:
                nu8 nu8Var = (nu8) obj;
                float S1 = hm.S1(valueAnimator.getAnimatedFraction(), nu8Var.e);
                ProfileActivity profileActivity2 = nu8Var.n;
                moa moaVar = profileActivity2.U0;
                if (moaVar != null && !profileActivity2.q2) {
                    float f2 = 1.0f - S1;
                    moaVar.setScaleX(f2);
                    profileActivity2.U0.setScaleY(f2);
                    profileActivity2.U0.setAlpha(f2);
                }
                nu8Var.setScaleX(S1);
                nu8Var.setScaleY(S1);
                nu8Var.setAlpha(S1);
                return;
            case 21:
                ov8 ov8Var = (ov8) obj;
                ov8Var.I.E = hm.R1(ov8Var.K, 0.0f, valueAnimator.getAnimatedFraction());
                return;
            case 22:
                vx8 vx8Var = (vx8) obj;
                vx8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vx8Var.b();
                return;
            case 23:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.t0;
                xs8 xs8Var = profileStoriesView.h;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.H = floatValue4;
                xs8Var.S = floatValue4;
                xs8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 24:
                d09 d09Var = (d09) obj;
                d09Var.E = hm.S1(valueAnimator.getAnimatedFraction(), d09Var.F);
                d09Var.h.setTextColor(co2.f(d09Var.E, brb.w0(null, brb.z6, false), brb.w0(null, brb.q6, false)));
                return;
            case 25:
                y19 y19Var = (y19) obj;
                y19Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y19Var.invalidate();
                return;
            case 26:
                ((i29) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 27:
                t59 t59Var = (t59) obj;
                t59Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t59Var.invalidate();
                return;
            case 28:
                e69 e69Var = (e69) obj;
                e69Var.getClass();
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e69Var.e.setAlpha(floatValue5);
                e69Var.h.setAlpha(1.0f - floatValue5);
                return;
            default:
                x69 x69Var = (x69) obj;
                x69Var.C0 = ((Float) x69Var.z0.getAnimatedValue()).floatValue();
                su suVar = x69Var.T;
                if (suVar != null) {
                    suVar.invalidate();
                }
                x69Var.invalidate();
                return;
        }
    }
}
