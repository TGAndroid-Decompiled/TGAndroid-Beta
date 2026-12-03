package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class gr1 extends AnimatorListenerAdapter {
    public final byte a;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public gr1(qc2 qc2Var, pd9 pd9Var, int i, View view) {
        this.a = (byte) 1;
        this.e = qc2Var;
        this.c = pd9Var;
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
                cw1 cw1Var = (cw1) obj;
                cw1Var.g6 = true;
                ((e) cw1Var).fragmentBeginToShow = true;
                cw1Var.ua = null;
                pl.f3(new cp1(this, (byte) 4), 32L);
                super.onAnimationEnd(animator);
                cw1Var.m1.invalidate();
                cw1Var.m1.setSkipBackgroundDrawing(false);
                cw1Var.ra = false;
                cw1 cw1Var2 = (cw1) obj2;
                cw1Var2.ta = 0.0f;
                cw1Var2.fragmentView.invalidate();
                cw1Var2.A0.invalidate();
                cw1Var2.sa = null;
                cw1Var.fragmentView.setAlpha(1.0f);
                ((Runnable) obj3).run();
                cw1Var.p1.setTranslationY(0.0f);
                cw1Var2.p1.setTranslationY(0.0f);
                cw1Var2.p1.getAvatarImageView().setTranslationY(0.0f);
                cw1Var.p1.getAvatarImageView().setScaleX(1.0f);
                cw1Var.p1.getAvatarImageView().setScaleY(1.0f);
                cw1Var.p1.getAvatarImageView().setAlpha(1.0f);
                cw1Var2.p1.getAvatarImageView().setScaleX(1.0f);
                cw1Var2.p1.getAvatarImageView().setScaleY(1.0f);
                cw1Var2.p1.getAvatarImageView().setAlpha(1.0f);
                y02 y02Var = cw1Var2.b1;
                if (y02Var != null) {
                    y02Var.setAlpha(1.0f);
                    return;
                }
                return;
            case 1:
                animator.removeAllListeners();
                qc2 qc2Var = (qc2) obj3;
                pd9 pd9Var = (pd9) obj2;
                qc2Var.W(pd9Var.a);
                View view = pd9Var.a;
                if (view instanceof md2) {
                    md2 md2Var = (md2) view;
                    if (md2Var.Eb) {
                        md2Var.Eb = false;
                        md2Var.setVisibility(0);
                    }
                    p87 currentMessagesGroup = md2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        o87 o87Var = currentMessagesGroup.m;
                        o87Var.n = 1.0f;
                        o87Var.h = 0.0f;
                        o87Var.f = 0.0f;
                        o87Var.g = 0.0f;
                        o87Var.e = 0.0f;
                        o87Var.j = false;
                    }
                }
                if (qc2Var.z.remove(pd9Var)) {
                    qc2Var.v(pd9Var);
                    qc2Var.G();
                    return;
                }
                return;
            case 2:
                jz4 jz4Var = (jz4) obj3;
                jz4Var.d0 = null;
                LinearLayout linearLayout = (LinearLayout) obj2;
                jz4Var.f.removeView(linearLayout);
                linearLayout.setTranslationX(0.0f);
                linearLayout.setAlpha(1.0f);
                LinearLayout linearLayout2 = (LinearLayout) obj;
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                linearLayout2.setAlpha(1.0f);
                jz4Var.h.scrollTo(0, this.b);
                jz4Var.E.set(jz4Var.f0);
                jz4Var.requestLayout();
                jz4Var.invalidate();
                return;
            case 3:
                u26 u26Var = (u26) obj3;
                u26Var.a1 = u26Var.b1;
                u26Var.b1 = -1;
                u26Var.Z0.invalidate();
                ViewGroup viewGroup = (ViewGroup) obj2;
                if (viewGroup != null && ((ViewGroup) obj) != null) {
                    viewGroup.setVisibility(8);
                }
                if (animator == u26Var.d1) {
                    u26Var.d1 = null;
                    return;
                }
                return;
            default:
                c28 c28Var = (c28) obj3;
                c28Var.S0 = c28Var.T0;
                c28Var.T0 = -1;
                c28Var.Q0.invalidate();
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null && ((ViewGroup) obj) != null) {
                    viewGroup2.setVisibility(8);
                }
                if (animator == c28Var.V0) {
                    c28Var.V0 = null;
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
                i = ((e) ((cw1) obj3)).currentAccount;
                this.b = es7.f(i).p(null, this.b, true);
                return;
            case 1:
                return;
            case 2:
            default:
                super.onAnimationStart(animator);
                return;
            case 3:
                u26 u26Var = (u26) obj2;
                f28 f28Var = u26Var.f1;
                if (((ViewGroup) obj) != null && (viewGroup = (ViewGroup) obj3) != null) {
                    viewGroup.setVisibility(0);
                }
                if (this.b == 2) {
                    u26Var.setTextWeightRange(u26Var.M0);
                    return;
                }
                u11 currentBrush = u26Var.Q0.getCurrentBrush();
                if (!(currentBrush instanceof o11) && !(currentBrush instanceof q11)) {
                    f28Var.b(0.05f, 1.0f);
                    return;
                } else {
                    f28Var.b(0.4f, 1.75f);
                    return;
                }
            case 4:
                c28 c28Var = (c28) obj2;
                f28 f28Var2 = c28Var.X0;
                if (((ViewGroup) obj) != null && (viewGroup2 = (ViewGroup) obj3) != null) {
                    viewGroup2.setVisibility(0);
                }
                if (this.b == 2) {
                    c28Var.setTextWeightRange(c28Var.D0);
                    return;
                }
                u11 currentBrush2 = c28Var.I0.getCurrentBrush();
                if (!(currentBrush2 instanceof o11) && !(currentBrush2 instanceof q11)) {
                    f28Var2.b(0.05f, 1.0f);
                    return;
                } else {
                    f28Var2.b(0.4f, 1.75f);
                    return;
                }
        }
    }

    public gr1(FrameLayout frameLayout, ViewGroup viewGroup, ViewGroup viewGroup2, int i, byte b) {
        this.a = b;
        this.e = frameLayout;
        this.c = viewGroup;
        this.d = viewGroup2;
        this.b = i;
    }

    public gr1(cw1 cw1Var, cw1 cw1Var2, Runnable runnable) {
        this.a = (byte) 0;
        this.d = cw1Var;
        this.c = cw1Var2;
        this.e = runnable;
    }

    private final void a(Animator animator) {
    }
}
