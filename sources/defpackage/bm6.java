package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.v;
public final class bm6 implements ValueAnimator.AnimatorUpdateListener {
    public final byte a;
    public final Object b;

    public bm6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cm6 cm6Var = (cm6) obj;
                cm6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cm6Var.invalidateSelf();
                return;
            case 1:
                yl8 yl8Var = (yl8) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yl8Var.c.setAlpha(floatValue);
                yl8Var.a.setAlpha(cn.V1(0.0f, 0.5f, floatValue));
                yl8Var.invalidate();
                return;
            case 2:
                ((xm6) obj).invalidate();
                return;
            case 3:
                qm6 qm6Var = (qm6) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = qm6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (cn.V1(qm6Var.f, 1.0f, floatValue2) * 255.0f));
                    qm6Var.h.invalidate();
                    return;
                }
                return;
            case 4:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qm6 qm6Var2 = (qm6) ((so4) obj).b;
                Drawable drawable2 = qm6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (cn.V1(1.0f, qm6Var2.f, floatValue3) * 255.0f));
                    qm6Var2.h.invalidate();
                    return;
                }
                return;
            case 5:
                ((eq6) obj).D0();
                return;
            case 6:
                ((et8) obj).O.i0.invalidate();
                return;
            case 7:
                sk7 sk7Var = (sk7) obj;
                sk7Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sk7Var.invalidate();
                return;
            case 8:
                ((lx7) obj).invalidate();
                return;
            case 9:
                r48 r48Var = (r48) obj;
                r48Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                r48Var.invalidate();
                return;
            case 10:
                sb8 sb8Var = (sb8) obj;
                sb8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sb8Var.invalidate();
                return;
            case 11:
                hc8 hc8Var = (hc8) obj;
                hc8Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hc8Var.invalidate();
                return;
            case 12:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                passcodeActivity.w.setAlpha(floatValue4);
                passcodeActivity.w.setTranslationY((1.0f - floatValue4) * cn.M(230.0f) * 0.75f);
                passcodeActivity.fragmentView.requestLayout();
                return;
            case 13:
                ag8 ag8Var = ((tf8) obj).d;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ag8Var.e0 = floatValue5;
                ag8Var.h(floatValue5);
                return;
            case 14:
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView[] textViewArr = ((gn8) obj).c;
                textViewArr[0].setAlpha(floatValue6);
                float f = 1.0f - floatValue6;
                textViewArr[0].setTranslationY((-cn.M(4.0f)) * f);
                textViewArr[1].setAlpha(f);
                textViewArr[1].setTranslationY(floatValue6 * cn.M(4.0f));
                return;
            case 15:
                ((yo8) obj).c();
                return;
            case 16:
                PhotoViewer photoViewer = ((ht8) obj).d;
                photoViewer.X1.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer.X1.invalidate();
                return;
            case 17:
                PhotoViewer photoViewer2 = ((ht8) obj).d;
                photoViewer2.X1.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer2.X1.invalidate();
                return;
            case 18:
                ((PhotoViewer) ((jt8) obj).b).X1.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                return;
            case 19:
                PhotoViewer photoViewer3 = ((v) obj).r;
                photoViewer3.o6 = 1.0f - ((Float) valueAnimator.getAnimatedValue()).floatValue();
                photoViewer3.I0();
                return;
            case 20:
                ((xt8) obj).setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
            case 21:
                cv8 cv8Var = (cv8) obj;
                cv8Var.A = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cv8Var.f();
                return;
            case 22:
                nv8 nv8Var = (nv8) obj;
                nv8Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nv8Var.invalidate();
                return;
            case 23:
                br2 br2Var = (br2) obj;
                br2Var.y = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                br2Var.invalidate();
                return;
            case 24:
                q19 q19Var = (q19) obj;
                q19Var.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q19Var.n.invalidate();
                o19 o19Var = q19Var.r;
                if (o19Var != null) {
                    o19Var.invalidate();
                    return;
                }
                return;
            case 25:
                n39 n39Var = (n39) obj;
                n39Var.getClass();
                n39Var.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n39Var.e();
                return;
            case 26:
                m39 m39Var = (m39) obj;
                m39Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m39Var.invalidate();
                return;
            case 27:
                l7d l7dVar = (l7d) obj;
                l7dVar.I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int M = (cn.q.x - cn.M(36.0f)) - cn.M(52.0f);
                h59 h59Var = l7dVar.c;
                h59Var.getLayoutParams().width = cn.M(52.0f) + ((int) (M * l7dVar.I));
                h59Var.requestLayout();
                return;
            case 28:
                ProfileActivity profileActivity = ((f79) obj).o2;
                RectF rectF = ProfileActivity.o7;
                profileActivity.g4();
                return;
            default:
                ((i79) obj).G.a.invalidate();
                return;
        }
    }
}
