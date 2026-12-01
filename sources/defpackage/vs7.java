package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.widget.TextView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Stories.ProfileStoriesView;
import org.telegram.ui.v;
public final class vs7 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public vs7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ws7 ws7Var = (ws7) obj;
                ws7Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ws7Var.invalidate();
                return;
            case 1:
                iz7 iz7Var = (iz7) obj;
                iz7Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                iz7Var.invalidate();
                return;
            case 2:
                xz7 xz7Var = (xz7) obj;
                xz7Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xz7Var.invalidate();
                return;
            case 3:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                passcodeActivity.w.setAlpha(floatValue);
                passcodeActivity.w.setTranslationY((1.0f - floatValue) * gl.M(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                return;
            case 4:
                o38 o38Var = ((h38) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o38Var.b0 = floatValue2;
                o38Var.h(floatValue2);
                return;
            case 5:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((ua8) obj).c;
                textViewArr[0].setAlpha(floatValue3);
                float f = 1.0f - floatValue3;
                textViewArr[0].setTranslationY((-gl.M(4.0f)) * f);
                textViewArr[1].setAlpha(f);
                textViewArr[1].setTranslationY(floatValue3 * gl.M(4.0f));
                return;
            case 6:
                ((mc8) obj).a();
                return;
            case 7:
                PhotoViewer photoViewer = ((vg8) obj).d;
                photoViewer.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.U1.invalidate();
                return;
            case 8:
                PhotoViewer photoViewer2 = ((vg8) obj).d;
                photoViewer2.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.U1.invalidate();
                return;
            case 9:
                ((PhotoViewer) ((xg8) obj).b).U1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 10:
                PhotoViewer photoViewer3 = ((v) obj).r;
                photoViewer3.l6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.H0();
                return;
            case 11:
                ((lh8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 12:
                ri8 ri8Var = (ri8) obj;
                ri8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ri8Var.f();
                return;
            case 13:
                cj8 cj8Var = (cj8) obj;
                cj8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cj8Var.invalidate();
                return;
            case 14:
                ln2 ln2Var = (ln2) obj;
                ln2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ln2Var.invalidate();
                return;
            case 15:
                ep8 ep8Var = (ep8) obj;
                ep8Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ep8Var.f.invalidate();
                cp8 cp8Var = ep8Var.h;
                if (cp8Var != null) {
                    cp8Var.invalidate();
                    return;
                }
                return;
            case 16:
                zq8 zq8Var = (zq8) obj;
                zq8Var.getClass();
                zq8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zq8Var.e();
                return;
            case 17:
                yq8 yq8Var = (yq8) obj;
                yq8Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yq8Var.invalidate();
                return;
            case 18:
                mpc mpcVar = (mpc) obj;
                mpcVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = (gl.q.x - gl.M(36.0f)) - gl.M(52.0f);
                vs8 vs8Var = mpcVar.c;
                vs8Var.getLayoutParams().width = gl.M(52.0f) + ((int) (M * mpcVar.F));
                vs8Var.requestLayout();
                return;
            case 19:
                ((su8) obj).G.a.invalidate();
                return;
            case 20:
                ProfileActivity profileActivity = ((yv8) obj).y2;
                RectF rectF = ProfileActivity.Z6;
                profileActivity.I3();
                return;
            case 21:
                pw8 pw8Var = (pw8) obj;
                float[] fArr = pw8Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                pw8Var.G = animatedFraction;
                pw8Var.e(true, gl.T1(animatedFraction, fArr));
                return;
            case 22:
                qw8 qw8Var = (qw8) obj;
                float T1 = gl.T1(valueAnimator.getAnimatedFraction(), qw8Var.e);
                ProfileActivity profileActivity2 = qw8Var.n;
                rqa rqaVar = profileActivity2.U0;
                if (rqaVar != null && !profileActivity2.q2) {
                    float f2 = 1.0f - T1;
                    rqaVar.setScaleX(f2);
                    profileActivity2.U0.setScaleY(f2);
                    profileActivity2.U0.setAlpha(f2);
                }
                qw8Var.setScaleX(T1);
                qw8Var.setScaleY(T1);
                qw8Var.setAlpha(T1);
                return;
            case 23:
                rx8 rx8Var = (rx8) obj;
                rx8Var.I.E = gl.S1(rx8Var.K, 0.0f, valueAnimator.getAnimatedFraction());
                return;
            case 24:
                yz8 yz8Var = (yz8) obj;
                yz8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yz8Var.b();
                return;
            case 25:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.t0;
                av8 av8Var = profileStoriesView.h;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.H = floatValue4;
                av8Var.S = floatValue4;
                av8Var.invalidate();
                profileStoriesView.invalidate();
                return;
            case 26:
                h29 h29Var = (h29) obj;
                h29Var.E = gl.T1(valueAnimator.getAnimatedFraction(), h29Var.F);
                h29Var.h.setTextColor(yn2.f(h29Var.E, ctb.w0(null, ctb.z6, false), ctb.w0(null, ctb.q6, false)));
                return;
            case 27:
                a49 a49Var = (a49) obj;
                a49Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a49Var.invalidate();
                return;
            case 28:
                ((j49) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            default:
                u79 u79Var = (u79) obj;
                u79Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u79Var.invalidate();
                return;
        }
    }
}
