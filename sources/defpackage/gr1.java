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

    public gr1(bd2 bd2Var, cj9 cj9Var, int i, View view) {
        this.a = (byte) 1;
        this.e = bd2Var;
        this.c = cj9Var;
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
                zv1 zv1Var = (zv1) obj;
                zv1Var.h6 = true;
                ((e) zv1Var).fragmentBeginToShow = true;
                zv1Var.za = null;
                bm.h3(new ep1(this, (byte) 4), 32L);
                super.onAnimationEnd(animator);
                zv1Var.n1.invalidate();
                zv1Var.n1.setSkipBackgroundDrawing(false);
                zv1Var.wa = false;
                zv1 zv1Var2 = (zv1) obj2;
                zv1Var2.ya = 0.0f;
                zv1Var2.fragmentView.invalidate();
                zv1Var2.B0.invalidate();
                zv1Var2.xa = null;
                zv1Var.fragmentView.setAlpha(1.0f);
                ((Runnable) obj3).run();
                zv1Var.q1.setTranslationY(0.0f);
                zv1Var2.q1.setTranslationY(0.0f);
                zv1Var2.q1.getAvatarImageView().setTranslationY(0.0f);
                zv1Var.q1.getAvatarImageView().setScaleX(1.0f);
                zv1Var.q1.getAvatarImageView().setScaleY(1.0f);
                zv1Var.q1.getAvatarImageView().setAlpha(1.0f);
                zv1Var2.q1.getAvatarImageView().setScaleX(1.0f);
                zv1Var2.q1.getAvatarImageView().setScaleY(1.0f);
                zv1Var2.q1.getAvatarImageView().setAlpha(1.0f);
                w02 w02Var = zv1Var2.c1;
                if (w02Var != null) {
                    w02Var.setAlpha(1.0f);
                    return;
                }
                return;
            case 1:
                animator.removeAllListeners();
                bd2 bd2Var = (bd2) obj3;
                cj9 cj9Var = (cj9) obj2;
                bd2Var.W(cj9Var.a);
                View view = cj9Var.a;
                if (view instanceof yd2) {
                    yd2 yd2Var = (yd2) view;
                    if (yd2Var.Gb) {
                        yd2Var.Gb = false;
                        yd2Var.setVisibility(0);
                    }
                    ac7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        zb7 zb7Var = currentMessagesGroup.m;
                        zb7Var.n = 1.0f;
                        zb7Var.h = 0.0f;
                        zb7Var.f = 0.0f;
                        zb7Var.g = 0.0f;
                        zb7Var.e = 0.0f;
                        zb7Var.j = false;
                    }
                }
                if (bd2Var.z.remove(cj9Var)) {
                    bd2Var.v(cj9Var);
                    bd2Var.G();
                    return;
                }
                return;
            case 2:
                y15 y15Var = (y15) obj3;
                y15Var.d0 = null;
                LinearLayout linearLayout = (LinearLayout) obj2;
                y15Var.f.removeView(linearLayout);
                linearLayout.setTranslationX(0.0f);
                linearLayout.setAlpha(1.0f);
                LinearLayout linearLayout2 = (LinearLayout) obj;
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                linearLayout2.setAlpha(1.0f);
                y15Var.h.scrollTo(0, this.b);
                y15Var.E.set(y15Var.f0);
                y15Var.requestLayout();
                y15Var.invalidate();
                return;
            case 3:
                y56 y56Var = (y56) obj3;
                y56Var.H0 = y56Var.I0;
                y56Var.I0 = -1;
                y56Var.G0.invalidate();
                ViewGroup viewGroup = (ViewGroup) obj2;
                if (viewGroup != null && ((ViewGroup) obj) != null) {
                    viewGroup.setVisibility(8);
                }
                if (animator == y56Var.K0) {
                    y56Var.K0 = null;
                    return;
                }
                return;
            default:
                l78 l78Var = (l78) obj3;
                l78Var.z0 = l78Var.A0;
                l78Var.A0 = -1;
                l78Var.x0.invalidate();
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null && ((ViewGroup) obj) != null) {
                    viewGroup2.setVisibility(8);
                }
                if (animator == l78Var.C0) {
                    l78Var.C0 = null;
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
                i = ((e) ((zv1) obj3)).currentAccount;
                this.b = xw7.f(i).p(null, this.b, true);
                return;
            case 1:
                return;
            case 2:
            default:
                super.onAnimationStart(animator);
                return;
            case 3:
                y56 y56Var = (y56) obj2;
                o78 o78Var = y56Var.M0;
                if (((ViewGroup) obj) != null && (viewGroup = (ViewGroup) obj3) != null) {
                    viewGroup.setVisibility(0);
                }
                if (this.b == 2) {
                    y56Var.setTextWeightRange(y56Var.t0);
                    return;
                }
                b21 currentBrush = y56Var.x0.getCurrentBrush();
                if (!(currentBrush instanceof v11) && !(currentBrush instanceof x11)) {
                    o78Var.b(0.05f, 1.0f);
                    return;
                } else {
                    o78Var.b(0.4f, 1.75f);
                    return;
                }
            case 4:
                l78 l78Var = (l78) obj2;
                o78 o78Var2 = l78Var.E0;
                if (((ViewGroup) obj) != null && (viewGroup2 = (ViewGroup) obj3) != null) {
                    viewGroup2.setVisibility(0);
                }
                if (this.b == 2) {
                    l78Var.setTextWeightRange(l78Var.k0);
                    return;
                }
                b21 currentBrush2 = l78Var.p0.getCurrentBrush();
                if (!(currentBrush2 instanceof v11) && !(currentBrush2 instanceof x11)) {
                    o78Var2.b(0.05f, 1.0f);
                    return;
                } else {
                    o78Var2.b(0.4f, 1.75f);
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

    public gr1(zv1 zv1Var, zv1 zv1Var2, Runnable runnable) {
        this.a = (byte) 0;
        this.d = zv1Var;
        this.c = zv1Var2;
        this.e = runnable;
    }

    private final void a(Animator animator) {
    }
}
