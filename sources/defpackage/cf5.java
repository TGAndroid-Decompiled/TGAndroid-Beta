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
public final class cf5 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public cf5(jw5 jw5Var, RectF rectF) {
        this.a = (byte) 5;
        this.b = jw5Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 13:
                ((mi6) this.b).s = null;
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
                ((df5) obj).H = null;
                return;
            case 1:
                ni5 ni5Var = (ni5) obj;
                ni5Var.A0 = 1.0f;
                ni5Var.invalidate();
                return;
            case 2:
                es5 es5Var = (es5) obj;
                es5Var.a.getPainting().c(null, es5Var.a.getCurrentColor(), true, null);
                es5Var.r = null;
                return;
            case 3:
                r rVar = (r) obj;
                if (animator == rVar.c0) {
                    rVar.m();
                    rVar.setVisibility(4);
                    return;
                }
                return;
            case 4:
                ju5 ju5Var = (ju5) obj;
                ju5Var.a = null;
                ju5Var.b = false;
                return;
            case 5:
                jw5 jw5Var = (jw5) obj;
                fw5 fw5Var = jw5Var.C;
                if (fw5Var != null) {
                    fw5Var.setProgress(1.0f);
                    jw5Var.C.invalidate();
                }
                jw5Var.y(1.0f);
                jw5Var.x0 = null;
                return;
            case 6:
                xa2 xa2Var = (xa2) obj;
                ((fy5) xa2Var.e).A1 = false;
                TextView[] textViewArr = (TextView[]) xa2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                return;
            case 7:
                ry5 ry5Var = (ry5) obj;
                if (!ry5Var.f) {
                    ry5Var.c.setVisibility(8);
                    return;
                }
                return;
            case 8:
                super.onAnimationEnd(animator);
                z06 z06Var = (z06) obj;
                ImageView imageView = z06Var.c;
                z06Var.c = z06Var.d;
                z06Var.d = imageView;
                imageView.bringToFront();
                z06Var.d.setVisibility(8);
                z06Var.h = null;
                return;
            case 9:
                ((v46) obj).h.setVisibility(8);
                return;
            case 10:
                cf4 cf4Var = (cf4) obj;
                FrameLayout frameLayout = cf4Var.b;
                b81 b81Var = (b81) cf4Var.c;
                if (b81Var.getParent() != null) {
                    frameLayout.removeView(b81Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((gb) cf4Var.d);
                return;
            case 11:
                qb6 qb6Var = (qb6) obj;
                vb6 vb6Var = qb6Var.L;
                if (vb6Var != null && qb6Var.J == vb6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    qb6Var.K = ofFloat;
                    ofFloat.addUpdateListener(new gi4(this, (byte) 23));
                    qb6Var.K.setStartDelay(3000L);
                    qb6Var.K.setDuration(550L);
                    qb6Var.K.setInterpolator(new LinearInterpolator());
                    qb6Var.K.start();
                    return;
                }
                return;
            case 12:
                df6 df6Var = (df6) obj;
                df6Var.E = false;
                df6Var.x0();
                return;
            case 13:
                mi6 mi6Var = (mi6) obj;
                if (mi6Var.s != null && mi6Var.n != null) {
                    mi6Var.r.setVisibility(4);
                    mi6Var.s = null;
                    return;
                }
                return;
            case 14:
                jjc jjcVar = ((MediaController) obj).j0;
                if (jjcVar != null) {
                    jjcVar.f0();
                    return;
                }
                return;
            case 15:
                try {
                    ((jjc) obj).l0();
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 16:
                v77 v77Var = (v77) obj;
                v77Var.d0.h = null;
                v77Var.e(v77Var.T, v77Var.S);
                return;
            case 17:
                ((i97) obj).U.setVisibility(8);
                return;
            case 18:
                tr7 tr7Var = (tr7) obj;
                tr7Var.f = 1.0f;
                tr7Var.invalidate();
                return;
            case 19:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (animator.equals(notificationsCustomSettingsActivity.e)) {
                    notificationsCustomSettingsActivity.e = null;
                    return;
                }
                return;
            case 20:
                NumberTextView numberTextView = (NumberTextView) obj;
                numberTextView.d = null;
                numberTextView.b.clear();
                return;
            case 21:
                ty7 ty7Var = (ty7) obj;
                if (animator == ty7Var.r) {
                    ty7Var.f = ty7Var.h;
                    ty7Var.h = -1;
                    ty7Var.r = null;
                    return;
                }
                return;
            case 22:
                super.onAnimationEnd(animator);
                f08 f08Var = (f08) obj;
                ImageView imageView2 = f08Var.c;
                f08Var.c = f08Var.d;
                f08Var.d = imageView2;
                imageView2.bringToFront();
                f08Var.d.setVisibility(8);
                f08Var.h = null;
                return;
            case 23:
                k28 k28Var = (k28) obj;
                k28Var.T = null;
                k28Var.r.setText("");
                f28 f28Var = k28Var.s;
                int i = f28.n;
                f28Var.b(false);
                k28Var.setVisibility(8);
                k28Var.b0 = 0.0f;
                k28Var.h(0.0f);
                k28Var.setAlpha(0.0f);
                k28Var.j();
                return;
            case 24:
                AnimatorSet animatorSet = (AnimatorSet) obj;
                if (animatorSet != null) {
                    animatorSet.start();
                    return;
                }
                return;
            case 25:
                f28 f28Var2 = (f28) ((gf0) obj).c;
                AnimatorSet animatorSet2 = (AnimatorSet) f28Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    f28Var2.e = null;
                    return;
                }
                return;
            case 26:
                n78 n78Var = (n78) obj;
                ih1 ih1Var = n78Var.Y;
                if (ih1Var != null) {
                    if (ih1Var.getParent() != null) {
                        ((ViewGroup) n78Var.Y.getParent()).removeView(n78Var.Y);
                    }
                    n78Var.Y = null;
                }
                n78Var.a0 = null;
                super.onAnimationEnd(animator);
                return;
            case 27:
                m88 m88Var = (m88) obj;
                t98 t98Var = m88Var.c8;
                t98Var.invalidate();
                m88Var.setAnimatedTop(0);
                t98Var.L2 = true;
                View view = m88Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    m88Var.v2.setTranslationY(((1.0f - m88Var.getTopViewEnterProgress()) * m88Var.v2.getLayoutParams().height) + m88Var.I2);
                }
                t98Var.U1 = null;
                return;
            case 28:
                TextView[] textViewArr2 = ((q98) obj).c;
                textViewArr2[1].setVisibility(8);
                textViewArr2[0].setAlpha(1.0f);
                textViewArr2[0].setTranslationY(0.0f);
                return;
            default:
                ib8 ib8Var = (ib8) obj;
                if (animator.equals(ib8Var.n)) {
                    ib8Var.n = null;
                    return;
                }
                return;
        }
    }

    public cf5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
