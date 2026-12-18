package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class gs1 extends AnimatorListenerAdapter {
    public final byte a;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public gs1(fe2 fe2Var, co9 co9Var, int i, View view) {
        this.a = (byte) 1;
        this.e = fe2Var;
        this.c = co9Var;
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
                zw1 zw1Var = (zw1) obj;
                zw1Var.j6 = true;
                ((e) zw1Var).fragmentBeginToShow = true;
                zw1Var.Ba = null;
                cm.g3(new fq1(this, (byte) 3), 32L);
                super.onAnimationEnd(animator);
                zw1Var.p1.invalidate();
                zw1Var.p1.setSkipBackgroundDrawing(false);
                zw1Var.ya = false;
                zw1 zw1Var2 = (zw1) obj2;
                zw1Var2.Aa = 0.0f;
                zw1Var2.fragmentView.invalidate();
                zw1Var2.D0.invalidate();
                zw1Var2.za = null;
                zw1Var.fragmentView.setAlpha(1.0f);
                ((Runnable) obj3).run();
                zw1Var.s1.setTranslationY(0.0f);
                zw1Var2.s1.setTranslationY(0.0f);
                zw1Var2.s1.getAvatarImageView().setTranslationY(0.0f);
                zw1Var.s1.getAvatarImageView().setScaleX(1.0f);
                zw1Var.s1.getAvatarImageView().setScaleY(1.0f);
                zw1Var.s1.getAvatarImageView().setAlpha(1.0f);
                zw1Var2.s1.getAvatarImageView().setScaleX(1.0f);
                zw1Var2.s1.getAvatarImageView().setScaleY(1.0f);
                zw1Var2.s1.getAvatarImageView().setAlpha(1.0f);
                f22 f22Var = zw1Var2.e1;
                if (f22Var != null) {
                    f22Var.setAlpha(1.0f);
                    return;
                }
                return;
            case 1:
                animator.removeAllListeners();
                fe2 fe2Var = (fe2) obj3;
                co9 co9Var = (co9) obj2;
                fe2Var.W(co9Var.a);
                View view = co9Var.a;
                if (view instanceof bf2) {
                    bf2 bf2Var = (bf2) view;
                    if (bf2Var.Nb) {
                        bf2Var.Nb = false;
                        bf2Var.setVisibility(0);
                    }
                    pg7 currentMessagesGroup = bf2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        og7 og7Var = currentMessagesGroup.m;
                        og7Var.n = 1.0f;
                        og7Var.h = 0.0f;
                        og7Var.f = 0.0f;
                        og7Var.g = 0.0f;
                        og7Var.e = 0.0f;
                        og7Var.j = false;
                    }
                }
                if (fe2Var.z.remove(co9Var)) {
                    fe2Var.v(co9Var);
                    fe2Var.G();
                    return;
                }
                return;
            case 2:
                s55 s55Var = (s55) obj3;
                s55Var.g0 = null;
                LinearLayout linearLayout = (LinearLayout) obj2;
                s55Var.f.removeView(linearLayout);
                linearLayout.setTranslationX(0.0f);
                linearLayout.setAlpha(1.0f);
                LinearLayout linearLayout2 = (LinearLayout) obj;
                linearLayout2.setTranslationX(0.0f);
                linearLayout2.setTranslationY(0.0f);
                linearLayout2.setAlpha(1.0f);
                s55Var.h.scrollTo(0, this.b);
                s55Var.H.set(s55Var.i0);
                s55Var.requestLayout();
                s55Var.invalidate();
                return;
            case 3:
                ra6 ra6Var = (ra6) obj3;
                ra6Var.K0 = ra6Var.L0;
                ra6Var.L0 = -1;
                ra6Var.J0.invalidate();
                ViewGroup viewGroup = (ViewGroup) obj2;
                if (viewGroup != null && ((ViewGroup) obj) != null) {
                    viewGroup.setVisibility(8);
                }
                if (animator == ra6Var.N0) {
                    ra6Var.N0 = null;
                    return;
                }
                return;
            default:
                ic8 ic8Var = (ic8) obj3;
                ic8Var.C0 = ic8Var.D0;
                ic8Var.D0 = -1;
                ic8Var.A0.invalidate();
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null && ((ViewGroup) obj) != null) {
                    viewGroup2.setVisibility(8);
                }
                if (animator == ic8Var.F0) {
                    ic8Var.F0 = null;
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
                i = ((e) ((zw1) obj3)).currentAccount;
                this.b = v18.f(i).p(null, this.b, true);
                return;
            case 1:
                return;
            case 2:
            default:
                super.onAnimationStart(animator);
                return;
            case 3:
                ra6 ra6Var = (ra6) obj2;
                lc8 lc8Var = ra6Var.P0;
                if (((ViewGroup) obj) != null && (viewGroup = (ViewGroup) obj3) != null) {
                    viewGroup.setVisibility(0);
                }
                if (this.b == 2) {
                    ra6Var.setTextWeightRange(ra6Var.w0);
                    return;
                }
                v21 currentBrush = ra6Var.A0.getCurrentBrush();
                if (!(currentBrush instanceof p21) && !(currentBrush instanceof r21)) {
                    lc8Var.b(0.05f, 1.0f);
                    return;
                } else {
                    lc8Var.b(0.4f, 1.75f);
                    return;
                }
            case 4:
                ic8 ic8Var = (ic8) obj2;
                lc8 lc8Var2 = ic8Var.H0;
                if (((ViewGroup) obj) != null && (viewGroup2 = (ViewGroup) obj3) != null) {
                    viewGroup2.setVisibility(0);
                }
                if (this.b == 2) {
                    ic8Var.setTextWeightRange(ic8Var.n0);
                    return;
                }
                v21 currentBrush2 = ic8Var.s0.getCurrentBrush();
                if (!(currentBrush2 instanceof p21) && !(currentBrush2 instanceof r21)) {
                    lc8Var2.b(0.05f, 1.0f);
                    return;
                } else {
                    lc8Var2.b(0.4f, 1.75f);
                    return;
                }
        }
    }

    public gs1(FrameLayout frameLayout, ViewGroup viewGroup, ViewGroup viewGroup2, int i, byte b) {
        this.a = b;
        this.e = frameLayout;
        this.c = viewGroup;
        this.d = viewGroup2;
        this.b = i;
    }

    public gs1(zw1 zw1Var, zw1 zw1Var2, Runnable runnable) {
        this.a = (byte) 0;
        this.d = zw1Var;
        this.c = zw1Var2;
        this.e = runnable;
    }

    private final void a(Animator animator) {
    }
}
