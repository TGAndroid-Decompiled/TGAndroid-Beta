package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.r;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class cx4 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public cx4(wz5 wz5Var, RectF rectF) {
        this.a = (byte) 13;
        this.b = wz5Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 21:
                ((am6) this.b).s = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mx4 mx4Var = (mx4) ((kn0) obj).c;
                mx4Var.G.setVisibility(8);
                mx4Var.d.setVisibility(8);
                return;
            case 1:
                yz4 yz4Var = (yz4) obj;
                if (yz4Var.w == animator) {
                    yz4Var.w = null;
                    return;
                }
                return;
            case 2:
                q05 q05Var = (q05) obj;
                if (q05Var.F == animator) {
                    q05Var.F = null;
                    if (!q05Var.E) {
                        q05Var.w.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((g15) obj).b.r1.setVisibility(8);
                return;
            case 4:
                xe5 xe5Var = ((be5) obj).p;
                xe5 xe5Var2 = xe5.o5;
                xe5Var.M0();
                xe5Var.b.invalidate();
                xe5Var.F1.invalidate();
                if (xe5Var.h2) {
                    xe5Var.h2 = false;
                    xe5Var.y0(true);
                    return;
                }
                return;
            case 5:
                super.onAnimationEnd(animator);
                ne5 ne5Var = (ne5) obj;
                ne5Var.G = null;
                xe5 xe5Var3 = ne5Var.L;
                xe5Var3.F1.invalidate();
                xe5Var3.P3.invalidate();
                xe5Var3.b.invalidate();
                xe5Var3.A1();
                ne5Var.H.clear();
                ne5Var.I.clear();
                return;
            case 6:
                yf5 yf5Var = ((uf5) obj).t0;
                if (yf5Var.x0.getParent() != null) {
                    yf5Var.a.removeView(yf5Var.x0);
                    return;
                }
                return;
            case 7:
                mg5 mg5Var = (mg5) obj;
                mg5Var.s = null;
                mg5Var.r = 1.0f;
                mg5Var.a();
                mg5Var.d();
                return;
            case 8:
                ((ni5) obj).H = null;
                return;
            case 9:
                yl5 yl5Var = (yl5) obj;
                yl5Var.A0 = 1.0f;
                yl5Var.invalidate();
                return;
            case 10:
                ov5 ov5Var = (ov5) obj;
                ov5Var.a.getPainting().c(null, ov5Var.a.getCurrentColor(), true, null);
                ov5Var.r = null;
                return;
            case 11:
                r rVar = (r) obj;
                if (animator == rVar.c0) {
                    rVar.m();
                    rVar.setVisibility(4);
                    return;
                }
                return;
            case 12:
                vx5 vx5Var = (vx5) obj;
                vx5Var.a = null;
                vx5Var.b = false;
                return;
            case 13:
                wz5 wz5Var = (wz5) obj;
                sz5 sz5Var = wz5Var.E;
                if (sz5Var != null) {
                    sz5Var.setProgress(1.0f);
                    wz5Var.E.invalidate();
                }
                wz5Var.y(1.0f);
                wz5Var.F0 = null;
                return;
            case 14:
                oc2 oc2Var = (oc2) obj;
                ((r16) oc2Var.e).w1 = false;
                TextView[] textViewArr = (TextView[]) oc2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 15:
                d26 d26Var = (d26) obj;
                if (!d26Var.f) {
                    d26Var.c.setVisibility(8);
                    return;
                }
                return;
            case 16:
                super.onAnimationEnd(animator);
                m46 m46Var = (m46) obj;
                ImageView imageView = m46Var.c;
                m46Var.c = m46Var.d;
                m46Var.d = imageView;
                imageView.bringToFront();
                m46Var.d.setVisibility(8);
                m46Var.h = null;
                return;
            case 17:
                ((j86) obj).h.setVisibility(8);
                return;
            case 18:
                lh4 lh4Var = (lh4) obj;
                FrameLayout frameLayout = lh4Var.b;
                k91 k91Var = (k91) lh4Var.c;
                if (k91Var.getParent() != null) {
                    frameLayout.removeView(k91Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((jb) lh4Var.d);
                return;
            case 19:
                df6 df6Var = (df6) obj;
                if6 if6Var = df6Var.L;
                if (if6Var != null && df6Var.J == if6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    df6Var.K = ofFloat;
                    ofFloat.addUpdateListener(new oe6(this, (byte) 4));
                    df6Var.K.setStartDelay(3000L);
                    df6Var.K.setDuration(550L);
                    df6Var.K.setInterpolator(new LinearInterpolator());
                    df6Var.K.start();
                    return;
                }
                return;
            case 20:
                qi6 qi6Var = (qi6) obj;
                qi6Var.E = false;
                qi6Var.y0();
                return;
            case 21:
                am6 am6Var = (am6) obj;
                if (am6Var.s != null && am6Var.n != null) {
                    am6Var.r.setVisibility(4);
                    am6Var.s = null;
                    return;
                }
                return;
            case 22:
                doc docVar = ((MediaController) obj).j0;
                if (docVar != null) {
                    docVar.f0();
                    return;
                }
                return;
            case 23:
                try {
                    ((doc) obj).l0();
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 24:
                lb7 lb7Var = (lb7) obj;
                lb7Var.d0.h = null;
                lb7Var.e(lb7Var.T, lb7Var.S);
                return;
            case 25:
                ((zc7) obj).U.setVisibility(8);
                return;
            case 26:
                lw7 lw7Var = (lw7) obj;
                lw7Var.f = 1.0f;
                lw7Var.invalidate();
                return;
            case 27:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (animator.equals(notificationsCustomSettingsActivity.e)) {
                    notificationsCustomSettingsActivity.e = null;
                    return;
                }
                return;
            case 28:
                NumberTextView numberTextView = (NumberTextView) obj;
                numberTextView.d = null;
                numberTextView.b.clear();
                return;
            default:
                i38 i38Var = (i38) obj;
                if (animator == i38Var.r) {
                    i38Var.f = i38Var.h;
                    i38Var.h = -1;
                    i38Var.r = null;
                    return;
                }
                return;
        }
    }

    public cx4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
