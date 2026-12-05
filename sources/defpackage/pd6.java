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
public final class pd6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public pd6(Object obj, byte b) {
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
                td6 td6Var = (td6) ((sw4) obj).b;
                Drawable drawable = td6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (pl.T1(1.0f, td6Var.f, floatValue) * 255.0f));
                    td6Var.h.invalidate();
                    return;
                }
                return;
            case 1:
                ((gh6) obj).v0();
                return;
            case 2:
                ((qi8) obj).L.f0.invalidate();
                return;
            case 3:
                ((zn7) obj).invalidate();
                return;
            case 4:
                zu7 zu7Var = (zu7) obj;
                zu7Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                zu7Var.invalidate();
                return;
            case 5:
                g18 g18Var = (g18) obj;
                g18Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g18Var.invalidate();
                return;
            case 6:
                v18 v18Var = (v18) obj;
                v18Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v18Var.invalidate();
                return;
            case 7:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                passcodeActivity.w.setAlpha(floatValue2);
                passcodeActivity.w.setTranslationY((1.0f - floatValue2) * pl.M(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                return;
            case 8:
                n58 n58Var = ((g58) obj).d;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n58Var.b0 = floatValue3;
                n58Var.h(floatValue3);
                return;
            case 9:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((tc8) obj).c;
                textViewArr[0].setAlpha(floatValue4);
                float f = 1.0f - floatValue4;
                textViewArr[0].setTranslationY((-pl.M(4.0f)) * f);
                textViewArr[1].setAlpha(f);
                textViewArr[1].setTranslationY(floatValue4 * pl.M(4.0f));
                return;
            case 10:
                ((le8) obj).a();
                return;
            case 11:
                PhotoViewer photoViewer = ((ti8) obj).d;
                photoViewer.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.U1.invalidate();
                return;
            case 12:
                PhotoViewer photoViewer2 = ((ti8) obj).d;
                photoViewer2.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.U1.invalidate();
                return;
            case 13:
                ((PhotoViewer) ((vi8) obj).b).U1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 14:
                PhotoViewer photoViewer3 = ((v) obj).r;
                photoViewer3.l6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.H0();
                return;
            case 15:
                ((jj8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 16:
                qk8 qk8Var = (qk8) obj;
                qk8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qk8Var.f();
                return;
            case 17:
                bl8 bl8Var = (bl8) obj;
                bl8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bl8Var.invalidate();
                return;
            case 18:
                zn2 zn2Var = (zn2) obj;
                zn2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zn2Var.invalidate();
                return;
            case 19:
                dr8 dr8Var = (dr8) obj;
                dr8Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dr8Var.f.invalidate();
                br8 br8Var = dr8Var.h;
                if (br8Var != null) {
                    br8Var.invalidate();
                    return;
                }
                return;
            case 20:
                ys8 ys8Var = (ys8) obj;
                ys8Var.getClass();
                ys8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ys8Var.e();
                return;
            case 21:
                xs8 xs8Var = (xs8) obj;
                xs8Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xs8Var.invalidate();
                return;
            case 22:
                yrc yrcVar = (yrc) obj;
                yrcVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = (pl.q.x - pl.M(36.0f)) - pl.M(52.0f);
                uu8 uu8Var = yrcVar.c;
                uu8Var.getLayoutParams().width = pl.M(52.0f) + ((int) (M * yrcVar.F));
                uu8Var.requestLayout();
                return;
            case 23:
                ((qw8) obj).G.a.invalidate();
                return;
            case 24:
                ProfileActivity profileActivity = ((wx8) obj).A2;
                RectF rectF = ProfileActivity.a7;
                profileActivity.J3();
                return;
            case 25:
                ny8 ny8Var = (ny8) obj;
                float[] fArr = ny8Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                ny8Var.G = animatedFraction;
                ny8Var.e(true, pl.U1(animatedFraction, fArr));
                return;
            case 26:
                oy8 oy8Var = (oy8) obj;
                float U1 = pl.U1(valueAnimator.getAnimatedFraction(), oy8Var.e);
                ProfileActivity profileActivity2 = oy8Var.n;
                usa usaVar = profileActivity2.U0;
                if (usaVar != null && !profileActivity2.q2) {
                    float f2 = 1.0f - U1;
                    usaVar.setScaleX(f2);
                    profileActivity2.U0.setScaleY(f2);
                    profileActivity2.U0.setAlpha(f2);
                }
                oy8Var.setScaleX(U1);
                oy8Var.setScaleY(U1);
                oy8Var.setAlpha(U1);
                return;
            case 27:
                rz8 rz8Var = (rz8) obj;
                rz8Var.I.E = pl.T1(rz8Var.K, 0.0f, valueAnimator.getAnimatedFraction());
                return;
            case 28:
                x19 x19Var = (x19) obj;
                x19Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x19Var.c();
                return;
            default:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.t0;
                yw8 yw8Var = profileStoriesView.h;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.H = floatValue5;
                yw8Var.S = floatValue5;
                yw8Var.invalidate();
                profileStoriesView.invalidate();
                return;
        }
    }
}
