package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.widget.TextView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.v;
public final class i08 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public i08(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                passcodeActivity.w.setAlpha(floatValue);
                passcodeActivity.w.setTranslationY((1.0f - floatValue) * gl.M(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                return;
            case 1:
                e18 e18Var = ((x08) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e18Var.b0 = floatValue2;
                e18Var.h(floatValue2);
                return;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((j88) obj).c;
                textViewArr[0].setAlpha(floatValue3);
                float f = 1.0f - floatValue3;
                textViewArr[0].setTranslationY((-gl.M(4.0f)) * f);
                textViewArr[1].setAlpha(f);
                textViewArr[1].setTranslationY(floatValue3 * gl.M(4.0f));
                return;
            case 3:
                PhotoViewer photoViewer = ((je8) obj).d;
                photoViewer.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.U1.invalidate();
                return;
            case 4:
                PhotoViewer photoViewer2 = ((je8) obj).d;
                photoViewer2.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.U1.invalidate();
                return;
            case 5:
                ((PhotoViewer) ((le8) obj).b).U1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 6:
                PhotoViewer photoViewer3 = ((v) obj).r;
                photoViewer3.l6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.H0();
                return;
            case 7:
                ((ze8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 8:
                fg8 fg8Var = (fg8) obj;
                fg8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fg8Var.f();
                return;
            case 9:
                qg8 qg8Var = (qg8) obj;
                qg8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qg8Var.invalidate();
                return;
            case 10:
                rm2 rm2Var = (rm2) obj;
                rm2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rm2Var.invalidate();
                return;
            case 11:
                rm8 rm8Var = (rm8) obj;
                rm8Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rm8Var.f.invalidate();
                pm8 pm8Var = rm8Var.h;
                if (pm8Var != null) {
                    pm8Var.invalidate();
                    return;
                }
                return;
            case 12:
                no8 no8Var = (no8) obj;
                no8Var.getClass();
                no8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                no8Var.e();
                return;
            case 13:
                mo8 mo8Var = (mo8) obj;
                mo8Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mo8Var.invalidate();
                return;
            case 14:
                ymc ymcVar = (ymc) obj;
                ymcVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = (gl.q.x - gl.M(36.0f)) - gl.M(52.0f);
                jq8 jq8Var = ymcVar.c;
                jq8Var.getLayoutParams().width = gl.M(52.0f) + ((int) (M * ymcVar.F));
                jq8Var.requestLayout();
                return;
            case 15:
                ((fs8) obj).G.a.invalidate();
                return;
            case 16:
                ProfileActivity profileActivity = ((mt8) obj).y2;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.I3();
                return;
            case 17:
                du8 du8Var = (du8) obj;
                float[] fArr = du8Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                du8Var.G = animatedFraction;
                du8Var.e(true, gl.T1(animatedFraction, fArr));
                return;
            case 18:
                eu8 eu8Var = (eu8) obj;
                float T1 = gl.T1(valueAnimator.getAnimatedFraction(), eu8Var.e);
                ProfileActivity profileActivity2 = eu8Var.n;
                doa doaVar = profileActivity2.U0;
                if (doaVar != null && !profileActivity2.q2) {
                    float f2 = 1.0f - T1;
                    doaVar.setScaleX(f2);
                    profileActivity2.U0.setScaleY(f2);
                    profileActivity2.U0.setAlpha(f2);
                }
                eu8Var.setScaleX(T1);
                eu8Var.setScaleY(T1);
                eu8Var.setAlpha(T1);
                return;
            case 19:
                fv8 fv8Var = (fv8) obj;
                fv8Var.I.E = gl.S1(fv8Var.K, 0.0f, valueAnimator.getAnimatedFraction());
                return;
            case 20:
                mx8 mx8Var = (mx8) obj;
                mx8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mx8Var.b();
                return;
            case 21:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.t0;
                ns8 ns8Var = profileStoriesView.h;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.H = floatValue4;
                ns8Var.S = floatValue4;
                ns8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 22:
                vz8 vz8Var = (vz8) obj;
                vz8Var.E = gl.T1(valueAnimator.getAnimatedFraction(), vz8Var.F);
                vz8Var.h.setTextColor(en2.f(vz8Var.E, pqb.w0(null, pqb.z6, false), pqb.w0(null, pqb.q6, false)));
                return;
            case 23:
                q19 q19Var = (q19) obj;
                q19Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q19Var.invalidate();
                return;
            case 24:
                ((z19) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 25:
                m59 m59Var = (m59) obj;
                m59Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m59Var.invalidate();
                return;
            case 26:
                w59 w59Var = (w59) obj;
                w59Var.getClass();
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w59Var.e.setAlpha(floatValue5);
                w59Var.h.setAlpha(1.0f - floatValue5);
                return;
            case 27:
                q69 q69Var = (q69) obj;
                q69Var.C0 = ((Float) q69Var.z0.getAnimatedValue()).floatValue();
                st stVar = q69Var.T;
                if (stVar != null) {
                    stVar.invalidate();
                }
                q69Var.invalidate();
                return;
            case 28:
                r53 r53Var = (r53) obj;
                r53Var.getClass();
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r53Var.setScaleX(floatValue6);
                r53Var.setScaleY(floatValue6);
                ((q69) r53Var.c).T.invalidate();
                return;
            default:
                ((yt2) obj).accept((Float) valueAnimator.getAnimatedValue());
                return;
        }
    }
}
