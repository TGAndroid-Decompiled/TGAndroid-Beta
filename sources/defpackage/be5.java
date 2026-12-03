package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.r;
import org.telegram.ui.NotificationsCustomSettingsActivity;
public final class be5 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public be5(dy5 dy5Var, RectF rectF) {
        this.a = (byte) 7;
        this.b = dy5Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 15:
                ((fk6) this.b).s = null;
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
                ge5 ge5Var = ((ce5) obj).t0;
                if (ge5Var.x0.getParent() != null) {
                    ge5Var.a.removeView(ge5Var.x0);
                    return;
                }
                return;
            case 1:
                ve5 ve5Var = (ve5) obj;
                ve5Var.s = null;
                ve5Var.r = 1.0f;
                ve5Var.a();
                ve5Var.d();
                return;
            case 2:
                ((wg5) obj).H = null;
                return;
            case 3:
                gk5 gk5Var = (gk5) obj;
                gk5Var.A0 = 1.0f;
                gk5Var.invalidate();
                return;
            case 4:
                wt5 wt5Var = (wt5) obj;
                wt5Var.a.getPainting().c(null, wt5Var.a.getCurrentColor(), true, null);
                wt5Var.r = null;
                return;
            case 5:
                r rVar = (r) obj;
                if (animator == rVar.c0) {
                    rVar.m();
                    rVar.setVisibility(4);
                    return;
                }
                return;
            case 6:
                dw5 dw5Var = (dw5) obj;
                dw5Var.a = null;
                dw5Var.b = false;
                return;
            case 7:
                dy5 dy5Var = (dy5) obj;
                zx5 zx5Var = dy5Var.C;
                if (zx5Var != null) {
                    zx5Var.setProgress(1.0f);
                    dy5Var.C.invalidate();
                }
                dy5Var.y(1.0f);
                dy5Var.x0 = null;
                return;
            case 8:
                fc2 fc2Var = (fc2) obj;
                ((zz5) fc2Var.e).w1 = false;
                TextView[] textViewArr = (TextView[]) fc2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 9:
                l06 l06Var = (l06) obj;
                if (!l06Var.f) {
                    l06Var.c.setVisibility(8);
                    return;
                }
                return;
            case 10:
                super.onAnimationEnd(animator);
                s26 s26Var = (s26) obj;
                ImageView imageView = s26Var.c;
                s26Var.c = s26Var.d;
                s26Var.d = imageView;
                imageView.bringToFront();
                s26Var.d.setVisibility(8);
                s26Var.h = null;
                return;
            case 11:
                ((o66) obj).h.setVisibility(8);
                return;
            case 12:
                tg4 tg4Var = (tg4) obj;
                FrameLayout frameLayout = tg4Var.b;
                z81 z81Var = (z81) tg4Var.c;
                if (z81Var.getParent() != null) {
                    frameLayout.removeView(z81Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((gb) tg4Var.d);
                return;
            case 13:
                jd6 jd6Var = (jd6) obj;
                od6 od6Var = jd6Var.L;
                if (od6Var != null && jd6Var.J == od6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    jd6Var.K = ofFloat;
                    ofFloat.addUpdateListener(new yh4(this, (byte) 26));
                    jd6Var.K.setStartDelay(3000L);
                    jd6Var.K.setDuration(550L);
                    jd6Var.K.setInterpolator(new LinearInterpolator());
                    jd6Var.K.start();
                    return;
                }
                return;
            case 14:
                wg6 wg6Var = (wg6) obj;
                wg6Var.E = false;
                wg6Var.y0();
                return;
            case 15:
                fk6 fk6Var = (fk6) obj;
                if (fk6Var.s != null && fk6Var.n != null) {
                    fk6Var.r.setVisibility(4);
                    fk6Var.s = null;
                    return;
                }
                return;
            case 16:
                mlc mlcVar = ((MediaController) obj).j0;
                if (mlcVar != null) {
                    mlcVar.f0();
                    return;
                }
                return;
            case 17:
                try {
                    ((mlc) obj).l0();
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 18:
                q97 q97Var = (q97) obj;
                q97Var.d0.h = null;
                q97Var.e(q97Var.T, q97Var.S);
                return;
            case 19:
                ((db7) obj).U.setVisibility(8);
                return;
            case 20:
                nt7 nt7Var = (nt7) obj;
                nt7Var.f = 1.0f;
                nt7Var.invalidate();
                return;
            case 21:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (animator.equals(notificationsCustomSettingsActivity.e)) {
                    notificationsCustomSettingsActivity.e = null;
                    return;
                }
                return;
            case 22:
                NumberTextView numberTextView = (NumberTextView) obj;
                numberTextView.d = null;
                numberTextView.b.clear();
                return;
            case 23:
                o08 o08Var = (o08) obj;
                if (animator == o08Var.r) {
                    o08Var.f = o08Var.h;
                    o08Var.h = -1;
                    o08Var.r = null;
                    return;
                }
                return;
            case 24:
                super.onAnimationEnd(animator);
                a28 a28Var = (a28) obj;
                ImageView imageView2 = a28Var.c;
                a28Var.c = a28Var.d;
                a28Var.d = imageView2;
                imageView2.bringToFront();
                a28Var.d.setVisibility(8);
                a28Var.h = null;
                return;
            case 25:
                e48 e48Var = (e48) obj;
                e48Var.T = null;
                e48Var.r.setText("");
                z38 z38Var = e48Var.s;
                int i = z38.n;
                z38Var.b(false);
                e48Var.setVisibility(8);
                e48Var.b0 = 0.0f;
                e48Var.h(0.0f);
                e48Var.setAlpha(0.0f);
                e48Var.j();
                return;
            case 26:
                AnimatorSet animatorSet = (AnimatorSet) obj;
                if (animatorSet != null) {
                    animatorSet.start();
                    return;
                }
                return;
            case 27:
                z38 z38Var2 = (z38) ((eg0) obj).c;
                AnimatorSet animatorSet2 = (AnimatorSet) z38Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    z38Var2.e = null;
                    return;
                }
                return;
            case 28:
                h98 h98Var = (h98) obj;
                ii1 ii1Var = h98Var.Y;
                if (ii1Var != null) {
                    if (ii1Var.getParent() != null) {
                        ((ViewGroup) h98Var.Y.getParent()).removeView(h98Var.Y);
                    }
                    h98Var.Y = null;
                }
                h98Var.a0 = null;
                super.onAnimationEnd(animator);
                return;
            default:
                ga8 ga8Var = (ga8) obj;
                ob8 ob8Var = ga8Var.d8;
                ob8Var.invalidate();
                ga8Var.setAnimatedTop(0);
                ob8Var.P2 = true;
                View view = ga8Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    ga8Var.v2.setTranslationY(((1.0f - ga8Var.getTopViewEnterProgress()) * ga8Var.v2.getLayoutParams().height) + ga8Var.I2);
                }
                ob8Var.Y1 = null;
                return;
        }
    }

    public be5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
