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
public final class sx4 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public sx4(v06 v06Var, RectF rectF) {
        this.a = (byte) 14;
        this.b = v06Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 22:
                ((an6) this.b).s = null;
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
                dy4 dy4Var = (dy4) ((ln0) obj).c;
                dy4Var.G.setVisibility(8);
                dy4Var.d.setVisibility(8);
                return;
            case 1:
                t05 t05Var = (t05) obj;
                if (t05Var.w == animator) {
                    t05Var.w = null;
                    return;
                }
                return;
            case 2:
                l15 l15Var = (l15) obj;
                if (l15Var.F == animator) {
                    l15Var.F = null;
                    if (!l15Var.E) {
                        l15Var.w.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((a25) obj).b.r1.setVisibility(8);
                return;
            case 4:
                ic5 ic5Var = (ic5) obj;
                if (ic5Var.k == animator) {
                    ic5Var.k = null;
                    if (ic5Var.e == 2) {
                        ic5Var.d();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                xf5 xf5Var = ((bf5) obj).p;
                xf5 xf5Var2 = xf5.o5;
                xf5Var.M0();
                xf5Var.b.invalidate();
                xf5Var.F1.invalidate();
                if (xf5Var.h2) {
                    xf5Var.h2 = false;
                    xf5Var.y0(true);
                    return;
                }
                return;
            case 6:
                super.onAnimationEnd(animator);
                nf5 nf5Var = (nf5) obj;
                nf5Var.G = null;
                xf5 xf5Var3 = nf5Var.L;
                xf5Var3.F1.invalidate();
                xf5Var3.P3.invalidate();
                xf5Var3.b.invalidate();
                xf5Var3.A1();
                nf5Var.H.clear();
                nf5Var.I.clear();
                return;
            case 7:
                yg5 yg5Var = ((ug5) obj).t0;
                if (yg5Var.x0.getParent() != null) {
                    yg5Var.a.removeView(yg5Var.x0);
                    return;
                }
                return;
            case 8:
                mh5 mh5Var = (mh5) obj;
                mh5Var.s = null;
                mh5Var.r = 1.0f;
                mh5Var.a();
                mh5Var.d();
                return;
            case 9:
                ((mj5) obj).H = null;
                return;
            case 10:
                xm5 xm5Var = (xm5) obj;
                xm5Var.A0 = 1.0f;
                xm5Var.invalidate();
                return;
            case 11:
                nw5 nw5Var = (nw5) obj;
                nw5Var.a.getPainting().c(null, nw5Var.a.getCurrentColor(), true, null);
                nw5Var.r = null;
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
                uy5 uy5Var = (uy5) obj;
                uy5Var.a = null;
                uy5Var.b = false;
                return;
            case 14:
                v06 v06Var = (v06) obj;
                r06 r06Var = v06Var.E;
                if (r06Var != null) {
                    r06Var.setProgress(1.0f);
                    v06Var.E.invalidate();
                }
                v06Var.y(1.0f);
                v06Var.F0 = null;
                return;
            case 15:
                rc2 rc2Var = (rc2) obj;
                ((q26) rc2Var.e).w1 = false;
                TextView[] textViewArr = (TextView[]) rc2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 16:
                c36 c36Var = (c36) obj;
                if (!c36Var.f) {
                    c36Var.c.setVisibility(8);
                    return;
                }
                return;
            case 17:
                super.onAnimationEnd(animator);
                k56 k56Var = (k56) obj;
                ImageView imageView = k56Var.c;
                k56Var.c = k56Var.d;
                k56Var.d = imageView;
                imageView.bringToFront();
                k56Var.d.setVisibility(8);
                k56Var.h = null;
                return;
            case 18:
                ((i96) obj).h.setVisibility(8);
                return;
            case 19:
                ai4 ai4Var = (ai4) obj;
                FrameLayout frameLayout = ai4Var.b;
                n91 n91Var = (n91) ai4Var.c;
                if (n91Var.getParent() != null) {
                    frameLayout.removeView(n91Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((jb) ai4Var.d);
                return;
            case 20:
                dg6 dg6Var = (dg6) obj;
                ig6 ig6Var = dg6Var.L;
                if (ig6Var != null && dg6Var.J == ig6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    dg6Var.K = ofFloat;
                    ofFloat.addUpdateListener(new vf6(this, (byte) 2));
                    dg6Var.K.setStartDelay(3000L);
                    dg6Var.K.setDuration(550L);
                    dg6Var.K.setInterpolator(new LinearInterpolator());
                    dg6Var.K.start();
                    return;
                }
                return;
            case 21:
                qj6 qj6Var = (qj6) obj;
                qj6Var.E = false;
                qj6Var.z0();
                return;
            case 22:
                an6 an6Var = (an6) obj;
                if (an6Var.s != null && an6Var.n != null) {
                    an6Var.r.setVisibility(4);
                    an6Var.s = null;
                    return;
                }
                return;
            case 23:
                xpc xpcVar = ((MediaController) obj).j0;
                if (xpcVar != null) {
                    xpcVar.f0();
                    return;
                }
                return;
            case 24:
                try {
                    ((xpc) obj).l0();
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 25:
                zb7 zb7Var = (zb7) obj;
                zb7Var.d0.h = null;
                zb7Var.e(zb7Var.T, zb7Var.S);
                return;
            case 26:
                ((od7) obj).U.setVisibility(8);
                return;
            case 27:
                cx7 cx7Var = (cx7) obj;
                cx7Var.f = 1.0f;
                cx7Var.invalidate();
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

    public sx4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
