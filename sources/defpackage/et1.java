package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class et1 extends AnimatorListenerAdapter {
    public final byte a;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public et1(gf2 gf2Var, vp9 vp9Var, int i, View view) {
        this.a = (byte) 1;
        this.e = gf2Var;
        this.c = vp9Var;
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
                yx1 yx1Var = (yx1) obj;
                yx1Var.k6 = true;
                ((e) yx1Var).fragmentBeginToShow = true;
                yx1Var.Da = null;
                cn.h3(new zq1(this, (byte) 5), 32L);
                super.onAnimationEnd(animator);
                yx1Var.q1.invalidate();
                yx1Var.q1.setSkipBackgroundDrawing(false);
                yx1Var.Aa = false;
                yx1 yx1Var2 = (yx1) obj2;
                yx1Var2.Ca = 0.0f;
                yx1Var2.fragmentView.invalidate();
                yx1Var2.E0.invalidate();
                yx1Var2.Ba = null;
                yx1Var.fragmentView.setAlpha(1.0f);
                ((Runnable) obj3).run();
                yx1Var.t1.setTranslationY(0.0f);
                yx1Var2.t1.setTranslationY(0.0f);
                yx1Var2.t1.getAvatarImageView().setTranslationY(0.0f);
                yx1Var.t1.getAvatarImageView().setScaleX(1.0f);
                yx1Var.t1.getAvatarImageView().setScaleY(1.0f);
                yx1Var.t1.getAvatarImageView().setAlpha(1.0f);
                yx1Var2.t1.getAvatarImageView().setScaleX(1.0f);
                yx1Var2.t1.getAvatarImageView().setScaleY(1.0f);
                yx1Var2.t1.getAvatarImageView().setAlpha(1.0f);
                c32 c32Var = yx1Var2.f1;
                if (c32Var != null) {
                    c32Var.setAlpha(1.0f);
                    return;
                }
                return;
            case 1:
                animator.removeAllListeners();
                gf2 gf2Var = (gf2) obj3;
                vp9 vp9Var = (vp9) obj2;
                gf2Var.X(vp9Var.a);
                View view = vp9Var.a;
                if (view instanceof eg2) {
                    eg2 eg2Var = (eg2) view;
                    if (eg2Var.Nb) {
                        eg2Var.Nb = false;
                        eg2Var.setVisibility(0);
                    }
                    ai7 currentMessagesGroup = eg2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        zh7 zh7Var = currentMessagesGroup.m;
                        zh7Var.n = 1.0f;
                        zh7Var.h = 0.0f;
                        zh7Var.f = 0.0f;
                        zh7Var.g = 0.0f;
                        zh7Var.e = 0.0f;
                        zh7Var.j = false;
                    }
                }
                if (gf2Var.z.remove(vp9Var)) {
                    gf2Var.v(vp9Var);
                    gf2Var.G();
                    return;
                }
                return;
            case 2:
                z65 z65Var = (z65) obj3;
                z65Var.g0 = null;
                LinearLayout linearLayout = (LinearLayout) obj2;
                z65Var.f.removeView(linearLayout);
                linearLayout.setTranslationX(0.0f);
                linearLayout.setAlpha(1.0f);
                LinearLayout linearLayout2 = (LinearLayout) obj;
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                linearLayout2.setAlpha(1.0f);
                z65Var.h.scrollTo(0, this.b);
                z65Var.H.set(z65Var.i0);
                z65Var.requestLayout();
                z65Var.invalidate();
                return;
            case 3:
                zb6 zb6Var = (zb6) obj3;
                zb6Var.K0 = zb6Var.L0;
                zb6Var.L0 = -1;
                zb6Var.J0.invalidate();
                ViewGroup viewGroup = (ViewGroup) obj2;
                if (viewGroup != null && ((ViewGroup) obj) != null) {
                    viewGroup.setVisibility(8);
                }
                if (animator == zb6Var.N0) {
                    zb6Var.N0 = null;
                    return;
                }
                return;
            default:
                xd8 xd8Var = (xd8) obj3;
                xd8Var.C0 = xd8Var.D0;
                xd8Var.D0 = -1;
                xd8Var.A0.invalidate();
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null && ((ViewGroup) obj) != null) {
                    viewGroup2.setVisibility(8);
                }
                if (animator == xd8Var.F0) {
                    xd8Var.F0 = null;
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
                i = ((e) ((yx1) obj3)).currentAccount;
                this.b = j38.f(i).p(null, this.b, true);
                return;
            case 1:
                return;
            case 2:
            default:
                super.onAnimationStart(animator);
                return;
            case 3:
                zb6 zb6Var = (zb6) obj2;
                ae8 ae8Var = zb6Var.P0;
                if (((ViewGroup) obj) != null && (viewGroup = (ViewGroup) obj3) != null) {
                    viewGroup.setVisibility(0);
                }
                if (this.b == 2) {
                    zb6Var.setTextWeightRange(zb6Var.w0);
                    return;
                }
                v31 currentBrush = zb6Var.A0.getCurrentBrush();
                if (!(currentBrush instanceof p31) && !(currentBrush instanceof r31)) {
                    ae8Var.b(0.05f, 1.0f);
                    return;
                } else {
                    ae8Var.b(0.4f, 1.75f);
                    return;
                }
            case 4:
                xd8 xd8Var = (xd8) obj2;
                ae8 ae8Var2 = xd8Var.H0;
                if (((ViewGroup) obj) != null && (viewGroup2 = (ViewGroup) obj3) != null) {
                    viewGroup2.setVisibility(0);
                }
                if (this.b == 2) {
                    xd8Var.setTextWeightRange(xd8Var.n0);
                    return;
                }
                v31 currentBrush2 = xd8Var.s0.getCurrentBrush();
                if (!(currentBrush2 instanceof p31) && !(currentBrush2 instanceof r31)) {
                    ae8Var2.b(0.05f, 1.0f);
                    return;
                } else {
                    ae8Var2.b(0.4f, 1.75f);
                    return;
                }
        }
    }

    public et1(FrameLayout frameLayout, ViewGroup viewGroup, ViewGroup viewGroup2, int i, byte b) {
        this.a = b;
        this.e = frameLayout;
        this.c = viewGroup;
        this.d = viewGroup2;
        this.b = i;
    }

    public et1(yx1 yx1Var, yx1 yx1Var2, Runnable runnable) {
        this.a = (byte) 0;
        this.d = yx1Var;
        this.c = yx1Var2;
        this.e = runnable;
    }

    private final void a(Animator animator) {
    }
}
