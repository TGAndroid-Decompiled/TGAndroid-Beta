package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.v;
public final class tf6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public tf6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ig6) obj).invalidate();
                return;
            case 1:
                bg6 bg6Var = (bg6) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = bg6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (bm.U1(bg6Var.f, 1.0f, floatValue) * 255.0f));
                    bg6Var.h.invalidate();
                    return;
                }
                return;
            case 2:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bg6 bg6Var2 = (bg6) ((qx4) obj).b;
                Drawable drawable2 = bg6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (bm.U1(1.0f, bg6Var2.f, floatValue2) * 255.0f));
                    bg6Var2.h.invalidate();
                    return;
                }
                return;
            case 3:
                ((oj6) obj).w0();
                return;
            case 4:
                ((yk8) obj).L.f0.invalidate();
                return;
            case 5:
                od7 od7Var = (od7) obj;
                od7Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                od7Var.invalidate();
                return;
            case 6:
                ((zp7) obj).invalidate();
                return;
            case 7:
                ax7 ax7Var = (ax7) obj;
                ax7Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ax7Var.invalidate();
                return;
            case 8:
                o38 o38Var = (o38) obj;
                o38Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o38Var.invalidate();
                return;
            case 9:
                e48 e48Var = (e48) obj;
                e48Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e48Var.invalidate();
                return;
            case 10:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                passcodeActivity.w.setAlpha(floatValue3);
                passcodeActivity.w.setTranslationY((1.0f - floatValue3) * bm.M(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                return;
            case 11:
                u78 u78Var = ((n78) obj).d;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u78Var.b0 = floatValue4;
                u78Var.h(floatValue4);
                return;
            case 12:
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((cf8) obj).c;
                textViewArr[0].setAlpha(floatValue5);
                float f = 1.0f - floatValue5;
                textViewArr[0].setTranslationY((-bm.M(4.0f)) * f);
                textViewArr[1].setAlpha(f);
                textViewArr[1].setTranslationY(floatValue5 * bm.M(4.0f));
                return;
            case 13:
                ((ug8) obj).b();
                return;
            case 14:
                PhotoViewer photoViewer = ((bl8) obj).d;
                photoViewer.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.U1.invalidate();
                return;
            case 15:
                PhotoViewer photoViewer2 = ((bl8) obj).d;
                photoViewer2.U1.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.U1.invalidate();
                return;
            case 16:
                ((PhotoViewer) ((dl8) obj).b).U1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 17:
                PhotoViewer photoViewer3 = ((v) obj).r;
                photoViewer3.l6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.H0();
                return;
            case 18:
                ((tl8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 19:
                ym8 ym8Var = (ym8) obj;
                ym8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ym8Var.f();
                return;
            case 20:
                jn8 jn8Var = (jn8) obj;
                jn8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jn8Var.invalidate();
                return;
            case 21:
                uo2 uo2Var = (uo2) obj;
                uo2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uo2Var.invalidate();
                return;
            case 22:
                jt8 jt8Var = (jt8) obj;
                jt8Var.P = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jt8Var.f.invalidate();
                ht8 ht8Var = jt8Var.h;
                if (ht8Var != null) {
                    ht8Var.invalidate();
                    return;
                }
                return;
            case 23:
                fv8 fv8Var = (fv8) obj;
                fv8Var.getClass();
                fv8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fv8Var.e();
                return;
            case 24:
                ev8 ev8Var = (ev8) obj;
                ev8Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ev8Var.invalidate();
                return;
            case 25:
                suc sucVar = (suc) obj;
                sucVar.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = (bm.q.x - bm.M(36.0f)) - bm.M(52.0f);
                zw8 zw8Var = sucVar.c;
                zw8Var.getLayoutParams().width = bm.M(52.0f) + ((int) (M * sucVar.F));
                zw8Var.requestLayout();
                return;
            case 26:
                ProfileActivity profileActivity = ((xy8) obj).D2;
                RectF rectF = ProfileActivity.s7;
                profileActivity.U3();
                return;
            case 27:
                ((az8) obj).G.a.invalidate();
                return;
            case 28:
                b19 b19Var = (b19) obj;
                float[] fArr = b19Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                b19Var.G = animatedFraction;
                b19Var.e(true, bm.V1(animatedFraction, fArr));
                return;
            default:
                c19 c19Var = (c19) obj;
                float V1 = bm.V1(valueAnimator.getAnimatedFraction(), c19Var.e);
                ProfileActivity profileActivity2 = c19Var.n;
                jva jvaVar = profileActivity2.U0;
                if (jvaVar != null && !profileActivity2.q2) {
                    float f2 = 1.0f - V1;
                    jvaVar.setScaleX(f2);
                    profileActivity2.U0.setScaleY(f2);
                    profileActivity2.U0.setAlpha(f2);
                }
                c19Var.setScaleX(V1);
                c19Var.setScaleY(V1);
                c19Var.setAlpha(V1);
                return;
        }
    }
}
