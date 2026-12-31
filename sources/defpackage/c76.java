package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import org.telegram.ui.Components.Premium.LimitPreviewView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.s;
public final class c76 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public c76(Object obj, byte b) {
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
                fc6 fc6Var = (fc6) obj;
                fc6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fc6Var.invalidateSelf();
                return;
            case 2:
                ra8 ra8Var = (ra8) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ra8Var.c.setAlpha(floatValue2);
                ra8Var.a.setAlpha(pm.V1(0.0f, 0.5f, floatValue2));
                ra8Var.invalidate();
                return;
            case 3:
                ((ad6) obj).invalidate();
                return;
            case 4:
                tc6 tc6Var = (tc6) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = tc6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (pm.V1(tc6Var.f, 1.0f, floatValue3) * 255.0f));
                    tc6Var.h.invalidate();
                    return;
                }
                return;
            case 5:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tc6 tc6Var2 = (tc6) ((qg4) obj).b;
                Drawable drawable2 = tc6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (pm.V1(1.0f, tc6Var2.f, floatValue4) * 255.0f));
                    tc6Var2.h.invalidate();
                    return;
                }
                return;
            case 6:
                ((vg6) obj).C0();
                return;
            case 7:
                ((nh8) obj).O.i0.invalidate();
                return;
            case 8:
                fa7 fa7Var = (fa7) obj;
                fa7Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fa7Var.invalidate();
                return;
            case 9:
                ((dn7) obj).invalidate();
                return;
            case 10:
                fu7 fu7Var = (fu7) obj;
                fu7Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                fu7Var.invalidate();
                return;
            case 11:
                e18 e18Var = (e18) obj;
                e18Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e18Var.invalidate();
                return;
            case 12:
                s18 s18Var = (s18) obj;
                s18Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s18Var.invalidate();
                return;
            case 13:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                passcodeActivity.w.setAlpha(floatValue5);
                passcodeActivity.w.setTranslationY((1.0f - floatValue5) * pm.M(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                return;
            case 14:
                g58 g58Var = ((z48) obj).d;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g58Var.e0 = floatValue6;
                g58Var.h(floatValue6);
                return;
            case 15:
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((ub8) obj).c;
                textViewArr[0].setAlpha(floatValue7);
                float f2 = 1.0f - floatValue7;
                textViewArr[0].setTranslationY((-pm.M(4.0f)) * f2);
                textViewArr[1].setAlpha(f2);
                textViewArr[1].setTranslationY(floatValue7 * pm.M(4.0f));
                return;
            case 16:
                ((id8) obj).c();
                return;
            case 17:
                PhotoViewer photoViewer = ((qh8) obj).d;
                photoViewer.X1.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.X1.invalidate();
                return;
            case 18:
                PhotoViewer photoViewer2 = ((qh8) obj).d;
                photoViewer2.X1.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.X1.invalidate();
                return;
            case 19:
                ((PhotoViewer) ((sh8) obj).b).X1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 20:
                PhotoViewer photoViewer3 = ((s) obj).r;
                photoViewer3.o6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.H0();
                return;
            case 21:
                ((fi8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 22:
                mj8 mj8Var = (mj8) obj;
                mj8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mj8Var.f();
                return;
            case 23:
                xj8 xj8Var = (xj8) obj;
                xj8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xj8Var.invalidate();
                return;
            case 24:
                rm2 rm2Var = (rm2) obj;
                rm2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rm2Var.invalidate();
                return;
            case 25:
                xp8 xp8Var = (xp8) obj;
                xp8Var.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xp8Var.n.invalidate();
                vp8 vp8Var = xp8Var.r;
                if (vp8Var != null) {
                    vp8Var.invalidate();
                    return;
                }
                return;
            case 26:
                qr8 qr8Var = (qr8) obj;
                qr8Var.getClass();
                qr8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qr8Var.e();
                return;
            case 27:
                pr8 pr8Var = (pr8) obj;
                pr8Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pr8Var.invalidate();
                return;
            case 28:
                itf itfVar = (itf) obj;
                itfVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = (pm.q.x - pm.M(36.0f)) - pm.M(52.0f);
                gt8 gt8Var = itfVar.c;
                gt8Var.getLayoutParams().width = pm.M(52.0f) + ((int) (M * itfVar.I));
                gt8Var.requestLayout();
                return;
            default:
                ProfileActivity profileActivity = ((dv8) obj).o2;
                RectF rectF = ProfileActivity.o7;
                profileActivity.g4();
                return;
        }
    }
}
