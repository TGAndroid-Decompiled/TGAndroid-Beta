package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.v;
public final class qg6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public qg6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                int i = LimitPreviewView.s0;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (floatValue < 0.5f) {
                    f = (floatValue / 0.5f) * (-7.0f);
                } else {
                    f = (1.0f - ((floatValue - 0.5f) / 0.5f)) * (-7.0f);
                }
                limitPreviewView.f0 = f;
                return;
            case 1:
                zl6 zl6Var = (zl6) obj;
                zl6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zl6Var.invalidateSelf();
                return;
            case 2:
                yk8 yk8Var = (yk8) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yk8Var.c.setAlpha(floatValue2);
                yk8Var.a.setAlpha(cn.V1(0.0f, 0.5f, floatValue2));
                yk8Var.invalidate();
                return;
            case 3:
                ((um6) obj).invalidate();
                return;
            case 4:
                nm6 nm6Var = (nm6) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = nm6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (cn.V1(nm6Var.f, 1.0f, floatValue3) * 255.0f));
                    nm6Var.h.invalidate();
                    return;
                }
                return;
            case 5:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nm6 nm6Var2 = (nm6) ((qo4) obj).b;
                Drawable drawable2 = nm6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (cn.V1(1.0f, nm6Var2.f, floatValue4) * 255.0f));
                    nm6Var2.h.invalidate();
                    return;
                }
                return;
            case 6:
                ((bq6) obj).D0();
                return;
            case 7:
                ((es8) obj).O.i0.invalidate();
                return;
            case 8:
                dk7 dk7Var = (dk7) obj;
                dk7Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dk7Var.invalidate();
                return;
            case 9:
                ((xw7) obj).invalidate();
                return;
            case 10:
                d48 d48Var = (d48) obj;
                d48Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                d48Var.invalidate();
                return;
            case 11:
                ta8 ta8Var = (ta8) obj;
                ta8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ta8Var.invalidate();
                return;
            case 12:
                ib8 ib8Var = (ib8) obj;
                ib8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ib8Var.invalidate();
                return;
            case 13:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                passcodeActivity.w.setAlpha(floatValue5);
                passcodeActivity.w.setTranslationY((1.0f - floatValue5) * cn.M(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                return;
            case 14:
                af8 af8Var = ((te8) obj).d;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                af8Var.e0 = floatValue6;
                af8Var.h(floatValue6);
                return;
            case 15:
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((gm8) obj).c;
                textViewArr[0].setAlpha(floatValue7);
                float f2 = 1.0f - floatValue7;
                textViewArr[0].setTranslationY((-cn.M(4.0f)) * f2);
                textViewArr[1].setAlpha(f2);
                textViewArr[1].setTranslationY(floatValue7 * cn.M(4.0f));
                return;
            case 16:
                ((yn8) obj).c();
                return;
            case 17:
                PhotoViewer photoViewer = ((hs8) obj).d;
                photoViewer.X1.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.X1.invalidate();
                return;
            case 18:
                PhotoViewer photoViewer2 = ((hs8) obj).d;
                photoViewer2.X1.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.X1.invalidate();
                return;
            case 19:
                ((PhotoViewer) ((js8) obj).b).X1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 20:
                PhotoViewer photoViewer3 = ((v) obj).r;
                photoViewer3.o6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.I0();
                return;
            case 21:
                ((xs8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 22:
                cu8 cu8Var = (cu8) obj;
                cu8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cu8Var.f();
                return;
            case 23:
                nu8 nu8Var = (nu8) obj;
                nu8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nu8Var.invalidate();
                return;
            case 24:
                zq2 zq2Var = (zq2) obj;
                zq2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zq2Var.invalidate();
                return;
            case 25:
                r09 r09Var = (r09) obj;
                r09Var.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r09Var.n.invalidate();
                p09 p09Var = r09Var.r;
                if (p09Var != null) {
                    p09Var.invalidate();
                    return;
                }
                return;
            case 26:
                n29 n29Var = (n29) obj;
                n29Var.getClass();
                n29Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n29Var.e();
                return;
            case 27:
                m29 m29Var = (m29) obj;
                m29Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m29Var.invalidate();
                return;
            case 28:
                b6d b6dVar = (b6d) obj;
                b6dVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = (cn.q.x - cn.M(36.0f)) - cn.M(52.0f);
                i49 i49Var = b6dVar.c;
                i49Var.getLayoutParams().width = cn.M(52.0f) + ((int) (M * b6dVar.I));
                i49Var.requestLayout();
                return;
            default:
                ProfileActivity profileActivity = ((g69) obj).o2;
                RectF rectF = ProfileActivity.o7;
                profileActivity.g4();
                return;
        }
    }
}
