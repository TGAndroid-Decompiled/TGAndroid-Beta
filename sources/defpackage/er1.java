package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class er1 extends AnimatorListenerAdapter {
    public final byte a;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public er1(fc2 fc2Var, xa9 xa9Var, int i, View view) {
        this.a = (byte) 1;
        this.e = fc2Var;
        this.c = xa9Var;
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
                zv1Var.g6 = true;
                ((e) zv1Var).fragmentBeginToShow = true;
                zv1Var.ta = null;
                hm.d3(new zo1(this, (byte) 4), 32L);
                super.onAnimationEnd(animator);
                zv1Var.m1.invalidate();
                zv1Var.m1.setSkipBackgroundDrawing(false);
                zv1Var.qa = false;
                zv1 zv1Var2 = (zv1) obj2;
                zv1Var2.sa = 0.0f;
                zv1Var2.fragmentView.invalidate();
                zv1Var2.A0.invalidate();
                zv1Var2.ra = null;
                zv1Var.fragmentView.setAlpha(1.0f);
                ((Runnable) obj3).run();
                zv1Var.p1.setTranslationY(0.0f);
                zv1Var2.p1.setTranslationY(0.0f);
                zv1Var2.p1.getAvatarImageView().setTranslationY(0.0f);
                zv1Var.p1.getAvatarImageView().setScaleX(1.0f);
                zv1Var.p1.getAvatarImageView().setScaleY(1.0f);
                zv1Var.p1.getAvatarImageView().setAlpha(1.0f);
                zv1Var2.p1.getAvatarImageView().setScaleX(1.0f);
                zv1Var2.p1.getAvatarImageView().setScaleY(1.0f);
                zv1Var2.p1.getAvatarImageView().setAlpha(1.0f);
                v02 v02Var = zv1Var2.b1;
                if (v02Var != null) {
                    v02Var.setAlpha(1.0f);
                    return;
                }
                return;
            case 1:
                animator.removeAllListeners();
                fc2 fc2Var = (fc2) obj3;
                xa9 xa9Var = (xa9) obj2;
                fc2Var.W(xa9Var.a);
                View view = xa9Var.a;
                if (view instanceof bd2) {
                    bd2 bd2Var = (bd2) view;
                    if (bd2Var.Bb) {
                        bd2Var.Bb = false;
                        bd2Var.setVisibility(0);
                    }
                    n67 currentMessagesGroup = bd2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        m67 m67Var = currentMessagesGroup.m;
                        m67Var.n = 1.0f;
                        m67Var.h = 0.0f;
                        m67Var.f = 0.0f;
                        m67Var.g = 0.0f;
                        m67Var.e = 0.0f;
                        m67Var.j = false;
                    }
                }
                if (fc2Var.z.remove(xa9Var)) {
                    fc2Var.v(xa9Var);
                    fc2Var.G();
                    return;
                }
                return;
            case 2:
                rx4 rx4Var = (rx4) obj3;
                rx4Var.d0 = null;
                LinearLayout linearLayout = (LinearLayout) obj2;
                rx4Var.f.removeView(linearLayout);
                linearLayout.setTranslationX(0.0f);
                linearLayout.setAlpha(1.0f);
                LinearLayout linearLayout2 = (LinearLayout) obj;
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                linearLayout2.setAlpha(1.0f);
                rx4Var.h.scrollTo(0, this.b);
                rx4Var.E.set(rx4Var.f0);
                rx4Var.requestLayout();
                rx4Var.invalidate();
                return;
            case 3:
                t06 t06Var = (t06) obj3;
                t06Var.W0 = t06Var.X0;
                t06Var.X0 = -1;
                t06Var.V0.invalidate();
                ViewGroup viewGroup = (ViewGroup) obj2;
                if (viewGroup != null && ((ViewGroup) obj) != null) {
                    viewGroup.setVisibility(8);
                }
                if (animator == t06Var.Z0) {
                    t06Var.Z0 = null;
                    return;
                }
                return;
            default:
                mz7 mz7Var = (mz7) obj3;
                mz7Var.O0 = mz7Var.P0;
                mz7Var.P0 = -1;
                mz7Var.M0.invalidate();
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null && ((ViewGroup) obj) != null) {
                    viewGroup2.setVisibility(8);
                }
                if (animator == mz7Var.R0) {
                    mz7Var.R0 = null;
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
                this.b = op7.f(i).p(null, this.b, true);
                return;
            case 1:
                return;
            case 2:
            default:
                super.onAnimationStart(animator);
                return;
            case 3:
                t06 t06Var = (t06) obj2;
                pz7 pz7Var = t06Var.b1;
                if (((ViewGroup) obj) != null && (viewGroup = (ViewGroup) obj3) != null) {
                    viewGroup.setVisibility(0);
                }
                if (this.b == 2) {
                    t06Var.setTextWeightRange(t06Var.I0);
                    return;
                }
                v11 currentBrush = t06Var.M0.getCurrentBrush();
                if (!(currentBrush instanceof p11) && !(currentBrush instanceof r11)) {
                    pz7Var.b(0.05f, 1.0f);
                    return;
                } else {
                    pz7Var.b(0.4f, 1.75f);
                    return;
                }
            case 4:
                mz7 mz7Var = (mz7) obj2;
                pz7 pz7Var2 = mz7Var.T0;
                if (((ViewGroup) obj) != null && (viewGroup2 = (ViewGroup) obj3) != null) {
                    viewGroup2.setVisibility(0);
                }
                if (this.b == 2) {
                    mz7Var.setTextWeightRange(mz7Var.z0);
                    return;
                }
                v11 currentBrush2 = mz7Var.E0.getCurrentBrush();
                if (!(currentBrush2 instanceof p11) && !(currentBrush2 instanceof r11)) {
                    pz7Var2.b(0.05f, 1.0f);
                    return;
                } else {
                    pz7Var2.b(0.4f, 1.75f);
                    return;
                }
        }
    }

    public er1(FrameLayout frameLayout, ViewGroup viewGroup, ViewGroup viewGroup2, int i, byte b) {
        this.a = b;
        this.e = frameLayout;
        this.c = viewGroup;
        this.d = viewGroup2;
        this.b = i;
    }

    public er1(zv1 zv1Var, zv1 zv1Var2, Runnable runnable) {
        this.a = (byte) 0;
        this.d = zv1Var;
        this.c = zv1Var2;
        this.e = runnable;
    }

    private final void a(Animator animator) {
    }
}
