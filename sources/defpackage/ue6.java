package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.v;
public final class ue6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public ue6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((jf6) obj).invalidate();
                return;
            case 1:
                cf6 cf6Var = (cf6) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = cf6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (am.U1(cf6Var.f, 1.0f, floatValue) * 255.0f));
                    cf6Var.h.invalidate();
                    return;
                }
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cf6 cf6Var2 = (cf6) ((ax4) obj).b;
                Drawable drawable2 = cf6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (am.U1(1.0f, cf6Var2.f, floatValue2) * 255.0f));
                    cf6Var2.h.invalidate();
                    return;
                }
                return;
            case 3:
                ((pi6) obj).w0();
                return;
            case 4:
                ((uj8) obj).L.f0.invalidate();
                return;
            case 5:
                ((zo7) obj).invalidate();
                return;
            case 6:
                zv7 zv7Var = (zv7) obj;
                zv7Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                zv7Var.invalidate();
                return;
            case 7:
                h28 h28Var = (h28) obj;
                h28Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h28Var.invalidate();
                return;
            case 8:
                w28 w28Var = (w28) obj;
                w28Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w28Var.invalidate();
                return;
            case 9:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                passcodeActivity.w.setAlpha(floatValue3);
                passcodeActivity.w.setTranslationY((1.0f - floatValue3) * am.M(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                return;
            case 10:
                q68 q68Var = ((j68) obj).d;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q68Var.b0 = floatValue4;
                q68Var.h(floatValue4);
                return;
            case 11:
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((wd8) obj).c;
                textViewArr[0].setAlpha(floatValue5);
                float f = 1.0f - floatValue5;
                textViewArr[0].setTranslationY((-am.M(4.0f)) * f);
                textViewArr[1].setAlpha(f);
                textViewArr[1].setTranslationY(floatValue5 * am.M(4.0f));
                return;
            case 12:
                ((of8) obj).a();
                return;
            case 13:
                PhotoViewer photoViewer = ((xj8) obj).d;
                photoViewer.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.U1.invalidate();
                return;
            case 14:
                PhotoViewer photoViewer2 = ((xj8) obj).d;
                photoViewer2.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.U1.invalidate();
                return;
            case 15:
                ((PhotoViewer) ((zj8) obj).b).U1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 16:
                PhotoViewer photoViewer3 = ((v) obj).r;
                photoViewer3.l6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.H0();
                return;
            case 17:
                ((pk8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 18:
                ul8 ul8Var = (ul8) obj;
                ul8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ul8Var.f();
                return;
            case 19:
                fm8 fm8Var = (fm8) obj;
                fm8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fm8Var.invalidate();
                return;
            case 20:
                io2 io2Var = (io2) obj;
                io2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                io2Var.invalidate();
                return;
            case 21:
                fs8 fs8Var = (fs8) obj;
                fs8Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fs8Var.f.invalidate();
                ds8 ds8Var = fs8Var.h;
                if (ds8Var != null) {
                    ds8Var.invalidate();
                    return;
                }
                return;
            case 22:
                bu8 bu8Var = (bu8) obj;
                bu8Var.getClass();
                bu8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bu8Var.e();
                return;
            case 23:
                au8 au8Var = (au8) obj;
                au8Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                au8Var.invalidate();
                return;
            case 24:
                psc pscVar = (psc) obj;
                pscVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = (am.q.x - am.M(36.0f)) - am.M(52.0f);
                wv8 wv8Var = pscVar.c;
                wv8Var.getLayoutParams().width = am.M(52.0f) + ((int) (M * pscVar.F));
                wv8Var.requestLayout();
                return;
            case 25:
                ProfileActivity profileActivity = ((sx8) obj).D2;
                RectF rectF = ProfileActivity.s7;
                profileActivity.U3();
                return;
            case 26:
                ((vx8) obj).G.a.invalidate();
                return;
            case 27:
                vz8 vz8Var = (vz8) obj;
                float[] fArr = vz8Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                vz8Var.G = animatedFraction;
                vz8Var.e(true, am.V1(animatedFraction, fArr));
                return;
            case 28:
                wz8 wz8Var = (wz8) obj;
                float V1 = am.V1(valueAnimator.getAnimatedFraction(), wz8Var.e);
                ProfileActivity profileActivity2 = wz8Var.n;
                xta xtaVar = profileActivity2.U0;
                if (xtaVar != null && !profileActivity2.q2) {
                    float f2 = 1.0f - V1;
                    xtaVar.setScaleX(f2);
                    profileActivity2.U0.setScaleY(f2);
                    profileActivity2.U0.setAlpha(f2);
                }
                wz8Var.setScaleX(V1);
                wz8Var.setScaleY(V1);
                wz8Var.setAlpha(V1);
                return;
            default:
                z09 z09Var = (z09) obj;
                z09Var.I.E = am.U1(z09Var.K, 0.0f, valueAnimator.getAnimatedFraction());
                return;
        }
    }
}
