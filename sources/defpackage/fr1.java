package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class fr1 extends AnimatorListenerAdapter {
    public final byte a;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public fr1(pc2 pc2Var, pd9 pd9Var, int i, View view) {
        this.a = (byte) 1;
        this.e = pc2Var;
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
                bw1 bw1Var = (bw1) obj;
                bw1Var.g6 = true;
                ((e) bw1Var).fragmentBeginToShow = true;
                bw1Var.ua = null;
                ol.e3(new ap1(this, (byte) 4), 32L);
                super.onAnimationEnd(animator);
                bw1Var.m1.invalidate();
                bw1Var.m1.setSkipBackgroundDrawing(false);
                bw1Var.ra = false;
                bw1 bw1Var2 = (bw1) obj2;
                bw1Var2.ta = 0.0f;
                bw1Var2.fragmentView.invalidate();
                bw1Var2.A0.invalidate();
                bw1Var2.sa = null;
                bw1Var.fragmentView.setAlpha(1.0f);
                ((Runnable) obj3).run();
                bw1Var.p1.setTranslationY(0.0f);
                bw1Var2.p1.setTranslationY(0.0f);
                bw1Var2.p1.getAvatarImageView().setTranslationY(0.0f);
                bw1Var.p1.getAvatarImageView().setScaleX(1.0f);
                bw1Var.p1.getAvatarImageView().setScaleY(1.0f);
                bw1Var.p1.getAvatarImageView().setAlpha(1.0f);
                bw1Var2.p1.getAvatarImageView().setScaleX(1.0f);
                bw1Var2.p1.getAvatarImageView().setScaleY(1.0f);
                bw1Var2.p1.getAvatarImageView().setAlpha(1.0f);
                x02 x02Var = bw1Var2.b1;
                if (x02Var != null) {
                    x02Var.setAlpha(1.0f);
                    return;
                }
                return;
            case 1:
                animator.removeAllListeners();
                pc2 pc2Var = (pc2) obj3;
                pd9 pd9Var = (pd9) obj2;
                pc2Var.W(pd9Var.a);
                View view = pd9Var.a;
                if (view instanceof ld2) {
                    ld2 ld2Var = (ld2) view;
                    if (ld2Var.Eb) {
                        ld2Var.Eb = false;
                        ld2Var.setVisibility(0);
                    }
                    o87 currentMessagesGroup = ld2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        n87 n87Var = currentMessagesGroup.m;
                        n87Var.n = 1.0f;
                        n87Var.h = 0.0f;
                        n87Var.f = 0.0f;
                        n87Var.g = 0.0f;
                        n87Var.e = 0.0f;
                        n87Var.j = false;
                    }
                }
                if (pc2Var.z.remove(pd9Var)) {
                    pc2Var.v(pd9Var);
                    pc2Var.G();
                    return;
                }
                return;
            case 2:
                iz4 iz4Var = (iz4) obj3;
                iz4Var.d0 = null;
                LinearLayout linearLayout = (LinearLayout) obj2;
                iz4Var.f.removeView(linearLayout);
                linearLayout.setTranslationX(0.0f);
                linearLayout.setAlpha(1.0f);
                LinearLayout linearLayout2 = (LinearLayout) obj;
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                linearLayout2.setAlpha(1.0f);
                iz4Var.h.scrollTo(0, this.b);
                iz4Var.E.set(iz4Var.f0);
                iz4Var.requestLayout();
                iz4Var.invalidate();
                return;
            case 3:
                t26 t26Var = (t26) obj3;
                t26Var.a1 = t26Var.b1;
                t26Var.b1 = -1;
                t26Var.Z0.invalidate();
                ViewGroup viewGroup = (ViewGroup) obj2;
                if (viewGroup != null && ((ViewGroup) obj) != null) {
                    viewGroup.setVisibility(8);
                }
                if (animator == t26Var.d1) {
                    t26Var.d1 = null;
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
                i = ((e) ((bw1) obj3)).currentAccount;
                this.b = es7.f(i).p(null, this.b, true);
                return;
            case 1:
                return;
            case 2:
            default:
                super.onAnimationStart(animator);
                return;
            case 3:
                t26 t26Var = (t26) obj2;
                f28 f28Var = t26Var.f1;
                if (((ViewGroup) obj) != null && (viewGroup = (ViewGroup) obj3) != null) {
                    viewGroup.setVisibility(0);
                }
                if (this.b == 2) {
                    t26Var.setTextWeightRange(t26Var.M0);
                    return;
                }
                t11 currentBrush = t26Var.Q0.getCurrentBrush();
                if (!(currentBrush instanceof n11) && !(currentBrush instanceof p11)) {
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
                t11 currentBrush2 = c28Var.I0.getCurrentBrush();
                if (!(currentBrush2 instanceof n11) && !(currentBrush2 instanceof p11)) {
                    f28Var2.b(0.05f, 1.0f);
                    return;
                } else {
                    f28Var2.b(0.4f, 1.75f);
                    return;
                }
        }
    }

    public fr1(FrameLayout frameLayout, ViewGroup viewGroup, ViewGroup viewGroup2, int i, byte b) {
        this.a = b;
        this.e = frameLayout;
        this.c = viewGroup;
        this.d = viewGroup2;
        this.b = i;
    }

    public fr1(bw1 bw1Var, bw1 bw1Var2, Runnable runnable) {
        this.a = (byte) 0;
        this.d = bw1Var;
        this.c = bw1Var2;
        this.e = runnable;
    }

    private final void a(Animator animator) {
    }
}
