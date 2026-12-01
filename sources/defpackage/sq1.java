package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class sq1 extends AnimatorListenerAdapter {
    public final byte a;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public sq1(cc2 cc2Var, zc9 zc9Var, int i, View view) {
        this.a = (byte) 1;
        this.e = cc2Var;
        this.c = zc9Var;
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
                ov1 ov1Var = (ov1) obj;
                ov1Var.g6 = true;
                ((e) ov1Var).fragmentBeginToShow = true;
                ov1Var.ua = null;
                gl.e3(new no1(this, (byte) 4), 32L);
                super.onAnimationEnd(animator);
                ov1Var.m1.invalidate();
                ov1Var.m1.setSkipBackgroundDrawing(false);
                ov1Var.ra = false;
                ov1 ov1Var2 = (ov1) obj2;
                ov1Var2.ta = 0.0f;
                ov1Var2.fragmentView.invalidate();
                ov1Var2.A0.invalidate();
                ov1Var2.sa = null;
                ov1Var.fragmentView.setAlpha(1.0f);
                ((Runnable) obj3).run();
                ov1Var.p1.setTranslationY(0.0f);
                ov1Var2.p1.setTranslationY(0.0f);
                ov1Var2.p1.getAvatarImageView().setTranslationY(0.0f);
                ov1Var.p1.getAvatarImageView().setScaleX(1.0f);
                ov1Var.p1.getAvatarImageView().setScaleY(1.0f);
                ov1Var.p1.getAvatarImageView().setAlpha(1.0f);
                ov1Var2.p1.getAvatarImageView().setScaleX(1.0f);
                ov1Var2.p1.getAvatarImageView().setScaleY(1.0f);
                ov1Var2.p1.getAvatarImageView().setAlpha(1.0f);
                k02 k02Var = ov1Var2.b1;
                if (k02Var != null) {
                    k02Var.setAlpha(1.0f);
                    return;
                }
                return;
            case 1:
                animator.removeAllListeners();
                cc2 cc2Var = (cc2) obj3;
                zc9 zc9Var = (zc9) obj2;
                cc2Var.W(zc9Var.a);
                View view = zc9Var.a;
                if (view instanceof yc2) {
                    yc2 yc2Var = (yc2) view;
                    if (yc2Var.Bb) {
                        yc2Var.Bb = false;
                        yc2Var.setVisibility(0);
                    }
                    u77 currentMessagesGroup = yc2Var.getCurrentMessagesGroup();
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
                if (cc2Var.z.remove(zc9Var)) {
                    cc2Var.v(zc9Var);
                    cc2Var.G();
                    return;
                }
                return;
            case 2:
                ny4 ny4Var = (ny4) obj3;
                ny4Var.d0 = null;
                LinearLayout linearLayout = (LinearLayout) obj2;
                ny4Var.f.removeView(linearLayout);
                linearLayout.setTranslationX(0.0f);
                linearLayout.setAlpha(1.0f);
                LinearLayout linearLayout2 = (LinearLayout) obj;
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                linearLayout2.setAlpha(1.0f);
                ny4Var.h.scrollTo(0, this.b);
                ny4Var.E.set(ny4Var.f0);
                ny4Var.requestLayout();
                ny4Var.invalidate();
                return;
            case 3:
                y16 y16Var = (y16) obj3;
                y16Var.W0 = y16Var.X0;
                y16Var.X0 = -1;
                y16Var.V0.invalidate();
                ViewGroup viewGroup = (ViewGroup) obj2;
                if (viewGroup != null && ((ViewGroup) obj) != null) {
                    viewGroup.setVisibility(8);
                }
                if (animator == y16Var.Z0) {
                    y16Var.Z0 = null;
                    return;
                }
                return;
            default:
                m18 m18Var = (m18) obj3;
                m18Var.O0 = m18Var.P0;
                m18Var.P0 = -1;
                m18Var.M0.invalidate();
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null && ((ViewGroup) obj) != null) {
                    viewGroup2.setVisibility(8);
                }
                if (animator == m18Var.R0) {
                    m18Var.R0 = null;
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
                i = ((e) ((ov1) obj3)).currentAccount;
                this.b = or7.f(i).p(null, this.b, true);
                return;
            case 1:
                return;
            case 2:
            default:
                super.onAnimationStart(animator);
                return;
            case 3:
                y16 y16Var = (y16) obj2;
                p18 p18Var = y16Var.b1;
                if (((ViewGroup) obj) != null && (viewGroup = (ViewGroup) obj3) != null) {
                    viewGroup.setVisibility(0);
                }
                if (this.b == 2) {
                    y16Var.setTextWeightRange(y16Var.I0);
                    return;
                }
                h11 currentBrush = y16Var.M0.getCurrentBrush();
                if (!(currentBrush instanceof b11) && !(currentBrush instanceof d11)) {
                    p18Var.b(0.05f, 1.0f);
                    return;
                } else {
                    p18Var.b(0.4f, 1.75f);
                    return;
                }
            case 4:
                m18 m18Var = (m18) obj2;
                p18 p18Var2 = m18Var.T0;
                if (((ViewGroup) obj) != null && (viewGroup2 = (ViewGroup) obj3) != null) {
                    viewGroup2.setVisibility(0);
                }
                if (this.b == 2) {
                    m18Var.setTextWeightRange(m18Var.z0);
                    return;
                }
                h11 currentBrush2 = m18Var.E0.getCurrentBrush();
                if (!(currentBrush2 instanceof b11) && !(currentBrush2 instanceof d11)) {
                    p18Var2.b(0.05f, 1.0f);
                    return;
                } else {
                    p18Var2.b(0.4f, 1.75f);
                    return;
                }
        }
    }

    public sq1(FrameLayout frameLayout, ViewGroup viewGroup, ViewGroup viewGroup2, int i, byte b) {
        this.a = b;
        this.e = frameLayout;
        this.c = viewGroup;
        this.d = viewGroup2;
        this.b = i;
    }

    public sq1(ov1 ov1Var, ov1 ov1Var2, Runnable runnable) {
        this.a = (byte) 0;
        this.d = ov1Var;
        this.c = ov1Var2;
        this.e = runnable;
    }

    private final void a(Animator animator) {
    }
}
