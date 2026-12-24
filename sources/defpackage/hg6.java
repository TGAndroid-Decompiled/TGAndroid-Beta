package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.v;
public final class hg6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public hg6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((wg6) obj).invalidate();
                return;
            case 1:
                pg6 pg6Var = (pg6) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = pg6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (bm.V1(pg6Var.f, 1.0f, floatValue) * 255.0f));
                    pg6Var.h.invalidate();
                    return;
                }
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pg6 pg6Var2 = (pg6) ((xx4) obj).b;
                Drawable drawable2 = pg6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (bm.V1(1.0f, pg6Var2.f, floatValue2) * 255.0f));
                    pg6Var2.h.invalidate();
                    return;
                }
                return;
            case 3:
                ((ck6) obj).w0();
                return;
            case 4:
                ((rm8) obj).L.f0.invalidate();
                return;
            case 5:
                re7 re7Var = (re7) obj;
                re7Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                re7Var.invalidate();
                return;
            case 6:
                ((dr7) obj).invalidate();
                return;
            case 7:
                fy7 fy7Var = (fy7) obj;
                fy7Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                fy7Var.invalidate();
                return;
            case 8:
                f58 f58Var = (f58) obj;
                f58Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f58Var.invalidate();
                return;
            case 9:
                v58 v58Var = (v58) obj;
                v58Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v58Var.invalidate();
                return;
            case 10:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                passcodeActivity.w.setAlpha(floatValue3);
                passcodeActivity.w.setTranslationY((1.0f - floatValue3) * bm.M(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                return;
            case 11:
                n98 n98Var = ((g98) obj).d;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n98Var.b0 = floatValue4;
                n98Var.h(floatValue4);
                return;
            case 12:
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((sg8) obj).c;
                textViewArr[0].setAlpha(floatValue5);
                float f = 1.0f - floatValue5;
                textViewArr[0].setTranslationY((-bm.M(4.0f)) * f);
                textViewArr[1].setAlpha(f);
                textViewArr[1].setTranslationY(floatValue5 * bm.M(4.0f));
                return;
            case 13:
                ((li8) obj).c();
                return;
            case 14:
                PhotoViewer photoViewer = ((um8) obj).d;
                photoViewer.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.U1.invalidate();
                return;
            case 15:
                PhotoViewer photoViewer2 = ((um8) obj).d;
                photoViewer2.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.U1.invalidate();
                return;
            case 16:
                ((PhotoViewer) ((wm8) obj).b).U1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 17:
                PhotoViewer photoViewer3 = ((v) obj).r;
                photoViewer3.l6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.I0();
                return;
            case 18:
                ((ln8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 19:
                qo8 qo8Var = (qo8) obj;
                qo8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qo8Var.f();
                return;
            case 20:
                bp8 bp8Var = (bp8) obj;
                bp8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bp8Var.invalidate();
                return;
            case 21:
                so2 so2Var = (so2) obj;
                so2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                so2Var.invalidate();
                return;
            case 22:
                cv8 cv8Var = (cv8) obj;
                cv8Var.R = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv8Var.n.invalidate();
                av8 av8Var = cv8Var.r;
                if (av8Var != null) {
                    av8Var.invalidate();
                    return;
                }
                return;
            case 23:
                yw8 yw8Var = (yw8) obj;
                yw8Var.getClass();
                yw8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yw8Var.e();
                return;
            case 24:
                xw8 xw8Var = (xw8) obj;
                xw8Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xw8Var.invalidate();
                return;
            case 25:
                byc bycVar = (byc) obj;
                bycVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = (bm.q.x - bm.M(36.0f)) - bm.M(52.0f);
                qy8 qy8Var = bycVar.c;
                qy8Var.getLayoutParams().width = bm.M(52.0f) + ((int) (M * bycVar.F));
                qy8Var.requestLayout();
                return;
            case 26:
                ProfileActivity profileActivity = ((o09) obj).l2;
                RectF rectF = ProfileActivity.g7;
                profileActivity.W3();
                return;
            case 27:
                ((r09) obj).G.a.invalidate();
                return;
            case 28:
                p29 p29Var = (p29) obj;
                float[] fArr = p29Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                p29Var.G = animatedFraction;
                p29Var.e(true, bm.W1(animatedFraction, fArr));
                return;
            default:
                q29 q29Var = (q29) obj;
                float W1 = bm.W1(valueAnimator.getAnimatedFraction(), q29Var.e);
                ProfileActivity profileActivity2 = q29Var.n;
                kxa kxaVar = profileActivity2.U0;
                if (kxaVar != null && !profileActivity2.q2) {
                    float f2 = 1.0f - W1;
                    kxaVar.setScaleX(f2);
                    profileActivity2.U0.setScaleY(f2);
                    profileActivity2.U0.setAlpha(f2);
                }
                q29Var.setScaleX(W1);
                q29Var.setScaleY(W1);
                q29Var.setAlpha(W1);
                return;
        }
    }
}
