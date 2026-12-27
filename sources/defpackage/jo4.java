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
public final class jo4 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public jo4(y66 y66Var, RectF rectF) {
        this.a = (byte) 16;
        this.b = y66Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 24:
                ((jt6) this.b).s = null;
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
                ((qo4) obj).a();
                return;
            case 1:
                dw4 dw4Var = (dw4) obj;
                dw4Var.w = 1.0f;
                dw4Var.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                k25 k25Var = ((f25) obj).b;
                k25Var.b.d = 0.0f;
                k25Var.h0 = null;
                k25Var.j(k25Var.P);
                return;
            case 3:
                c35 c35Var = (c35) ((yo0) obj).c;
                c35Var.J.setVisibility(8);
                c35Var.d.setVisibility(8);
                return;
            case 4:
                v55 v55Var = (v55) obj;
                if (v55Var.w == animator) {
                    v55Var.w = null;
                    return;
                }
                return;
            case 5:
                n65 n65Var = (n65) obj;
                if (n65Var.F == animator) {
                    n65Var.F = null;
                    if (!n65Var.E) {
                        n65Var.w.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
            case 6:
                ((d75) obj).b.v1.setVisibility(8);
                return;
            case 7:
                xh5 xh5Var = (xh5) obj;
                if (xh5Var.k == animator) {
                    xh5Var.k = null;
                    if (xh5Var.e == 2) {
                        xh5Var.e();
                        return;
                    }
                    return;
                }
                return;
            case 8:
                pl5 pl5Var = ((tk5) obj).p;
                pl5 pl5Var2 = pl5.r5;
                pl5Var.N0();
                pl5Var.b.invalidate();
                pl5Var.I1.invalidate();
                if (pl5Var.k2) {
                    pl5Var.k2 = false;
                    pl5Var.z0(true);
                    return;
                }
                return;
            case 9:
                super.onAnimationEnd(animator);
                fl5 fl5Var = (fl5) obj;
                fl5Var.G = null;
                pl5 pl5Var3 = fl5Var.L;
                pl5Var3.I1.invalidate();
                pl5Var3.S3.invalidate();
                pl5Var3.b.invalidate();
                pl5Var3.B1();
                fl5Var.H.clear();
                fl5Var.I.clear();
                return;
            case 10:
                pm5 pm5Var = ((lm5) obj).w0;
                if (pm5Var.A0.getParent() != null) {
                    pm5Var.a.removeView(pm5Var.A0);
                    return;
                }
                return;
            case 11:
                dn5 dn5Var = (dn5) obj;
                dn5Var.s = null;
                dn5Var.r = 1.0f;
                dn5Var.a();
                dn5Var.d();
                return;
            case 12:
                ((dp5) obj).K = null;
                return;
            case 13:
                ns5 ns5Var = (ns5) obj;
                ns5Var.D0 = 1.0f;
                ns5Var.invalidate();
                return;
            case 14:
                h26 h26Var = (h26) obj;
                h26Var.a.getPainting().c(null, h26Var.a.getCurrentColor(), true, null);
                h26Var.r = null;
                return;
            case 15:
                x46 x46Var = (x46) obj;
                x46Var.a = null;
                x46Var.b = false;
                return;
            case 16:
                y66 y66Var = (y66) obj;
                u66 u66Var = y66Var.E;
                if (u66Var != null) {
                    u66Var.setProgress(1.0f);
                    y66Var.E.invalidate();
                }
                y66Var.y(1.0f);
                y66Var.F0 = null;
                return;
            case 17:
                ne2 ne2Var = (ne2) obj;
                ((v86) ne2Var.e).z1 = false;
                TextView[] textViewArr = (TextView[]) ne2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 18:
                h96 h96Var = (h96) obj;
                if (!h96Var.f) {
                    h96Var.c.setVisibility(8);
                    return;
                }
                return;
            case 19:
                super.onAnimationEnd(animator);
                pb6 pb6Var = (pb6) obj;
                ImageView imageView = pb6Var.c;
                pb6Var.c = pb6Var.d;
                pb6Var.d = imageView;
                imageView.bringToFront();
                pb6Var.d.setVisibility(8);
                pb6Var.h = null;
                return;
            case 20:
                ((nf6) obj).h.setVisibility(8);
                return;
            case 21:
                mm4 mm4Var = (mm4) obj;
                FrameLayout frameLayout = mm4Var.b;
                ya1 ya1Var = (ya1) mm4Var.c;
                if (ya1Var.getParent() != null) {
                    frameLayout.removeView(ya1Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((jb) mm4Var.d);
                return;
            case 22:
                jm6 jm6Var = (jm6) obj;
                om6 om6Var = jm6Var.O;
                if (om6Var != null && jm6Var.M == om6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    jm6Var.N = ofFloat;
                    ofFloat.addUpdateListener(new lg6(this, (byte) 5));
                    jm6Var.N.setStartDelay(3000L);
                    jm6Var.N.setDuration(550L);
                    jm6Var.N.setInterpolator(new LinearInterpolator());
                    jm6Var.N.start();
                    return;
                }
                return;
            case 23:
                xp6 xp6Var = (xp6) obj;
                xp6Var.H = false;
                xp6Var.G0();
                return;
            case 24:
                jt6 jt6Var = (jt6) obj;
                if (jt6Var.s != null && jt6Var.n != null) {
                    jt6Var.r.setVisibility(4);
                    jt6Var.s = null;
                    return;
                }
                return;
            case 25:
                rle rleVar = ((MediaController) obj).m0;
                if (rleVar != null) {
                    rleVar.f0();
                    return;
                }
                return;
            case 26:
                try {
                    ((rle) obj).l0();
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 27:
                ri7 ri7Var = (ri7) obj;
                ri7Var.g0.h = null;
                ri7Var.e(ri7Var.W, ri7Var.V);
                return;
            case 28:
                ((gk7) obj).X.setVisibility(8);
                return;
            default:
                m48 m48Var = (m48) obj;
                m48Var.f = 1.0f;
                m48Var.invalidate();
                return;
        }
    }

    public jo4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
