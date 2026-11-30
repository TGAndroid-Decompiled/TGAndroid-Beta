package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class gq1 extends AnimatorListenerAdapter {
    public final byte a;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public gq1(jb2 jb2Var, ub9 ub9Var, int i, View view) {
        this.a = (byte) 1;
        this.e = jb2Var;
        this.c = ub9Var;
        this.b = i;
        this.d = view;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 1:
                if (this.b != 0) {
                    ((View) this.d).setTranslationY(0.0f);
                    return;
                }
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                cv1 cv1Var = (cv1) obj;
                cv1Var.g6 = true;
                ((e) cv1Var).fragmentBeginToShow = true;
                cv1Var.ua = null;
                hl.e3(new io1(this, (byte) 2), 32L);
                super.onAnimationEnd(animator);
                cv1Var.m1.invalidate();
                cv1Var.m1.setSkipBackgroundDrawing(false);
                cv1Var.ra = false;
                cv1 cv1Var2 = (cv1) obj2;
                cv1Var2.ta = 0.0f;
                cv1Var2.fragmentView.invalidate();
                cv1Var2.A0.invalidate();
                cv1Var2.sa = null;
                cv1Var.fragmentView.setAlpha(1.0f);
                ((Runnable) obj3).run();
                cv1Var.p1.setTranslationY(0.0f);
                cv1Var2.p1.setTranslationY(0.0f);
                cv1Var2.p1.getAvatarImageView().setTranslationY(0.0f);
                cv1Var.p1.getAvatarImageView().setScaleX(1.0f);
                cv1Var.p1.getAvatarImageView().setScaleY(1.0f);
                cv1Var.p1.getAvatarImageView().setAlpha(1.0f);
                cv1Var2.p1.getAvatarImageView().setScaleX(1.0f);
                cv1Var2.p1.getAvatarImageView().setScaleY(1.0f);
                cv1Var2.p1.getAvatarImageView().setAlpha(1.0f);
                zz1 zz1Var = cv1Var2.b1;
                if (zz1Var != null) {
                    zz1Var.setAlpha(1.0f);
                    return;
                }
                return;
            case 1:
                animator.removeAllListeners();
                jb2 jb2Var = (jb2) obj3;
                ub9 ub9Var = (ub9) obj2;
                jb2Var.W(ub9Var.a);
                View view = ub9Var.a;
                if (view instanceof fc2) {
                    fc2 fc2Var = (fc2) view;
                    if (fc2Var.Bb) {
                        fc2Var.Bb = false;
                        fc2Var.setVisibility(0);
                    }
                    v67 currentMessagesGroup = fc2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        u67 u67Var = currentMessagesGroup.m;
                        u67Var.n = 1.0f;
                        u67Var.h = 0.0f;
                        u67Var.f = 0.0f;
                        u67Var.g = 0.0f;
                        u67Var.e = 0.0f;
                        u67Var.j = false;
                    }
                }
                if (jb2Var.z.remove(ub9Var)) {
                    jb2Var.v(ub9Var);
                    jb2Var.G();
                    return;
                }
                return;
            case 2:
                rx4 rx4Var = (rx4) obj3;
                rx4Var.d0 = null;
                LinearLayout linearLayout = (LinearLayout) obj2;
                rx4Var.f.removeView(linearLayout);
                linearLayout.setTranslationX(0.0f);
                linearLayout.setAlpha(1.0f);
                LinearLayout linearLayout2 = (LinearLayout) obj;
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                linearLayout2.setAlpha(1.0f);
                rx4Var.h.scrollTo(0, this.b);
                rx4Var.E.set(rx4Var.f0);
                rx4Var.requestLayout();
                rx4Var.invalidate();
                return;
            case 3:
                b16 b16Var = (b16) obj3;
                b16Var.W0 = b16Var.X0;
                b16Var.X0 = -1;
                b16Var.V0.invalidate();
                ViewGroup viewGroup = (ViewGroup) obj2;
                if (viewGroup != null && ((ViewGroup) obj) != null) {
                    viewGroup.setVisibility(8);
                }
                if (animator == b16Var.Z0) {
                    b16Var.Z0 = null;
                    return;
                }
                return;
            default:
                h08 h08Var = (h08) obj3;
                h08Var.O0 = h08Var.P0;
                h08Var.P0 = -1;
                h08Var.M0.invalidate();
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null && ((ViewGroup) obj) != null) {
                    viewGroup2.setVisibility(8);
                }
                if (animator == h08Var.R0) {
                    h08Var.R0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        int i;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.e;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                super.onAnimationStart(animator);
                i = ((e) ((cv1) obj3)).currentAccount;
                this.b = lq7.f(i).p(null, this.b, true);
                return;
            case 1:
                return;
            case 2:
            default:
                super.onAnimationStart(animator);
                return;
            case 3:
                b16 b16Var = (b16) obj2;
                k08 k08Var = b16Var.b1;
                if (((ViewGroup) obj) != null && (viewGroup = (ViewGroup) obj3) != null) {
                    viewGroup.setVisibility(0);
                }
                if (this.b == 2) {
                    b16Var.setTextWeightRange(b16Var.I0);
                    return;
                }
                w01 currentBrush = b16Var.M0.getCurrentBrush();
                if (!(currentBrush instanceof q01) && !(currentBrush instanceof s01)) {
                    k08Var.b(0.05f, 1.0f);
                    return;
                } else {
                    k08Var.b(0.4f, 1.75f);
                    return;
                }
            case 4:
                h08 h08Var = (h08) obj2;
                k08 k08Var2 = h08Var.T0;
                if (((ViewGroup) obj) != null && (viewGroup2 = (ViewGroup) obj3) != null) {
                    viewGroup2.setVisibility(0);
                }
                if (this.b == 2) {
                    h08Var.setTextWeightRange(h08Var.z0);
                    return;
                }
                w01 currentBrush2 = h08Var.E0.getCurrentBrush();
                if (!(currentBrush2 instanceof q01) && !(currentBrush2 instanceof s01)) {
                    k08Var2.b(0.05f, 1.0f);
                    return;
                } else {
                    k08Var2.b(0.4f, 1.75f);
                    return;
                }
        }
    }

    public gq1(FrameLayout frameLayout, ViewGroup viewGroup, ViewGroup viewGroup2, int i, byte b) {
        this.a = b;
        this.e = frameLayout;
        this.c = viewGroup;
        this.d = viewGroup2;
        this.b = i;
    }

    public gq1(cv1 cv1Var, cv1 cv1Var2, Runnable runnable) {
        this.a = (byte) 0;
        this.d = cv1Var;
        this.c = cv1Var2;
        this.e = runnable;
    }

    private final void a(Animator animator) {
    }
}
