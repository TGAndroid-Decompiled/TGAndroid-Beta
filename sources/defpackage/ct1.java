package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class ct1 extends AnimatorListenerAdapter {
    public final byte a;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ct1(ff2 ff2Var, vo9 vo9Var, int i, View view) {
        this.a = (byte) 1;
        this.e = ff2Var;
        this.c = vo9Var;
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
                wx1 wx1Var = (wx1) obj;
                wx1Var.k6 = true;
                ((e) wx1Var).fragmentBeginToShow = true;
                wx1Var.Da = null;
                cn.h3(new xq1(this, (byte) 5), 32L);
                super.onAnimationEnd(animator);
                wx1Var.q1.invalidate();
                wx1Var.q1.setSkipBackgroundDrawing(false);
                wx1Var.Aa = false;
                wx1 wx1Var2 = (wx1) obj2;
                wx1Var2.Ca = 0.0f;
                wx1Var2.fragmentView.invalidate();
                wx1Var2.E0.invalidate();
                wx1Var2.Ba = null;
                wx1Var.fragmentView.setAlpha(1.0f);
                ((Runnable) obj3).run();
                wx1Var.t1.setTranslationY(0.0f);
                wx1Var2.t1.setTranslationY(0.0f);
                wx1Var2.t1.getAvatarImageView().setTranslationY(0.0f);
                wx1Var.t1.getAvatarImageView().setScaleX(1.0f);
                wx1Var.t1.getAvatarImageView().setScaleY(1.0f);
                wx1Var.t1.getAvatarImageView().setAlpha(1.0f);
                wx1Var2.t1.getAvatarImageView().setScaleX(1.0f);
                wx1Var2.t1.getAvatarImageView().setScaleY(1.0f);
                wx1Var2.t1.getAvatarImageView().setAlpha(1.0f);
                a32 a32Var = wx1Var2.f1;
                if (a32Var != null) {
                    a32Var.setAlpha(1.0f);
                    return;
                }
                return;
            case 1:
                animator.removeAllListeners();
                ff2 ff2Var = (ff2) obj3;
                vo9 vo9Var = (vo9) obj2;
                ff2Var.X(vo9Var.a);
                View view = vo9Var.a;
                if (view instanceof dg2) {
                    dg2 dg2Var = (dg2) view;
                    if (dg2Var.Nb) {
                        dg2Var.Nb = false;
                        dg2Var.setVisibility(0);
                    }
                    lh7 currentMessagesGroup = dg2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        kh7 kh7Var = currentMessagesGroup.m;
                        kh7Var.n = 1.0f;
                        kh7Var.h = 0.0f;
                        kh7Var.f = 0.0f;
                        kh7Var.g = 0.0f;
                        kh7Var.e = 0.0f;
                        kh7Var.j = false;
                    }
                }
                if (ff2Var.z.remove(vo9Var)) {
                    ff2Var.v(vo9Var);
                    ff2Var.G();
                    return;
                }
                return;
            case 2:
                w65 w65Var = (w65) obj3;
                w65Var.g0 = null;
                LinearLayout linearLayout = (LinearLayout) obj2;
                w65Var.f.removeView(linearLayout);
                linearLayout.setTranslationX(0.0f);
                linearLayout.setAlpha(1.0f);
                LinearLayout linearLayout2 = (LinearLayout) obj;
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                linearLayout2.setAlpha(1.0f);
                w65Var.h.scrollTo(0, this.b);
                w65Var.H.set(w65Var.i0);
                w65Var.requestLayout();
                w65Var.invalidate();
                return;
            case 3:
                wb6 wb6Var = (wb6) obj3;
                wb6Var.K0 = wb6Var.L0;
                wb6Var.L0 = -1;
                wb6Var.J0.invalidate();
                ViewGroup viewGroup = (ViewGroup) obj2;
                if (viewGroup != null && ((ViewGroup) obj) != null) {
                    viewGroup.setVisibility(8);
                }
                if (animator == wb6Var.N0) {
                    wb6Var.N0 = null;
                    return;
                }
                return;
            default:
                xc8 xc8Var = (xc8) obj3;
                xc8Var.C0 = xc8Var.D0;
                xc8Var.D0 = -1;
                xc8Var.A0.invalidate();
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null && ((ViewGroup) obj) != null) {
                    viewGroup2.setVisibility(8);
                }
                if (animator == xc8Var.F0) {
                    xc8Var.F0 = null;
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
                i = ((e) ((wx1) obj3)).currentAccount;
                this.b = v28.f(i).p(null, this.b, true);
                return;
            case 1:
                return;
            case 2:
            default:
                super.onAnimationStart(animator);
                return;
            case 3:
                wb6 wb6Var = (wb6) obj2;
                ad8 ad8Var = wb6Var.P0;
                if (((ViewGroup) obj) != null && (viewGroup = (ViewGroup) obj3) != null) {
                    viewGroup.setVisibility(0);
                }
                if (this.b == 2) {
                    wb6Var.setTextWeightRange(wb6Var.w0);
                    return;
                }
                t31 currentBrush = wb6Var.A0.getCurrentBrush();
                if (!(currentBrush instanceof n31) && !(currentBrush instanceof p31)) {
                    ad8Var.b(0.05f, 1.0f);
                    return;
                } else {
                    ad8Var.b(0.4f, 1.75f);
                    return;
                }
            case 4:
                xc8 xc8Var = (xc8) obj2;
                ad8 ad8Var2 = xc8Var.H0;
                if (((ViewGroup) obj) != null && (viewGroup2 = (ViewGroup) obj3) != null) {
                    viewGroup2.setVisibility(0);
                }
                if (this.b == 2) {
                    xc8Var.setTextWeightRange(xc8Var.n0);
                    return;
                }
                t31 currentBrush2 = xc8Var.s0.getCurrentBrush();
                if (!(currentBrush2 instanceof n31) && !(currentBrush2 instanceof p31)) {
                    ad8Var2.b(0.05f, 1.0f);
                    return;
                } else {
                    ad8Var2.b(0.4f, 1.75f);
                    return;
                }
        }
    }

    public ct1(FrameLayout frameLayout, ViewGroup viewGroup, ViewGroup viewGroup2, int i, byte b) {
        this.a = b;
        this.e = frameLayout;
        this.c = viewGroup;
        this.d = viewGroup2;
        this.b = i;
    }

    public ct1(wx1 wx1Var, wx1 wx1Var2, Runnable runnable) {
        this.a = (byte) 0;
        this.d = wx1Var;
        this.c = wx1Var2;
        this.e = runnable;
    }

    private final void a(Animator animator) {
    }
}
