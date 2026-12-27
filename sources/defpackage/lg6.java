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
public final class lg6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public lg6(Object obj, byte b) {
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
                vl6 vl6Var = (vl6) obj;
                vl6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vl6Var.invalidateSelf();
                return;
            case 2:
                tl8 tl8Var = (tl8) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tl8Var.c.setAlpha(floatValue2);
                tl8Var.a.setAlpha(an.V1(0.0f, 0.5f, floatValue2));
                tl8Var.invalidate();
                return;
            case 3:
                ((qm6) obj).invalidate();
                return;
            case 4:
                jm6 jm6Var = (jm6) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = jm6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (an.V1(jm6Var.f, 1.0f, floatValue3) * 255.0f));
                    jm6Var.h.invalidate();
                    return;
                }
                return;
            case 5:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jm6 jm6Var2 = (jm6) ((jo4) obj).b;
                Drawable drawable2 = jm6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (an.V1(1.0f, jm6Var2.f, floatValue4) * 255.0f));
                    jm6Var2.h.invalidate();
                    return;
                }
                return;
            case 6:
                ((xp6) obj).D0();
                return;
            case 7:
                ((at8) obj).O.i0.invalidate();
                return;
            case 8:
                ik7 ik7Var = (ik7) obj;
                ik7Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ik7Var.invalidate();
                return;
            case 9:
                ((hx7) obj).invalidate();
                return;
            case 10:
                m48 m48Var = (m48) obj;
                m48Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                m48Var.invalidate();
                return;
            case 11:
                ob8 ob8Var = (ob8) obj;
                ob8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ob8Var.invalidate();
                return;
            case 12:
                dc8 dc8Var = (dc8) obj;
                dc8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dc8Var.invalidate();
                return;
            case 13:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                passcodeActivity.w.setAlpha(floatValue5);
                passcodeActivity.w.setTranslationY((1.0f - floatValue5) * an.M(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                return;
            case 14:
                vf8 vf8Var = ((of8) obj).d;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vf8Var.e0 = floatValue6;
                vf8Var.h(floatValue6);
                return;
            case 15:
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((cn8) obj).c;
                textViewArr[0].setAlpha(floatValue7);
                float f2 = 1.0f - floatValue7;
                textViewArr[0].setTranslationY((-an.M(4.0f)) * f2);
                textViewArr[1].setAlpha(f2);
                textViewArr[1].setTranslationY(floatValue7 * an.M(4.0f));
                return;
            case 16:
                ((uo8) obj).c();
                return;
            case 17:
                PhotoViewer photoViewer = ((dt8) obj).d;
                photoViewer.X1.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.X1.invalidate();
                return;
            case 18:
                PhotoViewer photoViewer2 = ((dt8) obj).d;
                photoViewer2.X1.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.X1.invalidate();
                return;
            case 19:
                ((PhotoViewer) ((ft8) obj).b).X1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 20:
                PhotoViewer photoViewer3 = ((v) obj).r;
                photoViewer3.o6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.I0();
                return;
            case 21:
                ((tt8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 22:
                yu8 yu8Var = (yu8) obj;
                yu8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yu8Var.f();
                return;
            case 23:
                jv8 jv8Var = (jv8) obj;
                jv8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jv8Var.invalidate();
                return;
            case 24:
                tq2 tq2Var = (tq2) obj;
                tq2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tq2Var.invalidate();
                return;
            case 25:
                n19 n19Var = (n19) obj;
                n19Var.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n19Var.n.invalidate();
                l19 l19Var = n19Var.r;
                if (l19Var != null) {
                    l19Var.invalidate();
                    return;
                }
                return;
            case 26:
                j39 j39Var = (j39) obj;
                j39Var.getClass();
                j39Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j39Var.e();
                return;
            case 27:
                i39 i39Var = (i39) obj;
                i39Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                i39Var.invalidate();
                return;
            case 28:
                sqe sqeVar = (sqe) obj;
                sqeVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = (an.q.x - an.M(36.0f)) - an.M(52.0f);
                c59 c59Var = sqeVar.c;
                c59Var.getLayoutParams().width = an.M(52.0f) + ((int) (M * sqeVar.I));
                c59Var.requestLayout();
                return;
            default:
                ProfileActivity profileActivity = ((a79) obj).o2;
                RectF rectF = ProfileActivity.o7;
                profileActivity.g4();
                return;
        }
    }
}
