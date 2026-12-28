package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class mr1 extends AnimatorListenerAdapter {
    public final byte a;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public mr1(qc2 qc2Var, kg9 kg9Var, int i, View view) {
        this.a = (byte) 1;
        this.e = qc2Var;
        this.c = kg9Var;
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
                nm.i3(new ep1(this, (byte) 5), 32L);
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
                a12 a12Var = yv1Var2.f1;
                if (a12Var != null) {
                    a12Var.setAlpha(1.0f);
                    return;
                }
                return;
            case 1:
                animator.removeAllListeners();
                qc2 qc2Var = (qc2) obj3;
                kg9 kg9Var = (kg9) obj2;
                qc2Var.X(kg9Var.a);
                View view = kg9Var.a;
                if (view instanceof od2) {
                    od2 od2Var = (od2) view;
                    if (od2Var.Nb) {
                        od2Var.Nb = false;
                        od2Var.setVisibility(0);
                    }
                    ra7 currentMessagesGroup = od2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        qa7 qa7Var = currentMessagesGroup.m;
                        qa7Var.n = 1.0f;
                        qa7Var.h = 0.0f;
                        qa7Var.f = 0.0f;
                        qa7Var.g = 0.0f;
                        qa7Var.e = 0.0f;
                        qa7Var.j = false;
                    }
                }
                if (qc2Var.z.remove(kg9Var)) {
                    qc2Var.v(kg9Var);
                    qc2Var.G();
                    return;
                }
                return;
            case 2:
                s25 s25Var = (s25) obj3;
                s25Var.g0 = null;
                LinearLayout linearLayout = (LinearLayout) obj2;
                s25Var.f.removeView(linearLayout);
                linearLayout.setTranslationX(0.0f);
                linearLayout.setAlpha(1.0f);
                LinearLayout linearLayout2 = (LinearLayout) obj;
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                linearLayout2.setAlpha(1.0f);
                s25Var.h.scrollTo(0, this.b);
                s25Var.H.set(s25Var.i0);
                s25Var.requestLayout();
                s25Var.invalidate();
                return;
            case 3:
                t56 t56Var = (t56) obj3;
                t56Var.K0 = t56Var.L0;
                t56Var.L0 = -1;
                t56Var.J0.invalidate();
                ViewGroup viewGroup = (ViewGroup) obj2;
                if (viewGroup != null && ((ViewGroup) obj) != null) {
                    viewGroup.setVisibility(8);
                }
                if (animator == t56Var.N0) {
                    t56Var.N0 = null;
                    return;
                }
                return;
            default:
                y58 y58Var = (y58) obj3;
                y58Var.C0 = y58Var.D0;
                y58Var.D0 = -1;
                y58Var.A0.invalidate();
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null && ((ViewGroup) obj) != null) {
                    viewGroup2.setVisibility(8);
                }
                if (animator == y58Var.F0) {
                    y58Var.F0 = null;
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
                this.b = yv7.f(i).p(null, this.b, true);
                return;
            case 1:
                return;
            case 2:
            default:
                super.onAnimationStart(animator);
                return;
            case 3:
                t56 t56Var = (t56) obj2;
                b68 b68Var = t56Var.P0;
                if (((ViewGroup) obj) != null && (viewGroup = (ViewGroup) obj3) != null) {
                    viewGroup.setVisibility(0);
                }
                if (this.b == 2) {
                    t56Var.setTextWeightRange(t56Var.w0);
                    return;
                }
                n21 currentBrush = t56Var.A0.getCurrentBrush();
                if (!(currentBrush instanceof h21) && !(currentBrush instanceof j21)) {
                    b68Var.b(0.05f, 1.0f);
                    return;
                } else {
                    b68Var.b(0.4f, 1.75f);
                    return;
                }
            case 4:
                y58 y58Var = (y58) obj2;
                b68 b68Var2 = y58Var.H0;
                if (((ViewGroup) obj) != null && (viewGroup2 = (ViewGroup) obj3) != null) {
                    viewGroup2.setVisibility(0);
                }
                if (this.b == 2) {
                    y58Var.setTextWeightRange(y58Var.n0);
                    return;
                }
                n21 currentBrush2 = y58Var.s0.getCurrentBrush();
                if (!(currentBrush2 instanceof h21) && !(currentBrush2 instanceof j21)) {
                    b68Var2.b(0.05f, 1.0f);
                    return;
                } else {
                    b68Var2.b(0.4f, 1.75f);
                    return;
                }
        }
    }

    public mr1(FrameLayout frameLayout, ViewGroup viewGroup, ViewGroup viewGroup2, int i, byte b) {
        this.a = b;
        this.e = frameLayout;
        this.c = viewGroup;
        this.d = viewGroup2;
        this.b = i;
    }

    public mr1(yv1 yv1Var, yv1 yv1Var2, Runnable runnable) {
        this.a = (byte) 0;
        this.d = yv1Var;
        this.c = yv1Var2;
        this.e = runnable;
    }

    private final void a(Animator animator) {
    }
}
