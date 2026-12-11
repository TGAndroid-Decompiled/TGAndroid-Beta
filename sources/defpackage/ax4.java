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
public final class ax4 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public ax4(uz5 uz5Var, RectF rectF) {
        this.a = (byte) 13;
        this.b = uz5Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 21:
                ((zl6) this.b).s = null;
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
                kx4 kx4Var = (kx4) ((ln0) obj).c;
                kx4Var.G.setVisibility(8);
                kx4Var.d.setVisibility(8);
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
                ((mi5) obj).H = null;
                return;
            case 9:
                xl5 xl5Var = (xl5) obj;
                xl5Var.A0 = 1.0f;
                xl5Var.invalidate();
                return;
            case 10:
                nv5 nv5Var = (nv5) obj;
                nv5Var.a.getPainting().c(null, nv5Var.a.getCurrentColor(), true, null);
                nv5Var.r = null;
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
                tx5 tx5Var = (tx5) obj;
                tx5Var.a = null;
                tx5Var.b = false;
                return;
            case 13:
                uz5 uz5Var = (uz5) obj;
                qz5 qz5Var = uz5Var.E;
                if (qz5Var != null) {
                    qz5Var.setProgress(1.0f);
                    uz5Var.E.invalidate();
                }
                uz5Var.y(1.0f);
                uz5Var.F0 = null;
                return;
            case 14:
                mc2 mc2Var = (mc2) obj;
                ((p16) mc2Var.e).w1 = false;
                TextView[] textViewArr = (TextView[]) mc2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 15:
                b26 b26Var = (b26) obj;
                if (!b26Var.f) {
                    b26Var.c.setVisibility(8);
                    return;
                }
                return;
            case 16:
                super.onAnimationEnd(animator);
                j46 j46Var = (j46) obj;
                ImageView imageView = j46Var.c;
                j46Var.c = j46Var.d;
                j46Var.d = imageView;
                imageView.bringToFront();
                j46Var.d.setVisibility(8);
                j46Var.h = null;
                return;
            case 17:
                ((h86) obj).h.setVisibility(8);
                return;
            case 18:
                kh4 kh4Var = (kh4) obj;
                FrameLayout frameLayout = kh4Var.b;
                k91 k91Var = (k91) kh4Var.c;
                if (k91Var.getParent() != null) {
                    frameLayout.removeView(k91Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((ib) kh4Var.d);
                return;
            case 19:
                cf6 cf6Var = (cf6) obj;
                hf6 hf6Var = cf6Var.L;
                if (hf6Var != null && cf6Var.J == hf6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    cf6Var.K = ofFloat;
                    ofFloat.addUpdateListener(new ue6(this, (byte) 2));
                    cf6Var.K.setStartDelay(3000L);
                    cf6Var.K.setDuration(550L);
                    cf6Var.K.setInterpolator(new LinearInterpolator());
                    cf6Var.K.start();
                    return;
                }
                return;
            case 20:
                pi6 pi6Var = (pi6) obj;
                pi6Var.E = false;
                pi6Var.z0();
                return;
            case 21:
                zl6 zl6Var = (zl6) obj;
                if (zl6Var.s != null && zl6Var.n != null) {
                    zl6Var.r.setVisibility(4);
                    zl6Var.s = null;
                    return;
                }
                return;
            case 22:
                tnc tncVar = ((MediaController) obj).j0;
                if (tncVar != null) {
                    tncVar.f0();
                    return;
                }
                return;
            case 23:
                try {
                    ((tnc) obj).l0();
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 24:
                ya7 ya7Var = (ya7) obj;
                ya7Var.d0.h = null;
                ya7Var.e(ya7Var.T, ya7Var.S);
                return;
            case 25:
                ((nc7) obj).U.setVisibility(8);
                return;
            case 26:
                zv7 zv7Var = (zv7) obj;
                zv7Var.f = 1.0f;
                zv7Var.invalidate();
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
                w28 w28Var = (w28) obj;
                if (animator == w28Var.r) {
                    w28Var.f = w28Var.h;
                    w28Var.h = -1;
                    w28Var.r = null;
                    return;
                }
                return;
        }
    }

    public ax4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
