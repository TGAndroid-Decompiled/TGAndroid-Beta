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
public final class nx4 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public nx4(q06 q06Var, RectF rectF) {
        this.a = (byte) 14;
        this.b = q06Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 22:
                ((vm6) this.b).s = null;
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
                yx4 yx4Var = (yx4) ((ln0) obj).c;
                yx4Var.G.setVisibility(8);
                yx4Var.d.setVisibility(8);
                return;
            case 1:
                o05 o05Var = (o05) obj;
                if (o05Var.w == animator) {
                    o05Var.w = null;
                    return;
                }
                return;
            case 2:
                g15 g15Var = (g15) obj;
                if (g15Var.F == animator) {
                    g15Var.F = null;
                    if (!g15Var.E) {
                        g15Var.w.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((v15) obj).b.r1.setVisibility(8);
                return;
            case 4:
                dc5 dc5Var = (dc5) obj;
                if (dc5Var.k == animator) {
                    dc5Var.k = null;
                    if (dc5Var.e == 2) {
                        dc5Var.d();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                sf5 sf5Var = ((we5) obj).p;
                sf5 sf5Var2 = sf5.o5;
                sf5Var.M0();
                sf5Var.b.invalidate();
                sf5Var.F1.invalidate();
                if (sf5Var.h2) {
                    sf5Var.h2 = false;
                    sf5Var.y0(true);
                    return;
                }
                return;
            case 6:
                super.onAnimationEnd(animator);
                if5 if5Var = (if5) obj;
                if5Var.G = null;
                sf5 sf5Var3 = if5Var.L;
                sf5Var3.F1.invalidate();
                sf5Var3.P3.invalidate();
                sf5Var3.b.invalidate();
                sf5Var3.A1();
                if5Var.H.clear();
                if5Var.I.clear();
                return;
            case 7:
                tg5 tg5Var = ((pg5) obj).t0;
                if (tg5Var.x0.getParent() != null) {
                    tg5Var.a.removeView(tg5Var.x0);
                    return;
                }
                return;
            case 8:
                hh5 hh5Var = (hh5) obj;
                hh5Var.s = null;
                hh5Var.r = 1.0f;
                hh5Var.a();
                hh5Var.d();
                return;
            case 9:
                ((hj5) obj).H = null;
                return;
            case 10:
                sm5 sm5Var = (sm5) obj;
                sm5Var.A0 = 1.0f;
                sm5Var.invalidate();
                return;
            case 11:
                iw5 iw5Var = (iw5) obj;
                iw5Var.a.getPainting().c(null, iw5Var.a.getCurrentColor(), true, null);
                iw5Var.r = null;
                return;
            case 12:
                r rVar = (r) obj;
                if (animator == rVar.c0) {
                    rVar.m();
                    rVar.setVisibility(4);
                    return;
                }
                return;
            case 13:
                py5 py5Var = (py5) obj;
                py5Var.a = null;
                py5Var.b = false;
                return;
            case 14:
                q06 q06Var = (q06) obj;
                m06 m06Var = q06Var.E;
                if (m06Var != null) {
                    m06Var.setProgress(1.0f);
                    q06Var.E.invalidate();
                }
                q06Var.y(1.0f);
                q06Var.F0 = null;
                return;
            case 15:
                rc2 rc2Var = (rc2) obj;
                ((l26) rc2Var.e).w1 = false;
                TextView[] textViewArr = (TextView[]) rc2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 16:
                x26 x26Var = (x26) obj;
                if (!x26Var.f) {
                    x26Var.c.setVisibility(8);
                    return;
                }
                return;
            case 17:
                super.onAnimationEnd(animator);
                f56 f56Var = (f56) obj;
                ImageView imageView = f56Var.c;
                f56Var.c = f56Var.d;
                f56Var.d = imageView;
                imageView.bringToFront();
                f56Var.d.setVisibility(8);
                f56Var.h = null;
                return;
            case 18:
                ((d96) obj).h.setVisibility(8);
                return;
            case 19:
                xh4 xh4Var = (xh4) obj;
                FrameLayout frameLayout = xh4Var.b;
                n91 n91Var = (n91) xh4Var.c;
                if (n91Var.getParent() != null) {
                    frameLayout.removeView(n91Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((jb) xh4Var.d);
                return;
            case 20:
                yf6 yf6Var = (yf6) obj;
                dg6 dg6Var = yf6Var.L;
                if (dg6Var != null && yf6Var.J == dg6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    yf6Var.K = ofFloat;
                    ofFloat.addUpdateListener(new qf6(this, (byte) 2));
                    yf6Var.K.setStartDelay(3000L);
                    yf6Var.K.setDuration(550L);
                    yf6Var.K.setInterpolator(new LinearInterpolator());
                    yf6Var.K.start();
                    return;
                }
                return;
            case 21:
                lj6 lj6Var = (lj6) obj;
                lj6Var.E = false;
                lj6Var.z0();
                return;
            case 22:
                vm6 vm6Var = (vm6) obj;
                if (vm6Var.s != null && vm6Var.n != null) {
                    vm6Var.r.setVisibility(4);
                    vm6Var.s = null;
                    return;
                }
                return;
            case 23:
                mpc mpcVar = ((MediaController) obj).j0;
                if (mpcVar != null) {
                    mpcVar.f0();
                    return;
                }
                return;
            case 24:
                try {
                    ((mpc) obj).l0();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 25:
                sb7 sb7Var = (sb7) obj;
                sb7Var.d0.h = null;
                sb7Var.e(sb7Var.T, sb7Var.S);
                return;
            case 26:
                ((id7) obj).U.setVisibility(8);
                return;
            case 27:
                ww7 ww7Var = (ww7) obj;
                ww7Var.f = 1.0f;
                ww7Var.invalidate();
                return;
            case 28:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (animator.equals(notificationsCustomSettingsActivity.e)) {
                    notificationsCustomSettingsActivity.e = null;
                    return;
                }
                return;
            default:
                NumberTextView numberTextView = (NumberTextView) obj;
                numberTextView.d = null;
                numberTextView.b.clear();
                return;
        }
    }

    public nx4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
