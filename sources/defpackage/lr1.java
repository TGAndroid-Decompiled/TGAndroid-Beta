package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class lr1 extends AnimatorListenerAdapter {
    public final byte a;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public lr1(uc2 uc2Var, ef9 ef9Var, int i, View view) {
        this.a = (byte) 1;
        this.e = uc2Var;
        this.c = ef9Var;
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
                gw1 gw1Var = (gw1) obj;
                gw1Var.g6 = true;
                ((e) gw1Var).fragmentBeginToShow = true;
                gw1Var.ua = null;
                ul.f3(new hp1(this, (byte) 4), 32L);
                super.onAnimationEnd(animator);
                gw1Var.m1.invalidate();
                gw1Var.m1.setSkipBackgroundDrawing(false);
                gw1Var.ra = false;
                gw1 gw1Var2 = (gw1) obj2;
                gw1Var2.ta = 0.0f;
                gw1Var2.fragmentView.invalidate();
                gw1Var2.A0.invalidate();
                gw1Var2.sa = null;
                gw1Var.fragmentView.setAlpha(1.0f);
                ((Runnable) obj3).run();
                gw1Var.p1.setTranslationY(0.0f);
                gw1Var2.p1.setTranslationY(0.0f);
                gw1Var2.p1.getAvatarImageView().setTranslationY(0.0f);
                gw1Var.p1.getAvatarImageView().setScaleX(1.0f);
                gw1Var.p1.getAvatarImageView().setScaleY(1.0f);
                gw1Var.p1.getAvatarImageView().setAlpha(1.0f);
                gw1Var2.p1.getAvatarImageView().setScaleX(1.0f);
                gw1Var2.p1.getAvatarImageView().setScaleY(1.0f);
                gw1Var2.p1.getAvatarImageView().setAlpha(1.0f);
                c12 c12Var = gw1Var2.b1;
                if (c12Var != null) {
                    c12Var.setAlpha(1.0f);
                    return;
                }
                return;
            case 1:
                animator.removeAllListeners();
                uc2 uc2Var = (uc2) obj3;
                ef9 ef9Var = (ef9) obj2;
                uc2Var.W(ef9Var.a);
                View view = ef9Var.a;
                if (view instanceof qd2) {
                    qd2 qd2Var = (qd2) view;
                    if (qd2Var.Db) {
                        qd2Var.Db = false;
                        qd2Var.setVisibility(0);
                    }
                    f97 currentMessagesGroup = qd2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        e97 e97Var = currentMessagesGroup.m;
                        e97Var.n = 1.0f;
                        e97Var.h = 0.0f;
                        e97Var.f = 0.0f;
                        e97Var.g = 0.0f;
                        e97Var.e = 0.0f;
                        e97Var.j = false;
                    }
                }
                if (uc2Var.z.remove(ef9Var)) {
                    uc2Var.v(ef9Var);
                    uc2Var.G();
                    return;
                }
                return;
            case 2:
                xz4 xz4Var = (xz4) obj3;
                xz4Var.d0 = null;
                LinearLayout linearLayout = (LinearLayout) obj2;
                xz4Var.f.removeView(linearLayout);
                linearLayout.setTranslationX(0.0f);
                linearLayout.setAlpha(1.0f);
                LinearLayout linearLayout2 = (LinearLayout) obj;
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                linearLayout2.setAlpha(1.0f);
                xz4Var.h.scrollTo(0, this.b);
                xz4Var.E.set(xz4Var.f0);
                xz4Var.requestLayout();
                xz4Var.invalidate();
                return;
            case 3:
                i36 i36Var = (i36) obj3;
                i36Var.G0 = i36Var.H0;
                i36Var.H0 = -1;
                i36Var.F0.invalidate();
                ViewGroup viewGroup = (ViewGroup) obj2;
                if (viewGroup != null && ((ViewGroup) obj) != null) {
                    viewGroup.setVisibility(8);
                }
                if (animator == i36Var.J0) {
                    i36Var.J0 = null;
                    return;
                }
                return;
            default:
                q38 q38Var = (q38) obj3;
                q38Var.y0 = q38Var.z0;
                q38Var.z0 = -1;
                q38Var.w0.invalidate();
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null && ((ViewGroup) obj) != null) {
                    viewGroup2.setVisibility(8);
                }
                if (animator == q38Var.B0) {
                    q38Var.B0 = null;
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
                i = ((e) ((gw1) obj3)).currentAccount;
                this.b = yt7.f(i).p(null, this.b, true);
                return;
            case 1:
                return;
            case 2:
            default:
                super.onAnimationStart(animator);
                return;
            case 3:
                i36 i36Var = (i36) obj2;
                t38 t38Var = i36Var.L0;
                if (((ViewGroup) obj) != null && (viewGroup = (ViewGroup) obj3) != null) {
                    viewGroup.setVisibility(0);
                }
                if (this.b == 2) {
                    i36Var.setTextWeightRange(i36Var.s0);
                    return;
                }
                z11 currentBrush = i36Var.w0.getCurrentBrush();
                if (!(currentBrush instanceof t11) && !(currentBrush instanceof v11)) {
                    t38Var.b(0.05f, 1.0f);
                    return;
                } else {
                    t38Var.b(0.4f, 1.75f);
                    return;
                }
            case 4:
                q38 q38Var = (q38) obj2;
                t38 t38Var2 = q38Var.D0;
                if (((ViewGroup) obj) != null && (viewGroup2 = (ViewGroup) obj3) != null) {
                    viewGroup2.setVisibility(0);
                }
                if (this.b == 2) {
                    q38Var.setTextWeightRange(q38Var.j0);
                    return;
                }
                z11 currentBrush2 = q38Var.o0.getCurrentBrush();
                if (!(currentBrush2 instanceof t11) && !(currentBrush2 instanceof v11)) {
                    t38Var2.b(0.05f, 1.0f);
                    return;
                } else {
                    t38Var2.b(0.4f, 1.75f);
                    return;
                }
        }
    }

    public lr1(FrameLayout frameLayout, ViewGroup viewGroup, ViewGroup viewGroup2, int i, byte b) {
        this.a = b;
        this.e = frameLayout;
        this.c = viewGroup;
        this.d = viewGroup2;
        this.b = i;
    }

    public lr1(gw1 gw1Var, gw1 gw1Var2, Runnable runnable) {
        this.a = (byte) 0;
        this.d = gw1Var;
        this.c = gw1Var2;
        this.e = runnable;
    }

    private final void a(Animator animator) {
    }
}
