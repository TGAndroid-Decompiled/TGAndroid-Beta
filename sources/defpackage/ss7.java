package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.widget.TextView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.v;
public final class ss7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public ss7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ts7 ts7Var = (ts7) obj;
                ts7Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ts7Var.invalidate();
                return;
            case 1:
                fz7 fz7Var = (fz7) obj;
                fz7Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fz7Var.invalidate();
                return;
            case 2:
                uz7 uz7Var = (uz7) obj;
                uz7Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uz7Var.invalidate();
                return;
            case 3:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                passcodeActivity.w.setAlpha(floatValue);
                passcodeActivity.w.setTranslationY((1.0f - floatValue) * gl.M(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                return;
            case 4:
                l38 l38Var = ((e38) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l38Var.b0 = floatValue2;
                l38Var.h(floatValue2);
                return;
            case 5:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((ra8) obj).c;
                textViewArr[0].setAlpha(floatValue3);
                float f = 1.0f - floatValue3;
                textViewArr[0].setTranslationY((-gl.M(4.0f)) * f);
                textViewArr[1].setAlpha(f);
                textViewArr[1].setTranslationY(floatValue3 * gl.M(4.0f));
                return;
            case 6:
                ((jc8) obj).a();
                return;
            case 7:
                PhotoViewer photoViewer = ((sg8) obj).d;
                photoViewer.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.U1.invalidate();
                return;
            case 8:
                PhotoViewer photoViewer2 = ((sg8) obj).d;
                photoViewer2.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.U1.invalidate();
                return;
            case 9:
                ((PhotoViewer) ((ug8) obj).b).U1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 10:
                PhotoViewer photoViewer3 = ((v) obj).r;
                photoViewer3.l6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.H0();
                return;
            case 11:
                ((ih8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                oi8 oi8Var = (oi8) obj;
                oi8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oi8Var.f();
                return;
            case 13:
                aj8 aj8Var = (aj8) obj;
                aj8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aj8Var.invalidate();
                return;
            case 14:
                ln2 ln2Var = (ln2) obj;
                ln2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ln2Var.invalidate();
                return;
            case 15:
                bp8 bp8Var = (bp8) obj;
                bp8Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bp8Var.f.invalidate();
                zo8 zo8Var = bp8Var.h;
                if (zo8Var != null) {
                    zo8Var.invalidate();
                    return;
                }
                return;
            case 16:
                wq8 wq8Var = (wq8) obj;
                wq8Var.getClass();
                wq8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wq8Var.e();
                return;
            case 17:
                vq8 vq8Var = (vq8) obj;
                vq8Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vq8Var.invalidate();
                return;
            case 18:
                jpc jpcVar = (jpc) obj;
                jpcVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = (gl.q.x - gl.M(36.0f)) - gl.M(52.0f);
                ss8 ss8Var = jpcVar.c;
                ss8Var.getLayoutParams().width = gl.M(52.0f) + ((int) (M * jpcVar.F));
                ss8Var.requestLayout();
                return;
            case 19:
                ((pu8) obj).G.a.invalidate();
                return;
            case 20:
                ProfileActivity profileActivity = ((vv8) obj).y2;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.I3();
                return;
            case 21:
                mw8 mw8Var = (mw8) obj;
                float[] fArr = mw8Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                mw8Var.G = animatedFraction;
                mw8Var.e(true, gl.T1(animatedFraction, fArr));
                return;
            case 22:
                nw8 nw8Var = (nw8) obj;
                float T1 = gl.T1(valueAnimator.getAnimatedFraction(), nw8Var.e);
                ProfileActivity profileActivity2 = nw8Var.n;
                oqa oqaVar = profileActivity2.U0;
                if (oqaVar != null && !profileActivity2.q2) {
                    float f2 = 1.0f - T1;
                    oqaVar.setScaleX(f2);
                    profileActivity2.U0.setScaleY(f2);
                    profileActivity2.U0.setAlpha(f2);
                }
                nw8Var.setScaleX(T1);
                nw8Var.setScaleY(T1);
                nw8Var.setAlpha(T1);
                return;
            case 23:
                ox8 ox8Var = (ox8) obj;
                ox8Var.I.E = gl.S1(ox8Var.K, 0.0f, valueAnimator.getAnimatedFraction());
                return;
            case 24:
                vz8 vz8Var = (vz8) obj;
                vz8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vz8Var.b();
                return;
            case 25:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.t0;
                xu8 xu8Var = profileStoriesView.h;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.H = floatValue4;
                xu8Var.S = floatValue4;
                xu8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 26:
                e29 e29Var = (e29) obj;
                e29Var.E = gl.T1(valueAnimator.getAnimatedFraction(), e29Var.F);
                e29Var.h.setTextColor(yn2.f(e29Var.E, zsb.w0(null, zsb.z6, false), zsb.w0(null, zsb.q6, false)));
                return;
            case 27:
                x39 x39Var = (x39) obj;
                x39Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x39Var.invalidate();
                return;
            case 28:
                ((g49) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                r79 r79Var = (r79) obj;
                r79Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r79Var.invalidate();
                return;
        }
    }
}
