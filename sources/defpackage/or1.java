package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class or1 extends AnimatorListenerAdapter {
    public final byte a;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public or1(xc2 xc2Var, zf9 zf9Var, int i, View view) {
        this.a = (byte) 1;
        this.e = xc2Var;
        this.c = zf9Var;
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
                hw1 hw1Var = (hw1) obj;
                hw1Var.g6 = true;
                ((e) hw1Var).fragmentBeginToShow = true;
                hw1Var.ya = null;
                am.g3(new jp1(this, (byte) 4), 32L);
                super.onAnimationEnd(animator);
                hw1Var.m1.invalidate();
                hw1Var.m1.setSkipBackgroundDrawing(false);
                hw1Var.va = false;
                hw1 hw1Var2 = (hw1) obj2;
                hw1Var2.xa = 0.0f;
                hw1Var2.fragmentView.invalidate();
                hw1Var2.A0.invalidate();
                hw1Var2.wa = null;
                hw1Var.fragmentView.setAlpha(1.0f);
                ((Runnable) obj3).run();
                hw1Var.p1.setTranslationY(0.0f);
                hw1Var2.p1.setTranslationY(0.0f);
                hw1Var2.p1.getAvatarImageView().setTranslationY(0.0f);
                hw1Var.p1.getAvatarImageView().setScaleX(1.0f);
                hw1Var.p1.getAvatarImageView().setScaleY(1.0f);
                hw1Var.p1.getAvatarImageView().setAlpha(1.0f);
                hw1Var2.p1.getAvatarImageView().setScaleX(1.0f);
                hw1Var2.p1.getAvatarImageView().setScaleY(1.0f);
                hw1Var2.p1.getAvatarImageView().setAlpha(1.0f);
                d12 d12Var = hw1Var2.b1;
                if (d12Var != null) {
                    d12Var.setAlpha(1.0f);
                    return;
                }
                return;
            case 1:
                animator.removeAllListeners();
                xc2 xc2Var = (xc2) obj3;
                zf9 zf9Var = (zf9) obj2;
                xc2Var.W(zf9Var.a);
                View view = zf9Var.a;
                if (view instanceof td2) {
                    td2 td2Var = (td2) view;
                    if (td2Var.Db) {
                        td2Var.Db = false;
                        td2Var.setVisibility(0);
                    }
                    x97 currentMessagesGroup = td2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        w97 w97Var = currentMessagesGroup.m;
                        w97Var.n = 1.0f;
                        w97Var.h = 0.0f;
                        w97Var.f = 0.0f;
                        w97Var.g = 0.0f;
                        w97Var.e = 0.0f;
                        w97Var.j = false;
                    }
                }
                if (xc2Var.z.remove(zf9Var)) {
                    xc2Var.v(zf9Var);
                    xc2Var.G();
                    return;
                }
                return;
            case 2:
                w05 w05Var = (w05) obj3;
                w05Var.d0 = null;
                LinearLayout linearLayout = (LinearLayout) obj2;
                w05Var.f.removeView(linearLayout);
                linearLayout.setTranslationX(0.0f);
                linearLayout.setAlpha(1.0f);
                LinearLayout linearLayout2 = (LinearLayout) obj;
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                linearLayout2.setAlpha(1.0f);
                w05Var.h.scrollTo(0, this.b);
                w05Var.E.set(w05Var.f0);
                w05Var.requestLayout();
                w05Var.invalidate();
                return;
            case 3:
                l46 l46Var = (l46) obj3;
                l46Var.G0 = l46Var.H0;
                l46Var.H0 = -1;
                l46Var.F0.invalidate();
                ViewGroup viewGroup = (ViewGroup) obj2;
                if (viewGroup != null && ((ViewGroup) obj) != null) {
                    viewGroup.setVisibility(8);
                }
                if (animator == l46Var.J0) {
                    l46Var.J0 = null;
                    return;
                }
                return;
            default:
                m48 m48Var = (m48) obj3;
                m48Var.y0 = m48Var.z0;
                m48Var.z0 = -1;
                m48Var.w0.invalidate();
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null && ((ViewGroup) obj) != null) {
                    viewGroup2.setVisibility(8);
                }
                if (animator == m48Var.B0) {
                    m48Var.B0 = null;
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
                i = ((e) ((hw1) obj3)).currentAccount;
                this.b = ru7.f(i).p(null, this.b, true);
                return;
            case 1:
                return;
            case 2:
            default:
                super.onAnimationStart(animator);
                return;
            case 3:
                l46 l46Var = (l46) obj2;
                p48 p48Var = l46Var.L0;
                if (((ViewGroup) obj) != null && (viewGroup = (ViewGroup) obj3) != null) {
                    viewGroup.setVisibility(0);
                }
                if (this.b == 2) {
                    l46Var.setTextWeightRange(l46Var.s0);
                    return;
                }
                e21 currentBrush = l46Var.w0.getCurrentBrush();
                if (!(currentBrush instanceof y11) && !(currentBrush instanceof a21)) {
                    p48Var.b(0.05f, 1.0f);
                    return;
                } else {
                    p48Var.b(0.4f, 1.75f);
                    return;
                }
            case 4:
                m48 m48Var = (m48) obj2;
                p48 p48Var2 = m48Var.D0;
                if (((ViewGroup) obj) != null && (viewGroup2 = (ViewGroup) obj3) != null) {
                    viewGroup2.setVisibility(0);
                }
                if (this.b == 2) {
                    m48Var.setTextWeightRange(m48Var.j0);
                    return;
                }
                e21 currentBrush2 = m48Var.o0.getCurrentBrush();
                if (!(currentBrush2 instanceof y11) && !(currentBrush2 instanceof a21)) {
                    p48Var2.b(0.05f, 1.0f);
                    return;
                } else {
                    p48Var2.b(0.4f, 1.75f);
                    return;
                }
        }
    }

    public or1(FrameLayout frameLayout, ViewGroup viewGroup, ViewGroup viewGroup2, int i, byte b) {
        this.a = b;
        this.e = frameLayout;
        this.c = viewGroup;
        this.d = viewGroup2;
        this.b = i;
    }

    public or1(hw1 hw1Var, hw1 hw1Var2, Runnable runnable) {
        this.a = (byte) 0;
        this.d = hw1Var;
        this.c = hw1Var2;
        this.e = runnable;
    }

    private final void a(Animator animator) {
    }
}
