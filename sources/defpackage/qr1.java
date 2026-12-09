package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.e;
public final class qr1 extends AnimatorListenerAdapter {
    public final byte a;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;

    public qr1(zc2 zc2Var, ig9 ig9Var, int i, View view) {
        this.a = (byte) 1;
        this.e = zc2Var;
        this.c = ig9Var;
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
                kw1 kw1Var = (kw1) obj;
                kw1Var.g6 = true;
                ((e) kw1Var).fragmentBeginToShow = true;
                kw1Var.ua = null;
                bm.g3(new wj1(this, (byte) 6), 32L);
                super.onAnimationEnd(animator);
                kw1Var.m1.invalidate();
                kw1Var.m1.setSkipBackgroundDrawing(false);
                kw1Var.ra = false;
                kw1 kw1Var2 = (kw1) obj2;
                kw1Var2.ta = 0.0f;
                kw1Var2.fragmentView.invalidate();
                kw1Var2.A0.invalidate();
                kw1Var2.sa = null;
                kw1Var.fragmentView.setAlpha(1.0f);
                ((Runnable) obj3).run();
                kw1Var.p1.setTranslationY(0.0f);
                kw1Var2.p1.setTranslationY(0.0f);
                kw1Var2.p1.getAvatarImageView().setTranslationY(0.0f);
                kw1Var.p1.getAvatarImageView().setScaleX(1.0f);
                kw1Var.p1.getAvatarImageView().setScaleY(1.0f);
                kw1Var.p1.getAvatarImageView().setAlpha(1.0f);
                kw1Var2.p1.getAvatarImageView().setScaleX(1.0f);
                kw1Var2.p1.getAvatarImageView().setScaleY(1.0f);
                kw1Var2.p1.getAvatarImageView().setAlpha(1.0f);
                g12 g12Var = kw1Var2.b1;
                if (g12Var != null) {
                    g12Var.setAlpha(1.0f);
                    return;
                }
                return;
            case 1:
                animator.removeAllListeners();
                zc2 zc2Var = (zc2) obj3;
                ig9 ig9Var = (ig9) obj2;
                zc2Var.W(ig9Var.a);
                View view = ig9Var.a;
                if (view instanceof vd2) {
                    vd2 vd2Var = (vd2) view;
                    if (vd2Var.Db) {
                        vd2Var.Db = false;
                        vd2Var.setVisibility(0);
                    }
                    ka7 currentMessagesGroup = vd2Var.getCurrentMessagesGroup();
                    if (currentMessagesGroup != null) {
                        ja7 ja7Var = currentMessagesGroup.m;
                        ja7Var.n = 1.0f;
                        ja7Var.h = 0.0f;
                        ja7Var.f = 0.0f;
                        ja7Var.g = 0.0f;
                        ja7Var.e = 0.0f;
                        ja7Var.j = false;
                    }
                }
                if (zc2Var.z.remove(ig9Var)) {
                    zc2Var.v(ig9Var);
                    zc2Var.G();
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
                o46 o46Var = (o46) obj3;
                o46Var.G0 = o46Var.H0;
                o46Var.H0 = -1;
                o46Var.F0.invalidate();
                ViewGroup viewGroup = (ViewGroup) obj2;
                if (viewGroup != null && ((ViewGroup) obj) != null) {
                    viewGroup.setVisibility(8);
                }
                if (animator == o46Var.J0) {
                    o46Var.J0 = null;
                    return;
                }
                return;
            default:
                y48 y48Var = (y48) obj3;
                y48Var.y0 = y48Var.z0;
                y48Var.z0 = -1;
                y48Var.w0.invalidate();
                ViewGroup viewGroup2 = (ViewGroup) obj2;
                if (viewGroup2 != null && ((ViewGroup) obj) != null) {
                    viewGroup2.setVisibility(8);
                }
                if (animator == y48Var.B0) {
                    y48Var.B0 = null;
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
                i = ((e) ((kw1) obj3)).currentAccount;
                this.b = dv7.f(i).p(null, this.b, true);
                return;
            case 1:
                return;
            case 2:
            default:
                super.onAnimationStart(animator);
                return;
            case 3:
                o46 o46Var = (o46) obj2;
                b58 b58Var = o46Var.L0;
                if (((ViewGroup) obj) != null && (viewGroup = (ViewGroup) obj3) != null) {
                    viewGroup.setVisibility(0);
                }
                if (this.b == 2) {
                    o46Var.setTextWeightRange(o46Var.s0);
                    return;
                }
                e21 currentBrush = o46Var.w0.getCurrentBrush();
                if (!(currentBrush instanceof y11) && !(currentBrush instanceof a21)) {
                    b58Var.b(0.05f, 1.0f);
                    return;
                } else {
                    b58Var.b(0.4f, 1.75f);
                    return;
                }
            case 4:
                y48 y48Var = (y48) obj2;
                b58 b58Var2 = y48Var.D0;
                if (((ViewGroup) obj) != null && (viewGroup2 = (ViewGroup) obj3) != null) {
                    viewGroup2.setVisibility(0);
                }
                if (this.b == 2) {
                    y48Var.setTextWeightRange(y48Var.j0);
                    return;
                }
                e21 currentBrush2 = y48Var.o0.getCurrentBrush();
                if (!(currentBrush2 instanceof y11) && !(currentBrush2 instanceof a21)) {
                    b58Var2.b(0.05f, 1.0f);
                    return;
                } else {
                    b58Var2.b(0.4f, 1.75f);
                    return;
                }
        }
    }

    public qr1(FrameLayout frameLayout, ViewGroup viewGroup, ViewGroup viewGroup2, int i, byte b) {
        this.a = b;
        this.e = frameLayout;
        this.c = viewGroup;
        this.d = viewGroup2;
        this.b = i;
    }

    public qr1(kw1 kw1Var, kw1 kw1Var2, Runnable runnable) {
        this.a = (byte) 0;
        this.d = kw1Var;
        this.c = kw1Var2;
        this.e = runnable;
    }

    private final void a(Animator animator) {
    }
}
