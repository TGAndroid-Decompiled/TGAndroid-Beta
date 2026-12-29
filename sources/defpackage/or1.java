package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class or1 extends AnimatorListenerAdapter {
    public final byte a;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public or1(rc2 rc2Var, ci9 ci9Var, int i, View view) {
        this.a = (byte) 1;
        this.e = rc2Var;
        this.c = ci9Var;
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
                yv1 yv1Var = (yv1) obj;
                yv1Var.l6 = true;
                ((e) yv1Var).fragmentBeginToShow = true;
                yv1Var.Ea = null;
                nm.i3(new jp1(this, (byte) 5), 32L);
                super.onAnimationEnd(animator);
                yv1Var.q1.invalidate();
                yv1Var.q1.setSkipBackgroundDrawing(false);
                yv1Var.Ba = false;
                yv1 yv1Var2 = (yv1) obj2;
                yv1Var2.Da = 0.0f;
                yv1Var2.fragmentView.invalidate();
                yv1Var2.E0.invalidate();
                yv1Var2.Ca = null;
                yv1Var.fragmentView.setAlpha(1.0f);
                ((Runnable) obj3).run();
                yv1Var.t1.setTranslationY(0.0f);
                yv1Var2.t1.setTranslationY(0.0f);
                yv1Var2.t1.getAvatarImageView().setTranslationY(0.0f);
                yv1Var.t1.getAvatarImageView().setScaleX(1.0f);
                yv1Var.t1.getAvatarImageView().setScaleY(1.0f);
                yv1Var.t1.getAvatarImageView().setAlpha(1.0f);
                yv1Var2.t1.getAvatarImageView().setScaleX(1.0f);
                yv1Var2.t1.getAvatarImageView().setScaleY(1.0f);
                yv1Var2.t1.getAvatarImageView().setAlpha(1.0f);
                b12 b12Var = yv1Var2.f1;
                if (b12Var != null) {
                    b12Var.setAlpha(1.0f);
                    return;
                }
                return;
            case 1:
                animator.removeAllListeners();
                rc2 rc2Var = (rc2) obj3;
                ci9 ci9Var = (ci9) obj2;
                rc2Var.X(ci9Var.a);
                View view = ci9Var.a;
                if (view instanceof pd2) {
                    pd2 pd2Var = (pd2) view;
                    if (pd2Var.bc) {
                        pd2Var.bc = false;
                        pd2Var.setVisibility(0);
                    }
                    xb7 currentMessagesGroup = pd2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        wb7 wb7Var = currentMessagesGroup.m;
                        wb7Var.n = 1.0f;
                        wb7Var.h = 0.0f;
                        wb7Var.f = 0.0f;
                        wb7Var.g = 0.0f;
                        wb7Var.e = 0.0f;
                        wb7Var.j = false;
                    }
                }
                if (rc2Var.z.remove(ci9Var)) {
                    rc2Var.v(ci9Var);
                    rc2Var.G();
                    return;
                }
                return;
            case 2:
                t25 t25Var = (t25) obj3;
                t25Var.g0 = null;
                LinearLayout linearLayout = (LinearLayout) obj2;
                t25Var.f.removeView(linearLayout);
                linearLayout.setTranslationX(0.0f);
                linearLayout.setAlpha(1.0f);
                LinearLayout linearLayout2 = (LinearLayout) obj;
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                linearLayout2.setAlpha(1.0f);
                t25Var.h.scrollTo(0, this.b);
                t25Var.H.set(t25Var.i0);
                t25Var.requestLayout();
                t25Var.invalidate();
                return;
            case 3:
                u56 u56Var = (u56) obj3;
                u56Var.K0 = u56Var.L0;
                u56Var.L0 = -1;
                u56Var.J0.invalidate();
                ViewGroup viewGroup = (ViewGroup) obj2;
                if (viewGroup != null && ((ViewGroup) obj) != null) {
                    viewGroup.setVisibility(8);
                }
                if (animator == u56Var.N0) {
                    u56Var.N0 = null;
                    return;
                }
                return;
            default:
                q78 q78Var = (q78) obj3;
                q78Var.C0 = q78Var.D0;
                q78Var.D0 = -1;
                q78Var.A0.invalidate();
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null && ((ViewGroup) obj) != null) {
                    viewGroup2.setVisibility(8);
                }
                if (animator == q78Var.F0) {
                    q78Var.F0 = null;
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
                i = ((e) ((yv1) obj3)).currentAccount;
                this.b = ex7.f(i).p(null, this.b, true);
                return;
            case 1:
                return;
            case 2:
            default:
                super.onAnimationStart(animator);
                return;
            case 3:
                u56 u56Var = (u56) obj2;
                t78 t78Var = u56Var.P0;
                if (((ViewGroup) obj) != null && (viewGroup = (ViewGroup) obj3) != null) {
                    viewGroup.setVisibility(0);
                }
                if (this.b == 2) {
                    u56Var.setTextWeightRange(u56Var.w0);
                    return;
                }
                o21 currentBrush = u56Var.A0.getCurrentBrush();
                if (!(currentBrush instanceof i21) && !(currentBrush instanceof k21)) {
                    t78Var.b(0.05f, 1.0f);
                    return;
                } else {
                    t78Var.b(0.4f, 1.75f);
                    return;
                }
            case 4:
                q78 q78Var = (q78) obj2;
                t78 t78Var2 = q78Var.H0;
                if (((ViewGroup) obj) != null && (viewGroup2 = (ViewGroup) obj3) != null) {
                    viewGroup2.setVisibility(0);
                }
                if (this.b == 2) {
                    q78Var.setTextWeightRange(q78Var.n0);
                    return;
                }
                o21 currentBrush2 = q78Var.s0.getCurrentBrush();
                if (!(currentBrush2 instanceof i21) && !(currentBrush2 instanceof k21)) {
                    t78Var2.b(0.05f, 1.0f);
                    return;
                } else {
                    t78Var2.b(0.4f, 1.75f);
                    return;
                }
        }
    }

    public or1(FrameLayout frameLayout, ViewGroup viewGroup, ViewGroup viewGroup2, int i, byte b) {
        this.a = b;
        this.e = frameLayout;
        this.c = viewGroup;
        this.d = viewGroup2;
        this.b = i;
    }

    public or1(yv1 yv1Var, yv1 yv1Var2, Runnable runnable) {
        this.a = (byte) 0;
        this.d = yv1Var;
        this.c = yv1Var2;
        this.e = runnable;
    }

    private final void a(Animator animator) {
    }
}
