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
public final class fd5 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public fd5(hx5 hx5Var, RectF rectF) {
        this.a = (byte) 7;
        this.b = hx5Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 15:
                ((jj6) this.b).s = null;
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
                kd5 kd5Var = ((gd5) obj).t0;
                if (kd5Var.x0.getParent() != null) {
                    kd5Var.a.removeView(kd5Var.x0);
                    return;
                }
                return;
            case 1:
                zd5 zd5Var = (zd5) obj;
                zd5Var.s = null;
                zd5Var.r = 1.0f;
                zd5Var.a();
                zd5Var.d();
                return;
            case 2:
                ((ag5) obj).H = null;
                return;
            case 3:
                kj5 kj5Var = (kj5) obj;
                kj5Var.A0 = 1.0f;
                kj5Var.invalidate();
                return;
            case 4:
                at5 at5Var = (at5) obj;
                at5Var.a.getPainting().c(null, at5Var.a.getCurrentColor(), true, null);
                at5Var.r = null;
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
                hv5 hv5Var = (hv5) obj;
                hv5Var.a = null;
                hv5Var.b = false;
                return;
            case 7:
                hx5 hx5Var = (hx5) obj;
                dx5 dx5Var = hx5Var.C;
                if (dx5Var != null) {
                    dx5Var.setProgress(1.0f);
                    hx5Var.C.invalidate();
                }
                hx5Var.y(1.0f);
                hx5Var.x0 = null;
                return;
            case 8:
                rb2 rb2Var = (rb2) obj;
                ((dz5) rb2Var.e).w1 = false;
                TextView[] textViewArr = (TextView[]) rb2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 9:
                pz5 pz5Var = (pz5) obj;
                if (!pz5Var.f) {
                    pz5Var.c.setVisibility(8);
                    return;
                }
                return;
            case 10:
                super.onAnimationEnd(animator);
                w16 w16Var = (w16) obj;
                ImageView imageView = w16Var.c;
                w16Var.c = w16Var.d;
                w16Var.d = imageView;
                imageView.bringToFront();
                w16Var.d.setVisibility(8);
                w16Var.h = null;
                return;
            case 11:
                ((s56) obj).h.setVisibility(8);
                return;
            case 12:
                xf4 xf4Var = (xf4) obj;
                FrameLayout frameLayout = xf4Var.b;
                m81 m81Var = (m81) xf4Var.c;
                if (m81Var.getParent() != null) {
                    frameLayout.removeView(m81Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((fb) xf4Var.d);
                return;
            case 13:
                nc6 nc6Var = (nc6) obj;
                sc6 sc6Var = nc6Var.L;
                if (sc6Var != null && nc6Var.J == sc6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    nc6Var.K = ofFloat;
                    ofFloat.addUpdateListener(new ch4(this, (byte) 26));
                    nc6Var.K.setStartDelay(3000L);
                    nc6Var.K.setDuration(550L);
                    nc6Var.K.setInterpolator(new LinearInterpolator());
                    nc6Var.K.start();
                    return;
                }
                return;
            case 14:
                ag6 ag6Var = (ag6) obj;
                ag6Var.E = false;
                ag6Var.y0();
                return;
            case 15:
                jj6 jj6Var = (jj6) obj;
                if (jj6Var.s != null && jj6Var.n != null) {
                    jj6Var.r.setVisibility(4);
                    jj6Var.s = null;
                    return;
                }
                return;
            case 16:
                rkc rkcVar = ((MediaController) obj).j0;
                if (rkcVar != null) {
                    rkcVar.f0();
                    return;
                }
                return;
            case 17:
                try {
                    ((rkc) obj).l0();
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 18:
                v87 v87Var = (v87) obj;
                v87Var.d0.h = null;
                v87Var.e(v87Var.T, v87Var.S);
                return;
            case 19:
                ((ia7) obj).U.setVisibility(8);
                return;
            case 20:
                xs7 xs7Var = (xs7) obj;
                xs7Var.f = 1.0f;
                xs7Var.invalidate();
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
                yz7 yz7Var = (yz7) obj;
                if (animator == yz7Var.r) {
                    yz7Var.f = yz7Var.h;
                    yz7Var.h = -1;
                    yz7Var.r = null;
                    return;
                }
                return;
            case 24:
                super.onAnimationEnd(animator);
                k18 k18Var = (k18) obj;
                ImageView imageView2 = k18Var.c;
                k18Var.c = k18Var.d;
                k18Var.d = imageView2;
                imageView2.bringToFront();
                k18Var.d.setVisibility(8);
                k18Var.h = null;
                return;
            case 25:
                o38 o38Var = (o38) obj;
                o38Var.T = null;
                o38Var.r.setText("");
                j38 j38Var = o38Var.s;
                int i = j38.n;
                j38Var.b(false);
                o38Var.setVisibility(8);
                o38Var.b0 = 0.0f;
                o38Var.h(0.0f);
                o38Var.setAlpha(0.0f);
                o38Var.j();
                return;
            case 26:
                AnimatorSet animatorSet = (AnimatorSet) obj;
                if (animatorSet != null) {
                    animatorSet.start();
                    return;
                }
                return;
            case 27:
                j38 j38Var2 = (j38) ((qf0) obj).c;
                AnimatorSet animatorSet2 = (AnimatorSet) j38Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    j38Var2.e = null;
                    return;
                }
                return;
            case 28:
                r88 r88Var = (r88) obj;
                uh1 uh1Var = r88Var.Y;
                if (uh1Var != null) {
                    if (uh1Var.getParent() != null) {
                        ((ViewGroup) r88Var.Y.getParent()).removeView(r88Var.Y);
                    }
                    r88Var.Y = null;
                }
                r88Var.a0 = null;
                super.onAnimationEnd(animator);
                return;
            default:
                q98 q98Var = (q98) obj;
                ya8 ya8Var = q98Var.c8;
                ya8Var.invalidate();
                q98Var.setAnimatedTop(0);
                ya8Var.L2 = true;
                View view = q98Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    q98Var.v2.setTranslationY(((1.0f - q98Var.getTopViewEnterProgress()) * q98Var.v2.getLayoutParams().height) + q98Var.I2);
                }
                ya8Var.U1 = null;
                return;
        }
    }

    public fd5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
