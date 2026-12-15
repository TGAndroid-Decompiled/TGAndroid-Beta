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

    public mr1(cd2 cd2Var, eh9 eh9Var, int i, View view) {
        this.a = (byte) 1;
        this.e = cd2Var;
        this.c = eh9Var;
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
                gw1Var.xa = null;
                bm.g3(new hp1(this, (byte) 4), 32L);
                super.onAnimationEnd(animator);
                gw1Var.m1.invalidate();
                gw1Var.m1.setSkipBackgroundDrawing(false);
                gw1Var.ua = false;
                gw1 gw1Var2 = (gw1) obj2;
                gw1Var2.wa = 0.0f;
                gw1Var2.fragmentView.invalidate();
                gw1Var2.A0.invalidate();
                gw1Var2.va = null;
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
                d12 d12Var = gw1Var2.b1;
                if (d12Var != null) {
                    d12Var.setAlpha(1.0f);
                    return;
                }
                return;
            case 1:
                animator.removeAllListeners();
                cd2 cd2Var = (cd2) obj3;
                eh9 eh9Var = (eh9) obj2;
                cd2Var.W(eh9Var.a);
                View view = eh9Var.a;
                if (view instanceof yd2) {
                    yd2 yd2Var = (yd2) view;
                    if (yd2Var.Gb) {
                        yd2Var.Gb = false;
                        yd2Var.setVisibility(0);
                    }
                    va7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        ua7 ua7Var = currentMessagesGroup.m;
                        ua7Var.n = 1.0f;
                        ua7Var.h = 0.0f;
                        ua7Var.f = 0.0f;
                        ua7Var.g = 0.0f;
                        ua7Var.e = 0.0f;
                        ua7Var.j = false;
                    }
                }
                if (cd2Var.z.remove(eh9Var)) {
                    cd2Var.v(eh9Var);
                    cd2Var.G();
                    return;
                }
                return;
            case 2:
                o15 o15Var = (o15) obj3;
                o15Var.d0 = null;
                LinearLayout linearLayout = (LinearLayout) obj2;
                o15Var.f.removeView(linearLayout);
                linearLayout.setTranslationX(0.0f);
                linearLayout.setAlpha(1.0f);
                LinearLayout linearLayout2 = (LinearLayout) obj;
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                linearLayout2.setAlpha(1.0f);
                o15Var.h.scrollTo(0, this.b);
                o15Var.E.set(o15Var.f0);
                o15Var.requestLayout();
                o15Var.invalidate();
                return;
            case 3:
                j56 j56Var = (j56) obj3;
                j56Var.H0 = j56Var.I0;
                j56Var.I0 = -1;
                j56Var.G0.invalidate();
                ViewGroup viewGroup = (ViewGroup) obj2;
                if (viewGroup != null && ((ViewGroup) obj) != null) {
                    viewGroup.setVisibility(8);
                }
                if (animator == j56Var.K0) {
                    j56Var.K0 = null;
                    return;
                }
                return;
            default:
                r58 r58Var = (r58) obj3;
                r58Var.z0 = r58Var.A0;
                r58Var.A0 = -1;
                r58Var.x0.invalidate();
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null && ((ViewGroup) obj) != null) {
                    viewGroup2.setVisibility(8);
                }
                if (animator == r58Var.C0) {
                    r58Var.C0 = null;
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
                this.b = rv7.f(i).p(null, this.b, true);
                return;
            case 1:
                return;
            case 2:
            default:
                super.onAnimationStart(animator);
                return;
            case 3:
                j56 j56Var = (j56) obj2;
                u58 u58Var = j56Var.M0;
                if (((ViewGroup) obj) != null && (viewGroup = (ViewGroup) obj3) != null) {
                    viewGroup.setVisibility(0);
                }
                if (this.b == 2) {
                    j56Var.setTextWeightRange(j56Var.t0);
                    return;
                }
                e21 currentBrush = j56Var.x0.getCurrentBrush();
                if (!(currentBrush instanceof y11) && !(currentBrush instanceof a21)) {
                    u58Var.b(0.05f, 1.0f);
                    return;
                } else {
                    u58Var.b(0.4f, 1.75f);
                    return;
                }
            case 4:
                r58 r58Var = (r58) obj2;
                u58 u58Var2 = r58Var.E0;
                if (((ViewGroup) obj) != null && (viewGroup2 = (ViewGroup) obj3) != null) {
                    viewGroup2.setVisibility(0);
                }
                if (this.b == 2) {
                    r58Var.setTextWeightRange(r58Var.k0);
                    return;
                }
                e21 currentBrush2 = r58Var.p0.getCurrentBrush();
                if (!(currentBrush2 instanceof y11) && !(currentBrush2 instanceof a21)) {
                    u58Var2.b(0.05f, 1.0f);
                    return;
                } else {
                    u58Var2.b(0.4f, 1.75f);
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

    public mr1(gw1 gw1Var, gw1 gw1Var2, Runnable runnable) {
        this.a = (byte) 0;
        this.d = gw1Var;
        this.c = gw1Var2;
        this.e = runnable;
    }

    private final void a(Animator animator) {
    }
}
