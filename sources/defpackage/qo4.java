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
public final class qo4 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public qo4(d76 d76Var, RectF rectF) {
        this.a = (byte) 16;
        this.b = d76Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 24:
                ((nt6) this.b).s = null;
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
                ((xo4) obj).a();
                return;
            case 1:
                hw4 hw4Var = (hw4) obj;
                hw4Var.w = 1.0f;
                hw4Var.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                o25 o25Var = ((j25) obj).b;
                o25Var.b.d = 0.0f;
                o25Var.h0 = null;
                o25Var.j(o25Var.P);
                return;
            case 3:
                g35 g35Var = (g35) ((bp0) obj).c;
                g35Var.J.setVisibility(8);
                g35Var.d.setVisibility(8);
                return;
            case 4:
                y55 y55Var = (y55) obj;
                if (y55Var.w == animator) {
                    y55Var.w = null;
                    return;
                }
                return;
            case 5:
                q65 q65Var = (q65) obj;
                if (q65Var.F == animator) {
                    q65Var.F = null;
                    if (!q65Var.E) {
                        q65Var.w.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ((g75) obj).b.v1.setVisibility(8);
                return;
            case 7:
                ci5 ci5Var = (ci5) obj;
                if (ci5Var.k == animator) {
                    ci5Var.k = null;
                    if (ci5Var.e == 2) {
                        ci5Var.e();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ul5 ul5Var = ((yk5) obj).p;
                ul5 ul5Var2 = ul5.r5;
                ul5Var.N0();
                ul5Var.b.invalidate();
                ul5Var.I1.invalidate();
                if (ul5Var.k2) {
                    ul5Var.k2 = false;
                    ul5Var.z0(true);
                    return;
                }
                return;
            case 9:
                super.onAnimationEnd(animator);
                kl5 kl5Var = (kl5) obj;
                kl5Var.G = null;
                ul5 ul5Var3 = kl5Var.L;
                ul5Var3.I1.invalidate();
                ul5Var3.S3.invalidate();
                ul5Var3.b.invalidate();
                ul5Var3.B1();
                kl5Var.H.clear();
                kl5Var.I.clear();
                return;
            case 10:
                um5 um5Var = ((qm5) obj).w0;
                if (um5Var.A0.getParent() != null) {
                    um5Var.a.removeView(um5Var.A0);
                    return;
                }
                return;
            case 11:
                in5 in5Var = (in5) obj;
                in5Var.s = null;
                in5Var.r = 1.0f;
                in5Var.a();
                in5Var.d();
                return;
            case 12:
                ((ip5) obj).K = null;
                return;
            case 13:
                ss5 ss5Var = (ss5) obj;
                ss5Var.D0 = 1.0f;
                ss5Var.invalidate();
                return;
            case 14:
                l26 l26Var = (l26) obj;
                l26Var.a.getPainting().c(null, l26Var.a.getCurrentColor(), true, null);
                l26Var.r = null;
                return;
            case 15:
                c56 c56Var = (c56) obj;
                c56Var.a = null;
                c56Var.b = false;
                return;
            case 16:
                d76 d76Var = (d76) obj;
                z66 z66Var = d76Var.E;
                if (z66Var != null) {
                    z66Var.setProgress(1.0f);
                    d76Var.E.invalidate();
                }
                d76Var.y(1.0f);
                d76Var.F0 = null;
                return;
            case 17:
                ue2 ue2Var = (ue2) obj;
                ((a96) ue2Var.e).z1 = false;
                TextView[] textViewArr = (TextView[]) ue2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 18:
                m96 m96Var = (m96) obj;
                if (!m96Var.f) {
                    m96Var.c.setVisibility(8);
                    return;
                }
                return;
            case 19:
                super.onAnimationEnd(animator);
                ub6 ub6Var = (ub6) obj;
                ImageView imageView = ub6Var.c;
                ub6Var.c = ub6Var.d;
                ub6Var.d = imageView;
                imageView.bringToFront();
                ub6Var.d.setVisibility(8);
                ub6Var.h = null;
                return;
            case 20:
                ((sf6) obj).h.setVisibility(8);
                return;
            case 21:
                rm4 rm4Var = (rm4) obj;
                FrameLayout frameLayout = rm4Var.b;
                cb1 cb1Var = (cb1) rm4Var.c;
                if (cb1Var.getParent() != null) {
                    frameLayout.removeView(cb1Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((jb) rm4Var.d);
                return;
            case 22:
                nm6 nm6Var = (nm6) obj;
                sm6 sm6Var = nm6Var.O;
                if (sm6Var != null && nm6Var.M == sm6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    nm6Var.N = ofFloat;
                    ofFloat.addUpdateListener(new qg6(this, (byte) 5));
                    nm6Var.N.setStartDelay(3000L);
                    nm6Var.N.setDuration(550L);
                    nm6Var.N.setInterpolator(new LinearInterpolator());
                    nm6Var.N.start();
                    return;
                }
                return;
            case 23:
                bq6 bq6Var = (bq6) obj;
                bq6Var.H = false;
                bq6Var.G0();
                return;
            case 24:
                nt6 nt6Var = (nt6) obj;
                if (nt6Var.s != null && nt6Var.n != null) {
                    nt6Var.r.setVisibility(4);
                    nt6Var.s = null;
                    return;
                }
                return;
            case 25:
                a1d a1dVar = ((MediaController) obj).m0;
                if (a1dVar != null) {
                    a1dVar.f0();
                    return;
                }
                return;
            case 26:
                try {
                    ((a1d) obj).l0();
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 27:
                mi7 mi7Var = (mi7) obj;
                mi7Var.g0.h = null;
                mi7Var.e(mi7Var.W, mi7Var.V);
                return;
            case 28:
                ((bk7) obj).X.setVisibility(8);
                return;
            default:
                d48 d48Var = (d48) obj;
                d48Var.f = 1.0f;
                d48Var.invalidate();
                return;
        }
    }

    public qo4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
