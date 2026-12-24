package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.q;
import org.telegram.ui.o;
public final class a8 extends AnimatorListenerAdapter {
    public final byte a;
    public boolean b;
    public final Object c;

    public a8(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 1:
                AnimatorSet[] animatorSetArr = ((ef) obj).J;
                boolean z = this.b;
                AnimatorSet animatorSet = animatorSetArr[z ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z ? 1 : 0] = null;
                    return;
                }
                return;
            case 5:
                tn0 tn0Var = (tn0) obj;
                AnimatorSet animatorSet2 = tn0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    tn0Var.h = null;
                    return;
                }
                return;
            case 12:
                ((ll1) obj).n = null;
                return;
            case 13:
                yx1 yx1Var = (yx1) obj;
                AnimatorSet animatorSet3 = yx1Var.a1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    yx1Var.a1 = null;
                    return;
                }
                return;
            case 14:
                ((a52) obj).s2 = null;
                return;
            case 15:
                ((jd2) obj).h = null;
                return;
            case 16:
                this.b = true;
                return;
            case 22:
                ((qs2) obj).y = null;
                return;
            case 23:
                ((bz2) obj).x = null;
                return;
            case 24:
                t13 t13Var = (t13) obj;
                AnimatorSet animatorSet4 = t13Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    t13Var.W = null;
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
        float f;
        hl1 hl1Var;
        View view;
        RadialProgressView radialProgressView;
        RadialProgressView radialProgressView2;
        RadialProgressView radialProgressView3;
        float f2;
        byte b = this.a;
        boolean z = true;
        int i = 0;
        float f3 = 0.0f;
        float f4 = 1.0f;
        Object obj = this.c;
        switch (b) {
            case 0:
                c8 c8Var = (c8) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                c8Var.setTextColor(or2.f(f3, -1, -9194260));
                c8Var.setIconColor(or2.f(f3, -1, -9194260));
                return;
            case 1:
                AnimatorSet[] animatorSetArr = ((ef) obj).J;
                boolean z2 = this.b;
                AnimatorSet animatorSet = animatorSetArr[z2 ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z2 ? 1 : 0] = null;
                    return;
                }
                return;
            case 2:
                o oVar = (o) obj;
                boolean z3 = this.b;
                if (z3) {
                    f3 = 1.0f;
                }
                oVar.d1 = f3;
                oVar.u0.setTranslationY(((1.0f - f3) * cn.M(51.0f)) + oVar.t0);
                if (!z3) {
                    oVar.u0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                ((u40) obj).a[this.b ? 1 : 0].setVisibility(8);
                return;
            case 4:
                xe0 xe0Var = (xe0) obj;
                if (!this.b) {
                    xe0Var.setVisibility(4);
                    vq4 vq4Var = ((ne0) xe0Var).K;
                    if (vq4Var.a) {
                        vq4Var.a = false;
                        if (((ne0) vq4Var.d).getParent() != null) {
                            ((WindowManager) vq4Var.c).removeView((ne0) vq4Var.d);
                        }
                        ne0 ne0Var = (ne0) vq4Var.d;
                        ne0Var.I = true;
                        ue0 ue0Var = ne0Var.H;
                        if (ue0Var != null) {
                            if (ue0Var.g) {
                                ue0Var.g = false;
                                ue0Var.b.n(ue0Var.a, ue0Var.e);
                            }
                            ne0Var.H = null;
                        }
                        vq4Var.d = null;
                        ((ViewGroup) vq4Var.b).requestDisallowInterceptTouchEvent(false);
                        vq4Var.b = null;
                        vq4Var.c = null;
                        return;
                    }
                    return;
                }
                return;
            case 5:
                tn0 tn0Var = (tn0) obj;
                AnimatorSet animatorSet2 = tn0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!this.b) {
                        tn0Var.c.setVisibility(4);
                        return;
                    } else {
                        tn0Var.b.setVisibility(4);
                        return;
                    }
                }
                return;
            case 6:
                hu0 hu0Var = (hu0) obj;
                boolean z4 = this.b;
                if (!z4) {
                    f4 = 0.0f;
                }
                hu0Var.x = f4;
                y5d y5dVar = hu0Var.r;
                if (z4) {
                    f = 0.0f;
                } else {
                    f = -42.0f;
                }
                y5dVar.setTranslationY(cn.M(f));
                tt0 tt0Var = hu0Var.n;
                if (z4) {
                    f3 = 42.0f;
                }
                tt0Var.setTranslationY(cn.M(f3));
                return;
            case 7:
                sz0 sz0Var = (sz0) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                sz0Var.V0 = f3;
                sz0Var.h();
                return;
            case 8:
                v71 v71Var = (v71) obj;
                if (animator == v71Var.g) {
                    v71Var.g = null;
                    if (this.b) {
                        f3 = 1.0f;
                    }
                    v71Var.j = f3;
                    v71Var.b();
                    return;
                }
                return;
            case 9:
                f81 f81Var = (f81) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                f81Var.T = f3;
                f81Var.invalidate();
                return;
            case 10:
                te1 te1Var = (te1) obj;
                boolean z5 = this.b;
                if (!z5) {
                    te1Var.r.setVisibility(8);
                    pe1 pe1Var = te1Var.Q;
                    if (pe1Var != null) {
                        pe1Var.setVisibility(8);
                    }
                }
                if (z5) {
                    te1Var.f.getEditText().setAllowDrawCursor(true);
                }
                te1Var.c(z5);
                return;
            case 11:
                ImageView imageView = ((wh1) obj).d;
                if (!this.b) {
                    i = 8;
                }
                imageView.setVisibility(i);
                return;
            case 12:
                ll1 ll1Var = (ll1) obj;
                if (ll1Var.n != null && (hl1Var = ll1Var.h) != null) {
                    if (this.b) {
                        hl1Var.setVisibility(4);
                    } else {
                        ll1Var.r.setVisibility(4);
                    }
                    ll1Var.n = null;
                    return;
                }
                return;
            case 13:
                yx1 yx1Var = (yx1) obj;
                AnimatorSet animatorSet3 = yx1Var.a1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        yx1Var.N0.setVisibility(4);
                        return;
                    }
                    if (yx1Var.J0) {
                        view = yx1Var.K0;
                    } else {
                        view = yx1Var.I0;
                    }
                    view.setVisibility(4);
                    return;
                }
                return;
            case 14:
                a52 a52Var = (a52) obj;
                if (a52Var.s2 != null && this.b && a52Var.e2) {
                    o42 o42Var = a52Var.K1;
                    if (o42Var == null || o42Var.X()) {
                        a52Var.E2.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                jd2 jd2Var = (jd2) obj;
                if (jd2Var.h != null && (radialProgressView = jd2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        jd2Var.f.setVisibility(4);
                    }
                    jd2Var.h = null;
                    return;
                }
                return;
            case 16:
                de2 de2Var = (de2) obj;
                if (!this.b) {
                    yg0 yg0Var = de2Var.h;
                    de2Var.h = de2Var.n;
                    de2Var.n = yg0Var;
                    yg0Var.setVisibility(8);
                    de2Var.n.setAlpha(0.0f);
                    de2Var.h.setVisibility(0);
                    de2Var.h.setAlpha(1.0f);
                    return;
                }
                return;
            case 17:
                eg2 eg2Var = (eg2) obj;
                lg2 lg2Var = eg2Var.Hb;
                int b2 = lg2Var.b();
                int i2 = eg2Var.Pb;
                if (i2 != b2) {
                    eg2Var.C0(i2, b2, this.b);
                    return;
                }
                eg2Var.Sb = false;
                lg2Var.d2 = i2;
                return;
            case 18:
                boolean z6 = this.b;
                gi2 gi2Var = (gi2) obj;
                if (animator == gi2Var.e) {
                    if (z6) {
                        f3 = 1.0f;
                    }
                    gi2Var.d = f3;
                    gi2Var.setShown(f3);
                    if (!z6) {
                        gi2Var.setVisibility(8);
                    }
                    gi2Var.a(true);
                    return;
                }
                return;
            case 19:
                cj2 cj2Var = (cj2) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                cj2Var.Y1 = f3;
                cj2Var.B1.setTranslationY((-cn.M(7.0f)) * cj2Var.Y1);
                return;
            case 20:
                vp2 vp2Var = (vp2) obj;
                hy hyVar = vp2Var.a;
                boolean z7 = this.b;
                if (z7) {
                    f3 = 1.0f;
                }
                vp2Var.d = f3;
                hyVar.invalidate();
                if (!z7) {
                    i = 8;
                }
                hyVar.setVisibility(i);
                return;
            case 21:
                if (!this.b) {
                    ((q) obj).L.setVisibility(8);
                    return;
                }
                return;
            case 22:
                qs2 qs2Var = (qs2) obj;
                if (qs2Var.y != null && (radialProgressView2 = qs2Var.H) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        qs2Var.w.setVisibility(4);
                    }
                    qs2Var.y = null;
                    return;
                }
                return;
            case 23:
                bz2 bz2Var = (bz2) obj;
                if (bz2Var.x != null && (radialProgressView3 = bz2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        bz2Var.w.setVisibility(4);
                    }
                    bz2Var.x = null;
                    return;
                }
                return;
            case 24:
                t13 t13Var = (t13) obj;
                AnimatorSet animatorSet4 = t13Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    t13Var.W = null;
                    if (!this.b) {
                        t13Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                if (this.b) {
                    ((d93) obj).d(false, false, true, false);
                    return;
                }
                return;
            case 26:
                ga3 ga3Var = (ga3) obj;
                bm9 bm9Var = ga3Var.n;
                ga3Var.k();
                ga3Var.l();
                boolean z8 = this.b;
                ga3Var.a(z8);
                ga3Var.m.invalidateOutline();
                if (z8) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ga3Var.j = f2;
                if (z8) {
                    ga3Var.k = true;
                    ga3Var.a.invalidate();
                }
                bm9Var.setCustomEmojiEnterProgress(Utilities.i(ga3Var.j, 1.0f, 0.0f));
                if (!z8) {
                    bm9Var.setImportantForAccessibility(0);
                    bm9Var.setSkipDraw(false);
                    ga3Var.f();
                    Runtime.getRuntime().gc();
                    byte b3 = ga3Var.z;
                    if (b3 == 4 || b3 == 5) {
                        z = false;
                    }
                    bm9Var.setCustomEmojiReactionsBackground(z);
                }
                ga3Var.D = false;
                return;
            case 27:
                en3 en3Var = (en3) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                en3Var.h0 = f3;
                en3Var.b();
                return;
            case 28:
                x54 x54Var = (x54) obj;
                a64 a64Var = x54Var.R;
                if (a64Var.a0 && !x54Var.h) {
                    if (!this.b && !x54Var.n) {
                        x54Var.setBackground(null);
                        return;
                    } else if (x54Var.getBackground() == null) {
                        x54Var.setBackground(l8c.W(a64Var.k(), 8, 8));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                ao4 ao4Var = (ao4) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                ao4Var.s = f3;
                ao4Var.invalidate();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 27:
                super.onAnimationStart(animator);
                try {
                    ((en3) this.c).performHapticFeedback(3);
                    return;
                } catch (Exception unused) {
                    return;
                }
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public a8(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    public a8(de2 de2Var) {
        this.a = (byte) 16;
        this.c = de2Var;
    }
}
