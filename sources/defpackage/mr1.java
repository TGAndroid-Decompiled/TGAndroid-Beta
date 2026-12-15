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

    public mr1(cd2 cd2Var, hh9 hh9Var, int i, View view) {
        this.a = (byte) 1;
        this.e = cd2Var;
        this.c = hh9Var;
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
                hh9 hh9Var = (hh9) obj2;
                cd2Var.W(hh9Var.a);
                View view = hh9Var.a;
                if (view instanceof yd2) {
                    yd2 yd2Var = (yd2) view;
                    if (yd2Var.Gb) {
                        yd2Var.Gb = false;
                        yd2Var.setVisibility(0);
                    }
                    ya7 currentMessagesGroup = yd2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        xa7 xa7Var = currentMessagesGroup.m;
                        xa7Var.n = 1.0f;
                        xa7Var.h = 0.0f;
                        xa7Var.f = 0.0f;
                        xa7Var.g = 0.0f;
                        xa7Var.e = 0.0f;
                        xa7Var.j = false;
                    }
                }
                if (cd2Var.z.remove(hh9Var)) {
                    cd2Var.v(hh9Var);
                    cd2Var.G();
                    return;
                }
                return;
            case 2:
                r15 r15Var = (r15) obj3;
                r15Var.d0 = null;
                LinearLayout linearLayout = (LinearLayout) obj2;
                r15Var.f.removeView(linearLayout);
                linearLayout.setTranslationX(0.0f);
                linearLayout.setAlpha(1.0f);
                LinearLayout linearLayout2 = (LinearLayout) obj;
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                linearLayout2.setAlpha(1.0f);
                r15Var.h.scrollTo(0, this.b);
                r15Var.E.set(r15Var.f0);
                r15Var.requestLayout();
                r15Var.invalidate();
                return;
            case 3:
                m56 m56Var = (m56) obj3;
                m56Var.H0 = m56Var.I0;
                m56Var.I0 = -1;
                m56Var.G0.invalidate();
                ViewGroup viewGroup = (ViewGroup) obj2;
                if (viewGroup != null && ((ViewGroup) obj) != null) {
                    viewGroup.setVisibility(8);
                }
                if (animator == m56Var.K0) {
                    m56Var.K0 = null;
                    return;
                }
                return;
            default:
                u58 u58Var = (u58) obj3;
                u58Var.z0 = u58Var.A0;
                u58Var.A0 = -1;
                u58Var.x0.invalidate();
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null && ((ViewGroup) obj) != null) {
                    viewGroup2.setVisibility(8);
                }
                if (animator == u58Var.C0) {
                    u58Var.C0 = null;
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
                this.b = uv7.f(i).p(null, this.b, true);
                return;
            case 1:
                return;
            case 2:
            default:
                super.onAnimationStart(animator);
                return;
            case 3:
                m56 m56Var = (m56) obj2;
                x58 x58Var = m56Var.M0;
                if (((ViewGroup) obj) != null && (viewGroup = (ViewGroup) obj3) != null) {
                    viewGroup.setVisibility(0);
                }
                if (this.b == 2) {
                    m56Var.setTextWeightRange(m56Var.t0);
                    return;
                }
                e21 currentBrush = m56Var.x0.getCurrentBrush();
                if (!(currentBrush instanceof y11) && !(currentBrush instanceof a21)) {
                    x58Var.b(0.05f, 1.0f);
                    return;
                } else {
                    x58Var.b(0.4f, 1.75f);
                    return;
                }
            case 4:
                u58 u58Var = (u58) obj2;
                x58 x58Var2 = u58Var.E0;
                if (((ViewGroup) obj) != null && (viewGroup2 = (ViewGroup) obj3) != null) {
                    viewGroup2.setVisibility(0);
                }
                if (this.b == 2) {
                    u58Var.setTextWeightRange(u58Var.k0);
                    return;
                }
                e21 currentBrush2 = u58Var.p0.getCurrentBrush();
                if (!(currentBrush2 instanceof y11) && !(currentBrush2 instanceof a21)) {
                    x58Var2.b(0.05f, 1.0f);
                    return;
                } else {
                    x58Var2.b(0.4f, 1.75f);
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
