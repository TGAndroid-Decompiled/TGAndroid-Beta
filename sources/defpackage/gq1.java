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

    public gq1(ib2 ib2Var, na9 na9Var, int i, View view) {
        this.a = (byte) 1;
        this.e = ib2Var;
        this.c = na9Var;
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
                cv1Var.ta = null;
                gl.e3(new io1(this, (byte) 2), 32L);
                super.onAnimationEnd(animator);
                cv1Var.m1.invalidate();
                cv1Var.m1.setSkipBackgroundDrawing(false);
                cv1Var.qa = false;
                cv1 cv1Var2 = (cv1) obj2;
                cv1Var2.sa = 0.0f;
                cv1Var2.fragmentView.invalidate();
                cv1Var2.A0.invalidate();
                cv1Var2.ra = null;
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
                ib2 ib2Var = (ib2) obj3;
                na9 na9Var = (na9) obj2;
                ib2Var.W(na9Var.a);
                View view = na9Var.a;
                if (view instanceof ec2) {
                    ec2 ec2Var = (ec2) view;
                    if (ec2Var.Bb) {
                        ec2Var.Bb = false;
                        ec2Var.setVisibility(0);
                    }
                    t57 currentMessagesGroup = ec2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        s57 s57Var = currentMessagesGroup.m;
                        s57Var.n = 1.0f;
                        s57Var.h = 0.0f;
                        s57Var.f = 0.0f;
                        s57Var.g = 0.0f;
                        s57Var.e = 0.0f;
                        s57Var.j = false;
                    }
                }
                if (ib2Var.z.remove(na9Var)) {
                    ib2Var.v(na9Var);
                    ib2Var.G();
                    return;
                }
                return;
            case 2:
                ww4 ww4Var = (ww4) obj3;
                ww4Var.d0 = null;
                LinearLayout linearLayout = (LinearLayout) obj2;
                ww4Var.f.removeView(linearLayout);
                linearLayout.setTranslationX(0.0f);
                linearLayout.setAlpha(1.0f);
                LinearLayout linearLayout2 = (LinearLayout) obj;
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                linearLayout2.setAlpha(1.0f);
                ww4Var.h.scrollTo(0, this.b);
                ww4Var.E.set(ww4Var.f0);
                ww4Var.requestLayout();
                ww4Var.invalidate();
                return;
            case 3:
                yz5 yz5Var = (yz5) obj3;
                yz5Var.Q0 = yz5Var.R0;
                yz5Var.R0 = -1;
                yz5Var.P0.invalidate();
                ViewGroup viewGroup = (ViewGroup) obj2;
                if (viewGroup != null && ((ViewGroup) obj) != null) {
                    viewGroup.setVisibility(8);
                }
                if (animator == yz5Var.T0) {
                    yz5Var.T0 = null;
                    return;
                }
                return;
            default:
                az7 az7Var = (az7) obj3;
                az7Var.I0 = az7Var.J0;
                az7Var.J0 = -1;
                az7Var.G0.invalidate();
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null && ((ViewGroup) obj) != null) {
                    viewGroup2.setVisibility(8);
                }
                if (animator == az7Var.L0) {
                    az7Var.L0 = null;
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
                this.b = ep7.f(i).p(null, this.b, true);
                return;
            case 1:
                return;
            case 2:
            default:
                super.onAnimationStart(animator);
                return;
            case 3:
                yz5 yz5Var = (yz5) obj2;
                dz7 dz7Var = yz5Var.V0;
                if (((ViewGroup) obj) != null && (viewGroup = (ViewGroup) obj3) != null) {
                    viewGroup.setVisibility(0);
                }
                if (this.b == 2) {
                    yz5Var.setTextWeightRange(yz5Var.C0);
                    return;
                }
                w01 currentBrush = yz5Var.G0.getCurrentBrush();
                if (!(currentBrush instanceof q01) && !(currentBrush instanceof s01)) {
                    dz7Var.b(0.05f, 1.0f);
                    return;
                } else {
                    dz7Var.b(0.4f, 1.75f);
                    return;
                }
            case 4:
                az7 az7Var = (az7) obj2;
                dz7 dz7Var2 = az7Var.N0;
                if (((ViewGroup) obj) != null && (viewGroup2 = (ViewGroup) obj3) != null) {
                    viewGroup2.setVisibility(0);
                }
                if (this.b == 2) {
                    az7Var.setTextWeightRange(az7Var.t0);
                    return;
                }
                w01 currentBrush2 = az7Var.y0.getCurrentBrush();
                if (!(currentBrush2 instanceof q01) && !(currentBrush2 instanceof s01)) {
                    dz7Var2.b(0.05f, 1.0f);
                    return;
                } else {
                    dz7Var2.b(0.4f, 1.75f);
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
