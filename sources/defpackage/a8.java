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
import org.telegram.ui.Components.p;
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
                AnimatorSet[] animatorSetArr = ((de) obj).G;
                boolean z = this.b;
                AnimatorSet animatorSet = animatorSetArr[z ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z ? 1 : 0] = null;
                    return;
                }
                return;
            case 5:
                bm0 bm0Var = (bm0) obj;
                AnimatorSet animatorSet2 = bm0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    bm0Var.h = null;
                    return;
                }
                return;
            case 13:
                ((rj1) obj).r = null;
                return;
            case 14:
                kw1 kw1Var = (kw1) obj;
                AnimatorSet animatorSet3 = kw1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    kw1Var.W0 = null;
                    return;
                }
                return;
            case 15:
                ((f32) obj).p2 = null;
                return;
            case 16:
                ((eb2) obj).h = null;
                return;
            case 17:
                this.b = true;
                return;
            case 23:
                ((xp2) obj).y = null;
                return;
            case 24:
                ((iw2) obj).x = null;
                return;
            case 25:
                cz2 cz2Var = (cz2) obj;
                AnimatorSet animatorSet4 = cz2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    cz2Var.T = null;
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
        View m;
        oj1 oj1Var;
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
                c8Var.setTextColor(vo2.f(f3, -1, -9194260));
                c8Var.setIconColor(vo2.f(f3, -1, -9194260));
                return;
            case 1:
                AnimatorSet[] animatorSetArr = ((de) obj).G;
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
                oVar.a1 = f3;
                oVar.r0.setTranslationY(((1.0f - f3) * bm.M(51.0f)) + oVar.q0);
                if (!z3) {
                    oVar.r0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                ((k30) obj).a[this.b ? 1 : 0].setVisibility(8);
                return;
            case 4:
                ld0 ld0Var = (ld0) obj;
                if (!this.b) {
                    ld0Var.setVisibility(4);
                    hl4 hl4Var = ((bd0) ld0Var).H;
                    if (hl4Var.a) {
                        hl4Var.a = false;
                        if (((bd0) hl4Var.d).getParent() != null) {
                            ((WindowManager) hl4Var.c).removeView((bd0) hl4Var.d);
                        }
                        bd0 bd0Var = (bd0) hl4Var.d;
                        bd0Var.F = true;
                        id0 id0Var = bd0Var.E;
                        if (id0Var != null) {
                            if (id0Var.g) {
                                id0Var.g = false;
                                id0Var.b.n(id0Var.a, id0Var.e);
                            }
                            bd0Var.E = null;
                        }
                        hl4Var.d = null;
                        ((ViewGroup) hl4Var.b).requestDisallowInterceptTouchEvent(false);
                        hl4Var.b = null;
                        hl4Var.c = null;
                        return;
                    }
                    return;
                }
                return;
            case 5:
                bm0 bm0Var = (bm0) obj;
                AnimatorSet animatorSet2 = bm0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!this.b) {
                        bm0Var.c.setVisibility(4);
                        return;
                    } else {
                        bm0Var.b.setVisibility(4);
                        return;
                    }
                }
                return;
            case 6:
                ss0 ss0Var = (ss0) obj;
                boolean z4 = this.b;
                if (!z4) {
                    f4 = 0.0f;
                }
                ss0Var.x = f4;
                lrc lrcVar = ss0Var.r;
                if (z4) {
                    f = 0.0f;
                } else {
                    f = -42.0f;
                }
                lrcVar.setTranslationY(bm.M(f));
                cs0 cs0Var = ss0Var.n;
                if (z4) {
                    f3 = 42.0f;
                }
                cs0Var.setTranslationY(bm.M(f3));
                return;
            case 7:
                os0 os0Var = (os0) obj;
                eic eicVar = os0Var.h;
                gs0 gs0Var = os0Var.f;
                js0 js0Var = os0Var.w;
                os0Var.b = false;
                boolean z5 = this.b;
                if (z5) {
                    int i2 = os0Var.e;
                    os0Var.d = i2;
                    os0Var.a0.E = i2;
                    bna.E(i2);
                }
                int b2 = js0Var.b();
                if (z5) {
                    eicVar.x1(os0Var.d);
                    gs0Var.c0();
                    if (js0Var.b() == b2) {
                        bm.Y3(gs0Var);
                    } else {
                        js0Var.f();
                    }
                }
                os0Var.r.setVisibility(8);
                int i3 = os0Var.T;
                if (i3 >= 0) {
                    if (z5 && (m = os0Var.s.m(i3)) != null) {
                        os0Var.U = m.getTop();
                    }
                    eicVar.g1(os0Var.T, (-gs0Var.getPaddingTop()) + os0Var.U);
                }
                super.onAnimationEnd(animator);
                return;
            case 8:
                fy0 fy0Var = (fy0) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                fy0Var.S0 = f3;
                fy0Var.i();
                return;
            case 9:
                e61 e61Var = (e61) obj;
                if (animator == e61Var.g) {
                    e61Var.g = null;
                    if (this.b) {
                        f3 = 1.0f;
                    }
                    e61Var.j = f3;
                    e61Var.b();
                    return;
                }
                return;
            case 10:
                l61 l61Var = (l61) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                l61Var.Q = f3;
                l61Var.invalidate();
                return;
            case 11:
                ad1 ad1Var = (ad1) obj;
                boolean z6 = this.b;
                if (!z6) {
                    ad1Var.r.setVisibility(8);
                    wc1 wc1Var = ad1Var.N;
                    if (wc1Var != null) {
                        wc1Var.setVisibility(8);
                    }
                }
                if (z6) {
                    ad1Var.f.getEditText().setAllowDrawCursor(true);
                }
                ad1Var.c(z6);
                return;
            case 12:
                ImageView imageView = ((cg1) obj).d;
                if (!this.b) {
                    i = 8;
                }
                imageView.setVisibility(i);
                return;
            case 13:
                rj1 rj1Var = (rj1) obj;
                if (rj1Var.r != null && (oj1Var = rj1Var.n) != null) {
                    if (this.b) {
                        oj1Var.setVisibility(4);
                    } else {
                        rj1Var.s.setVisibility(4);
                    }
                    rj1Var.r = null;
                    return;
                }
                return;
            case 14:
                kw1 kw1Var = (kw1) obj;
                AnimatorSet animatorSet3 = kw1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        kw1Var.J0.setVisibility(4);
                        return;
                    }
                    if (kw1Var.F0) {
                        view = kw1Var.G0;
                    } else {
                        view = kw1Var.E0;
                    }
                    view.setVisibility(4);
                    return;
                }
                return;
            case 15:
                f32 f32Var = (f32) obj;
                if (f32Var.p2 != null && this.b && f32Var.b2) {
                    t22 t22Var = f32Var.H1;
                    if (t22Var == null || t22Var.X()) {
                        f32Var.B2.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                eb2 eb2Var = (eb2) obj;
                if (eb2Var.h != null && (radialProgressView = eb2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        eb2Var.f.setVisibility(4);
                    }
                    eb2Var.h = null;
                    return;
                }
                return;
            case 17:
                xb2 xb2Var = (xb2) obj;
                if (!this.b) {
                    lf0 lf0Var = xb2Var.h;
                    xb2Var.h = xb2Var.n;
                    xb2Var.n = lf0Var;
                    lf0Var.setVisibility(8);
                    xb2Var.n.setAlpha(0.0f);
                    xb2Var.h.setVisibility(0);
                    xb2Var.h.setAlpha(1.0f);
                    return;
                }
                return;
            case 18:
                vd2 vd2Var = (vd2) obj;
                ce2 ce2Var = vd2Var.xb;
                int b3 = ce2Var.b();
                int i4 = vd2Var.Fb;
                if (i4 != b3) {
                    vd2Var.B0(i4, b3, this.b);
                    return;
                }
                vd2Var.Ib = false;
                ce2Var.b2 = i4;
                return;
            case 19:
                boolean z7 = this.b;
                sf2 sf2Var = (sf2) obj;
                if (animator == sf2Var.e) {
                    if (z7) {
                        f3 = 1.0f;
                    }
                    sf2Var.d = f3;
                    sf2Var.setShown(f3);
                    if (!z7) {
                        sf2Var.setVisibility(8);
                    }
                    sf2Var.a(true);
                    return;
                }
                return;
            case 20:
                ng2 ng2Var = (ng2) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                ng2Var.V1 = f3;
                ng2Var.y1.setTranslationY((-bm.M(7.0f)) * ng2Var.V1);
                return;
            case 21:
                en2 en2Var = (en2) obj;
                ex exVar = en2Var.a;
                boolean z8 = this.b;
                if (z8) {
                    f3 = 1.0f;
                }
                en2Var.d = f3;
                exVar.invalidate();
                if (!z8) {
                    i = 8;
                }
                exVar.setVisibility(i);
                return;
            case 22:
                if (!this.b) {
                    ((p) obj).I.setVisibility(8);
                    return;
                }
                return;
            case 23:
                xp2 xp2Var = (xp2) obj;
                if (xp2Var.y != null && (radialProgressView2 = xp2Var.E) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        xp2Var.w.setVisibility(4);
                    }
                    xp2Var.y = null;
                    return;
                }
                return;
            case 24:
                iw2 iw2Var = (iw2) obj;
                if (iw2Var.x != null && (radialProgressView3 = iw2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        iw2Var.w.setVisibility(4);
                    }
                    iw2Var.x = null;
                    return;
                }
                return;
            case 25:
                cz2 cz2Var = (cz2) obj;
                AnimatorSet animatorSet4 = cz2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    cz2Var.T = null;
                    if (!this.b) {
                        cz2Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                if (this.b) {
                    ((k63) obj).d(false, false, true, false);
                    return;
                }
                return;
            case 27:
                n73 n73Var = (n73) obj;
                nc9 nc9Var = n73Var.n;
                n73Var.k();
                n73Var.l();
                boolean z9 = this.b;
                n73Var.a(z9);
                n73Var.m.invalidateOutline();
                if (z9) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                n73Var.j = f2;
                if (z9) {
                    n73Var.k = true;
                    n73Var.a.invalidate();
                }
                nc9Var.setCustomEmojiEnterProgress(Utilities.i(n73Var.j, 1.0f, 0.0f));
                if (!z9) {
                    nc9Var.setImportantForAccessibility(0);
                    nc9Var.setSkipDraw(false);
                    n73Var.f();
                    Runtime.getRuntime().gc();
                    byte b4 = n73Var.z;
                    if (b4 == 4 || b4 == 5) {
                        z = false;
                    }
                    nc9Var.setCustomEmojiReactionsBackground(z);
                }
                n73Var.D = false;
                return;
            case 28:
                zi3 zi3Var = (zi3) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                zi3Var.e0 = f3;
                zi3Var.b();
                return;
            default:
                h14 h14Var = (h14) obj;
                k14 k14Var = h14Var.O;
                if (k14Var.U && !h14Var.h) {
                    if (!this.b && !h14Var.n) {
                        h14Var.setBackground(null);
                        return;
                    } else if (h14Var.getBackground() == null) {
                        h14Var.setBackground(nwb.Y(k14Var.k(), 8, 8));
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 28:
                super.onAnimationStart(animator);
                try {
                    ((zi3) this.c).performHapticFeedback(3);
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

    public a8(xb2 xb2Var) {
        this.a = (byte) 17;
        this.c = xb2Var;
    }
}
