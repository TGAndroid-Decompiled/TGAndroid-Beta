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
                cm0 cm0Var = (cm0) obj;
                AnimatorSet animatorSet2 = cm0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    cm0Var.h = null;
                    return;
                }
                return;
            case 13:
                ((sj1) obj).n = null;
                return;
            case 14:
                gw1 gw1Var = (gw1) obj;
                AnimatorSet animatorSet3 = gw1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    gw1Var.W0 = null;
                    return;
                }
                return;
            case 15:
                ((b32) obj).p2 = null;
                return;
            case 16:
                ((fb2) obj).h = null;
                return;
            case 17:
                this.b = true;
                return;
            case 23:
                ((iq2) obj).y = null;
                return;
            case 24:
                ((tw2) obj).x = null;
                return;
            case 25:
                mz2 mz2Var = (mz2) obj;
                AnimatorSet animatorSet4 = mz2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    mz2Var.T = null;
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
                c8Var.setTextColor(hp2.f(f3, -1, -9194260));
                c8Var.setIconColor(hp2.f(f3, -1, -9194260));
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
                ((j30) obj).a[this.b ? 1 : 0].setVisibility(8);
                return;
            case 4:
                md0 md0Var = (md0) obj;
                if (!this.b) {
                    md0Var.setVisibility(4);
                    wl4 wl4Var = ((cd0) md0Var).H;
                    if (wl4Var.a) {
                        wl4Var.a = false;
                        if (((cd0) wl4Var.d).getParent() != null) {
                            ((WindowManager) wl4Var.c).removeView((cd0) wl4Var.d);
                        }
                        cd0 cd0Var = (cd0) wl4Var.d;
                        cd0Var.F = true;
                        jd0 jd0Var = cd0Var.E;
                        if (jd0Var != null) {
                            if (jd0Var.g) {
                                jd0Var.g = false;
                                jd0Var.b.n(jd0Var.a, jd0Var.e);
                            }
                            cd0Var.E = null;
                        }
                        wl4Var.d = null;
                        ((ViewGroup) wl4Var.b).requestDisallowInterceptTouchEvent(false);
                        wl4Var.b = null;
                        wl4Var.c = null;
                        return;
                    }
                    return;
                }
                return;
            case 5:
                cm0 cm0Var = (cm0) obj;
                AnimatorSet animatorSet2 = cm0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!this.b) {
                        cm0Var.c.setVisibility(4);
                        return;
                    } else {
                        cm0Var.b.setVisibility(4);
                        return;
                    }
                }
                return;
            case 6:
                ts0 ts0Var = (ts0) obj;
                boolean z4 = this.b;
                if (!z4) {
                    f4 = 0.0f;
                }
                ts0Var.x = f4;
                gtc gtcVar = ts0Var.r;
                if (z4) {
                    f = 0.0f;
                } else {
                    f = -42.0f;
                }
                gtcVar.setTranslationY(bm.M(f));
                ds0 ds0Var = ts0Var.n;
                if (z4) {
                    f3 = 42.0f;
                }
                ds0Var.setTranslationY(bm.M(f3));
                return;
            case 7:
                ps0 ps0Var = (ps0) obj;
                yjc yjcVar = ps0Var.h;
                hs0 hs0Var = ps0Var.f;
                ks0 ks0Var = ps0Var.w;
                ps0Var.b = false;
                boolean z5 = this.b;
                if (z5) {
                    int i2 = ps0Var.e;
                    ps0Var.d = i2;
                    ps0Var.a0.E = i2;
                    joa.E(i2);
                }
                int b2 = ks0Var.b();
                if (z5) {
                    yjcVar.x1(ps0Var.d);
                    hs0Var.d0();
                    if (ks0Var.b() == b2) {
                        bm.Y3(hs0Var);
                    } else {
                        ks0Var.f();
                    }
                }
                ps0Var.r.setVisibility(8);
                int i3 = ps0Var.T;
                if (i3 >= 0) {
                    if (z5 && (m = ps0Var.s.m(i3)) != null) {
                        ps0Var.U = m.getTop();
                    }
                    yjcVar.g1(ps0Var.T, (-hs0Var.getPaddingTop()) + ps0Var.U);
                }
                super.onAnimationEnd(animator);
                return;
            case 8:
                fy0 fy0Var = (fy0) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                fy0Var.S0 = f3;
                fy0Var.h();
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
                o61 o61Var = (o61) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                o61Var.Q = f3;
                o61Var.invalidate();
                return;
            case 11:
                dd1 dd1Var = (dd1) obj;
                boolean z6 = this.b;
                if (!z6) {
                    dd1Var.r.setVisibility(8);
                    zc1 zc1Var = dd1Var.N;
                    if (zc1Var != null) {
                        zc1Var.setVisibility(8);
                    }
                }
                if (z6) {
                    dd1Var.f.getEditText().setAllowDrawCursor(true);
                }
                dd1Var.c(z6);
                return;
            case 12:
                ImageView imageView = ((eg1) obj).d;
                if (!this.b) {
                    i = 8;
                }
                imageView.setVisibility(i);
                return;
            case 13:
                sj1 sj1Var = (sj1) obj;
                if (sj1Var.n != null && (oj1Var = sj1Var.h) != null) {
                    if (this.b) {
                        oj1Var.setVisibility(4);
                    } else {
                        sj1Var.r.setVisibility(4);
                    }
                    sj1Var.n = null;
                    return;
                }
                return;
            case 14:
                gw1 gw1Var = (gw1) obj;
                AnimatorSet animatorSet3 = gw1Var.W0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        gw1Var.J0.setVisibility(4);
                        return;
                    }
                    if (gw1Var.F0) {
                        view = gw1Var.G0;
                    } else {
                        view = gw1Var.E0;
                    }
                    view.setVisibility(4);
                    return;
                }
                return;
            case 15:
                b32 b32Var = (b32) obj;
                if (b32Var.p2 != null && this.b && b32Var.b2) {
                    p22 p22Var = b32Var.H1;
                    if (p22Var == null || p22Var.Y()) {
                        b32Var.B2.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                fb2 fb2Var = (fb2) obj;
                if (fb2Var.h != null && (radialProgressView = fb2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        fb2Var.f.setVisibility(4);
                    }
                    fb2Var.h = null;
                    return;
                }
                return;
            case 17:
                zb2 zb2Var = (zb2) obj;
                if (!this.b) {
                    mf0 mf0Var = zb2Var.h;
                    zb2Var.h = zb2Var.n;
                    zb2Var.n = mf0Var;
                    mf0Var.setVisibility(8);
                    zb2Var.n.setAlpha(0.0f);
                    zb2Var.h.setVisibility(0);
                    zb2Var.h.setAlpha(1.0f);
                    return;
                }
                return;
            case 18:
                yd2 yd2Var = (yd2) obj;
                fe2 fe2Var = yd2Var.Ab;
                int b3 = fe2Var.b();
                int i4 = yd2Var.Ib;
                if (i4 != b3) {
                    yd2Var.B0(i4, b3, this.b);
                    return;
                }
                yd2Var.Lb = false;
                fe2Var.b2 = i4;
                return;
            case 19:
                boolean z7 = this.b;
                ag2 ag2Var = (ag2) obj;
                if (animator == ag2Var.e) {
                    if (z7) {
                        f3 = 1.0f;
                    }
                    ag2Var.d = f3;
                    ag2Var.setShown(f3);
                    if (!z7) {
                        ag2Var.setVisibility(8);
                    }
                    ag2Var.a(true);
                    return;
                }
                return;
            case 20:
                vg2 vg2Var = (vg2) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                vg2Var.V1 = f3;
                vg2Var.y1.setTranslationY((-bm.M(7.0f)) * vg2Var.V1);
                return;
            case 21:
                qn2 qn2Var = (qn2) obj;
                ex exVar = qn2Var.a;
                boolean z8 = this.b;
                if (z8) {
                    f3 = 1.0f;
                }
                qn2Var.d = f3;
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
                iq2 iq2Var = (iq2) obj;
                if (iq2Var.y != null && (radialProgressView2 = iq2Var.E) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        iq2Var.w.setVisibility(4);
                    }
                    iq2Var.y = null;
                    return;
                }
                return;
            case 24:
                tw2 tw2Var = (tw2) obj;
                if (tw2Var.x != null && (radialProgressView3 = tw2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        tw2Var.w.setVisibility(4);
                    }
                    tw2Var.x = null;
                    return;
                }
                return;
            case 25:
                mz2 mz2Var = (mz2) obj;
                AnimatorSet animatorSet4 = mz2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    mz2Var.T = null;
                    if (!this.b) {
                        mz2Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                if (this.b) {
                    ((w63) obj).d(false, false, true, false);
                    return;
                }
                return;
            case 27:
                z73 z73Var = (z73) obj;
                md9 md9Var = z73Var.n;
                z73Var.k();
                z73Var.l();
                boolean z9 = this.b;
                z73Var.a(z9);
                z73Var.m.invalidateOutline();
                if (z9) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                z73Var.j = f2;
                if (z9) {
                    z73Var.k = true;
                    z73Var.a.invalidate();
                }
                md9Var.setCustomEmojiEnterProgress(Utilities.i(z73Var.j, 1.0f, 0.0f));
                if (!z9) {
                    md9Var.setImportantForAccessibility(0);
                    md9Var.setSkipDraw(false);
                    z73Var.f();
                    Runtime.getRuntime().gc();
                    byte b4 = z73Var.z;
                    if (b4 == 4 || b4 == 5) {
                        z = false;
                    }
                    md9Var.setCustomEmojiReactionsBackground(z);
                }
                z73Var.D = false;
                return;
            case 28:
                lj3 lj3Var = (lj3) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                lj3Var.e0 = f3;
                lj3Var.b();
                return;
            default:
                v14 v14Var = (v14) obj;
                y14 y14Var = v14Var.O;
                if (y14Var.U && !v14Var.h) {
                    if (!this.b && !v14Var.n) {
                        v14Var.setBackground(null);
                        return;
                    } else if (v14Var.getBackground() == null) {
                        v14Var.setBackground(gyb.V(y14Var.k(), 8, 8));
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
                    ((lj3) this.c).performHapticFeedback(3);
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

    public a8(zb2 zb2Var) {
        this.a = (byte) 17;
        this.c = zb2Var;
    }
}
