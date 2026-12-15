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
public final class px4 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public px4(s06 s06Var, RectF rectF) {
        this.a = (byte) 14;
        this.b = s06Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 22:
                ((xm6) this.b).s = null;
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
                ay4 ay4Var = (ay4) ((ln0) obj).c;
                ay4Var.G.setVisibility(8);
                ay4Var.d.setVisibility(8);
                return;
            case 1:
                q05 q05Var = (q05) obj;
                if (q05Var.w == animator) {
                    q05Var.w = null;
                    return;
                }
                return;
            case 2:
                i15 i15Var = (i15) obj;
                if (i15Var.F == animator) {
                    i15Var.F = null;
                    if (!i15Var.E) {
                        i15Var.w.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                ((x15) obj).b.r1.setVisibility(8);
                return;
            case 4:
                fc5 fc5Var = (fc5) obj;
                if (fc5Var.k == animator) {
                    fc5Var.k = null;
                    if (fc5Var.e == 2) {
                        fc5Var.d();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                uf5 uf5Var = ((ye5) obj).p;
                uf5 uf5Var2 = uf5.o5;
                uf5Var.M0();
                uf5Var.b.invalidate();
                uf5Var.F1.invalidate();
                if (uf5Var.h2) {
                    uf5Var.h2 = false;
                    uf5Var.y0(true);
                    return;
                }
                return;
            case 6:
                super.onAnimationEnd(animator);
                kf5 kf5Var = (kf5) obj;
                kf5Var.G = null;
                uf5 uf5Var3 = kf5Var.L;
                uf5Var3.F1.invalidate();
                uf5Var3.P3.invalidate();
                uf5Var3.b.invalidate();
                uf5Var3.A1();
                kf5Var.H.clear();
                kf5Var.I.clear();
                return;
            case 7:
                vg5 vg5Var = ((rg5) obj).t0;
                if (vg5Var.x0.getParent() != null) {
                    vg5Var.a.removeView(vg5Var.x0);
                    return;
                }
                return;
            case 8:
                jh5 jh5Var = (jh5) obj;
                jh5Var.s = null;
                jh5Var.r = 1.0f;
                jh5Var.a();
                jh5Var.d();
                return;
            case 9:
                ((jj5) obj).H = null;
                return;
            case 10:
                um5 um5Var = (um5) obj;
                um5Var.A0 = 1.0f;
                um5Var.invalidate();
                return;
            case 11:
                kw5 kw5Var = (kw5) obj;
                kw5Var.a.getPainting().c(null, kw5Var.a.getCurrentColor(), true, null);
                kw5Var.r = null;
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
                ry5 ry5Var = (ry5) obj;
                ry5Var.a = null;
                ry5Var.b = false;
                return;
            case 14:
                s06 s06Var = (s06) obj;
                o06 o06Var = s06Var.E;
                if (o06Var != null) {
                    o06Var.setProgress(1.0f);
                    s06Var.E.invalidate();
                }
                s06Var.y(1.0f);
                s06Var.F0 = null;
                return;
            case 15:
                rc2 rc2Var = (rc2) obj;
                ((n26) rc2Var.e).w1 = false;
                TextView[] textViewArr = (TextView[]) rc2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 16:
                z26 z26Var = (z26) obj;
                if (!z26Var.f) {
                    z26Var.c.setVisibility(8);
                    return;
                }
                return;
            case 17:
                super.onAnimationEnd(animator);
                h56 h56Var = (h56) obj;
                ImageView imageView = h56Var.c;
                h56Var.c = h56Var.d;
                h56Var.d = imageView;
                imageView.bringToFront();
                h56Var.d.setVisibility(8);
                h56Var.h = null;
                return;
            case 18:
                ((f96) obj).h.setVisibility(8);
                return;
            case 19:
                zh4 zh4Var = (zh4) obj;
                FrameLayout frameLayout = zh4Var.b;
                n91 n91Var = (n91) zh4Var.c;
                if (n91Var.getParent() != null) {
                    frameLayout.removeView(n91Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((jb) zh4Var.d);
                return;
            case 20:
                ag6 ag6Var = (ag6) obj;
                fg6 fg6Var = ag6Var.L;
                if (fg6Var != null && ag6Var.J == fg6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ag6Var.K = ofFloat;
                    ofFloat.addUpdateListener(new sf6(this, (byte) 2));
                    ag6Var.K.setStartDelay(3000L);
                    ag6Var.K.setDuration(550L);
                    ag6Var.K.setInterpolator(new LinearInterpolator());
                    ag6Var.K.start();
                    return;
                }
                return;
            case 21:
                nj6 nj6Var = (nj6) obj;
                nj6Var.E = false;
                nj6Var.z0();
                return;
            case 22:
                xm6 xm6Var = (xm6) obj;
                if (xm6Var.s != null && xm6Var.n != null) {
                    xm6Var.r.setVisibility(4);
                    xm6Var.s = null;
                    return;
                }
                return;
            case 23:
                tpc tpcVar = ((MediaController) obj).j0;
                if (tpcVar != null) {
                    tpcVar.f0();
                    return;
                }
                return;
            case 24:
                try {
                    ((tpc) obj).l0();
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 25:
                wb7 wb7Var = (wb7) obj;
                wb7Var.d0.h = null;
                wb7Var.e(wb7Var.T, wb7Var.S);
                return;
            case 26:
                ((ld7) obj).U.setVisibility(8);
                return;
            case 27:
                zw7 zw7Var = (zw7) obj;
                zw7Var.f = 1.0f;
                zw7Var.invalidate();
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

    public px4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
