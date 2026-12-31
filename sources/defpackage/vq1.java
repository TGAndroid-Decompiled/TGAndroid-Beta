package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class vq1 extends AnimatorListenerAdapter {
    public final byte a;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public vq1(jb2 jb2Var, rc9 rc9Var, int i, View view) {
        this.a = (byte) 1;
        this.e = jb2Var;
        this.c = rc9Var;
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
                wu1 wu1Var = (wu1) obj;
                wu1Var.l6 = true;
                ((e) wu1Var).fragmentBeginToShow = true;
                wu1Var.Ea = null;
                pm.i3(new ro1(this, (byte) 5), 32L);
                super.onAnimationEnd(animator);
                wu1Var.q1.invalidate();
                wu1Var.q1.setSkipBackgroundDrawing(false);
                wu1Var.Ba = false;
                wu1 wu1Var2 = (wu1) obj2;
                wu1Var2.Da = 0.0f;
                wu1Var2.fragmentView.invalidate();
                wu1Var2.E0.invalidate();
                wu1Var2.Ca = null;
                wu1Var.fragmentView.setAlpha(1.0f);
                ((Runnable) obj3).run();
                wu1Var.t1.setTranslationY(0.0f);
                wu1Var2.t1.setTranslationY(0.0f);
                wu1Var2.t1.getAvatarImageView().setTranslationY(0.0f);
                wu1Var.t1.getAvatarImageView().setScaleX(1.0f);
                wu1Var.t1.getAvatarImageView().setScaleY(1.0f);
                wu1Var.t1.getAvatarImageView().setAlpha(1.0f);
                wu1Var2.t1.getAvatarImageView().setScaleX(1.0f);
                wu1Var2.t1.getAvatarImageView().setScaleY(1.0f);
                wu1Var2.t1.getAvatarImageView().setAlpha(1.0f);
                xz1 xz1Var = wu1Var2.f1;
                if (xz1Var != null) {
                    xz1Var.setAlpha(1.0f);
                    return;
                }
                return;
            case 1:
                animator.removeAllListeners();
                jb2 jb2Var = (jb2) obj3;
                rc9 rc9Var = (rc9) obj2;
                jb2Var.X(rc9Var.a);
                View view = rc9Var.a;
                if (view instanceof hc2) {
                    hc2 hc2Var = (hc2) view;
                    if (hc2Var.bc) {
                        hc2Var.bc = false;
                        hc2Var.setVisibility(0);
                    }
                    u77 currentMessagesGroup = hc2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        t77 t77Var = currentMessagesGroup.m;
                        t77Var.n = 1.0f;
                        t77Var.h = 0.0f;
                        t77Var.f = 0.0f;
                        t77Var.g = 0.0f;
                        t77Var.e = 0.0f;
                        t77Var.j = false;
                    }
                }
                if (jb2Var.z.remove(rc9Var)) {
                    jb2Var.v(rc9Var);
                    jb2Var.G();
                    return;
                }
                return;
            case 2:
                d05 d05Var = (d05) obj3;
                d05Var.g0 = null;
                LinearLayout linearLayout = (LinearLayout) obj2;
                d05Var.f.removeView(linearLayout);
                linearLayout.setTranslationX(0.0f);
                linearLayout.setAlpha(1.0f);
                LinearLayout linearLayout2 = (LinearLayout) obj;
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                linearLayout2.setAlpha(1.0f);
                d05Var.h.scrollTo(0, this.b);
                d05Var.H.set(d05Var.i0);
                d05Var.requestLayout();
                d05Var.invalidate();
                return;
            case 3:
                j26 j26Var = (j26) obj3;
                j26Var.K0 = j26Var.L0;
                j26Var.L0 = -1;
                j26Var.J0.invalidate();
                ViewGroup viewGroup = (ViewGroup) obj2;
                if (viewGroup != null && ((ViewGroup) obj) != null) {
                    viewGroup.setVisibility(8);
                }
                if (animator == j26Var.N0) {
                    j26Var.N0 = null;
                    return;
                }
                return;
            default:
                g38 g38Var = (g38) obj3;
                g38Var.C0 = g38Var.D0;
                g38Var.D0 = -1;
                g38Var.A0.invalidate();
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null && ((ViewGroup) obj) != null) {
                    viewGroup2.setVisibility(8);
                }
                if (animator == g38Var.F0) {
                    g38Var.F0 = null;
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
                i = ((e) ((wu1) obj3)).currentAccount;
                this.b = ws7.f(i).p(null, this.b, true);
                return;
            case 1:
                return;
            case 2:
            default:
                super.onAnimationStart(animator);
                return;
            case 3:
                j26 j26Var = (j26) obj2;
                j38 j38Var = j26Var.P0;
                if (((ViewGroup) obj) != null && (viewGroup = (ViewGroup) obj3) != null) {
                    viewGroup.setVisibility(0);
                }
                if (this.b == 2) {
                    j26Var.setTextWeightRange(j26Var.w0);
                    return;
                }
                c21 currentBrush = j26Var.A0.getCurrentBrush();
                if (!(currentBrush instanceof w11) && !(currentBrush instanceof y11)) {
                    j38Var.b(0.05f, 1.0f);
                    return;
                } else {
                    j38Var.b(0.4f, 1.75f);
                    return;
                }
            case 4:
                g38 g38Var = (g38) obj2;
                j38 j38Var2 = g38Var.H0;
                if (((ViewGroup) obj) != null && (viewGroup2 = (ViewGroup) obj3) != null) {
                    viewGroup2.setVisibility(0);
                }
                if (this.b == 2) {
                    g38Var.setTextWeightRange(g38Var.n0);
                    return;
                }
                c21 currentBrush2 = g38Var.s0.getCurrentBrush();
                if (!(currentBrush2 instanceof w11) && !(currentBrush2 instanceof y11)) {
                    j38Var2.b(0.05f, 1.0f);
                    return;
                } else {
                    j38Var2.b(0.4f, 1.75f);
                    return;
                }
        }
    }

    public vq1(FrameLayout frameLayout, ViewGroup viewGroup, ViewGroup viewGroup2, int i, byte b) {
        this.a = b;
        this.e = frameLayout;
        this.c = viewGroup;
        this.d = viewGroup2;
        this.b = i;
    }

    public vq1(wu1 wu1Var, wu1 wu1Var2, Runnable runnable) {
        this.a = (byte) 0;
        this.d = wu1Var;
        this.c = wu1Var2;
        this.e = runnable;
    }

    private final void a(Animator animator) {
    }
}
