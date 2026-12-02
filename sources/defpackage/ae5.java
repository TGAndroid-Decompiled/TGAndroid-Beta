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
public final class ae5 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public ae5(cy5 cy5Var, RectF rectF) {
        this.a = (byte) 7;
        this.b = cy5Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 15:
                ((ek6) this.b).s = null;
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
                fe5 fe5Var = ((be5) obj).t0;
                if (fe5Var.x0.getParent() != null) {
                    fe5Var.a.removeView(fe5Var.x0);
                    return;
                }
                return;
            case 1:
                ue5 ue5Var = (ue5) obj;
                ue5Var.s = null;
                ue5Var.r = 1.0f;
                ue5Var.a();
                ue5Var.d();
                return;
            case 2:
                ((vg5) obj).H = null;
                return;
            case 3:
                fk5 fk5Var = (fk5) obj;
                fk5Var.A0 = 1.0f;
                fk5Var.invalidate();
                return;
            case 4:
                vt5 vt5Var = (vt5) obj;
                vt5Var.a.getPainting().c(null, vt5Var.a.getCurrentColor(), true, null);
                vt5Var.r = null;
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
                cw5 cw5Var = (cw5) obj;
                cw5Var.a = null;
                cw5Var.b = false;
                return;
            case 7:
                cy5 cy5Var = (cy5) obj;
                yx5 yx5Var = cy5Var.C;
                if (yx5Var != null) {
                    yx5Var.setProgress(1.0f);
                    cy5Var.C.invalidate();
                }
                cy5Var.y(1.0f);
                cy5Var.x0 = null;
                return;
            case 8:
                ec2 ec2Var = (ec2) obj;
                ((yz5) ec2Var.e).w1 = false;
                TextView[] textViewArr = (TextView[]) ec2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 9:
                k06 k06Var = (k06) obj;
                if (!k06Var.f) {
                    k06Var.c.setVisibility(8);
                    return;
                }
                return;
            case 10:
                super.onAnimationEnd(animator);
                r26 r26Var = (r26) obj;
                ImageView imageView = r26Var.c;
                r26Var.c = r26Var.d;
                r26Var.d = imageView;
                imageView.bringToFront();
                r26Var.d.setVisibility(8);
                r26Var.h = null;
                return;
            case 11:
                ((n66) obj).h.setVisibility(8);
                return;
            case 12:
                tg4 tg4Var = (tg4) obj;
                FrameLayout frameLayout = tg4Var.b;
                y81 y81Var = (y81) tg4Var.c;
                if (y81Var.getParent() != null) {
                    frameLayout.removeView(y81Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((gb) tg4Var.d);
                return;
            case 13:
                id6 id6Var = (id6) obj;
                nd6 nd6Var = id6Var.L;
                if (nd6Var != null && id6Var.J == nd6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    id6Var.K = ofFloat;
                    ofFloat.addUpdateListener(new yh4(this, (byte) 26));
                    id6Var.K.setStartDelay(3000L);
                    id6Var.K.setDuration(550L);
                    id6Var.K.setInterpolator(new LinearInterpolator());
                    id6Var.K.start();
                    return;
                }
                return;
            case 14:
                vg6 vg6Var = (vg6) obj;
                vg6Var.E = false;
                vg6Var.y0();
                return;
            case 15:
                ek6 ek6Var = (ek6) obj;
                if (ek6Var.s != null && ek6Var.n != null) {
                    ek6Var.r.setVisibility(4);
                    ek6Var.s = null;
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
                p97 p97Var = (p97) obj;
                p97Var.d0.h = null;
                p97Var.e(p97Var.T, p97Var.S);
                return;
            case 19:
                ((cb7) obj).U.setVisibility(8);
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
                z38 z38Var2 = (z38) ((dg0) obj).c;
                AnimatorSet animatorSet2 = (AnimatorSet) z38Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    z38Var2.e = null;
                    return;
                }
                return;
            case 28:
                h98 h98Var = (h98) obj;
                hi1 hi1Var = h98Var.Y;
                if (hi1Var != null) {
                    if (hi1Var.getParent() != null) {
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

    public ae5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
