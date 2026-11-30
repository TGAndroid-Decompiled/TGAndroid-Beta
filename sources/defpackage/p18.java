package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.widget.TextView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.v;
public final class p18 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public p18(Object obj, byte b) {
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
                passcodeActivity.w.setTranslationY((1.0f - floatValue) * hl.M(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                return;
            case 1:
                k28 k28Var = ((d28) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k28Var.b0 = floatValue2;
                k28Var.h(floatValue2);
                return;
            case 2:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((q98) obj).c;
                textViewArr[0].setAlpha(floatValue3);
                float f = 1.0f - floatValue3;
                textViewArr[0].setTranslationY((-hl.M(4.0f)) * f);
                textViewArr[1].setAlpha(f);
                textViewArr[1].setTranslationY(floatValue3 * hl.M(4.0f));
                return;
            case 3:
                PhotoViewer photoViewer = ((rf8) obj).d;
                photoViewer.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.U1.invalidate();
                return;
            case 4:
                PhotoViewer photoViewer2 = ((rf8) obj).d;
                photoViewer2.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.U1.invalidate();
                return;
            case 5:
                ((PhotoViewer) ((tf8) obj).b).U1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 6:
                PhotoViewer photoViewer3 = ((v) obj).r;
                photoViewer3.l6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.H0();
                return;
            case 7:
                ((hg8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 8:
                nh8 nh8Var = (nh8) obj;
                nh8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh8Var.f();
                return;
            case 9:
                yh8 yh8Var = (yh8) obj;
                yh8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yh8Var.invalidate();
                return;
            case 10:
                sm2 sm2Var = (sm2) obj;
                sm2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sm2Var.invalidate();
                return;
            case 11:
                zn8 zn8Var = (zn8) obj;
                zn8Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zn8Var.f.invalidate();
                xn8 xn8Var = zn8Var.h;
                if (xn8Var != null) {
                    xn8Var.invalidate();
                    return;
                }
                return;
            case 12:
                vp8 vp8Var = (vp8) obj;
                vp8Var.getClass();
                vp8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vp8Var.e();
                return;
            case 13:
                up8 up8Var = (up8) obj;
                up8Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                up8Var.invalidate();
                return;
            case 14:
                hoc hocVar = (hoc) obj;
                hocVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = (hl.q.x - hl.M(36.0f)) - hl.M(52.0f);
                rr8 rr8Var = hocVar.c;
                rr8Var.getLayoutParams().width = hl.M(52.0f) + ((int) (M * hocVar.F));
                rr8Var.requestLayout();
                return;
            case 15:
                ((ot8) obj).G.a.invalidate();
                return;
            case 16:
                ProfileActivity profileActivity = ((vu8) obj).y2;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.I3();
                return;
            case 17:
                mv8 mv8Var = (mv8) obj;
                float[] fArr = mv8Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                mv8Var.G = animatedFraction;
                mv8Var.e(true, hl.T1(animatedFraction, fArr));
                return;
            case 18:
                nv8 nv8Var = (nv8) obj;
                float T1 = hl.T1(valueAnimator.getAnimatedFraction(), nv8Var.e);
                ProfileActivity profileActivity2 = nv8Var.n;
                kpa kpaVar = profileActivity2.U0;
                if (kpaVar != null && !profileActivity2.q2) {
                    float f2 = 1.0f - T1;
                    kpaVar.setScaleX(f2);
                    profileActivity2.U0.setScaleY(f2);
                    profileActivity2.U0.setAlpha(f2);
                }
                nv8Var.setScaleX(T1);
                nv8Var.setScaleY(T1);
                nv8Var.setAlpha(T1);
                return;
            case 19:
                ow8 ow8Var = (ow8) obj;
                ow8Var.I.E = hl.S1(ow8Var.K, 0.0f, valueAnimator.getAnimatedFraction());
                return;
            case 20:
                vy8 vy8Var = (vy8) obj;
                vy8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vy8Var.b();
                return;
            case 21:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.t0;
                wt8 wt8Var = profileStoriesView.h;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.H = floatValue4;
                wt8Var.S = floatValue4;
                wt8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 22:
                e19 e19Var = (e19) obj;
                e19Var.E = hl.T1(valueAnimator.getAnimatedFraction(), e19Var.F);
                e19Var.h.setTextColor(fn2.f(e19Var.E, xrb.w0(null, xrb.z6, false), xrb.w0(null, xrb.q6, false)));
                return;
            case 23:
                x29 x29Var = (x29) obj;
                x29Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x29Var.invalidate();
                return;
            case 24:
                ((h39) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 25:
                s69 s69Var = (s69) obj;
                s69Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s69Var.invalidate();
                return;
            case 26:
                c79 c79Var = (c79) obj;
                c79Var.getClass();
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c79Var.e.setAlpha(floatValue5);
                c79Var.h.setAlpha(1.0f - floatValue5);
                return;
            case 27:
                w79 w79Var = (w79) obj;
                w79Var.C0 = ((Float) w79Var.z0.getAnimatedValue()).floatValue();
                st stVar = w79Var.T;
                if (stVar != null) {
                    stVar.invalidate();
                }
                w79Var.invalidate();
                return;
            case 28:
                t53 t53Var = (t53) obj;
                t53Var.getClass();
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t53Var.setScaleX(floatValue6);
                t53Var.setScaleY(floatValue6);
                ((w79) t53Var.c).T.invalidate();
                return;
            default:
                ((yt2) obj).accept((Float) valueAnimator.getAnimatedValue());
                return;
        }
    }
}
