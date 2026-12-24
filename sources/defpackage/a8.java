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
            case 12:
                ((pj1) obj).n = null;
                return;
            case 13:
                zv1 zv1Var = (zv1) obj;
                AnimatorSet animatorSet3 = zv1Var.X0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    zv1Var.X0 = null;
                    return;
                }
                return;
            case 14:
                ((u22) obj).p2 = null;
                return;
            case 15:
                ((eb2) obj).h = null;
                return;
            case 16:
                this.b = true;
                return;
            case 22:
                ((gq2) obj).y = null;
                return;
            case 23:
                ((qw2) obj).x = null;
                return;
            case 24:
                jz2 jz2Var = (jz2) obj;
                AnimatorSet animatorSet4 = jz2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    jz2Var.T = null;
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
        lj1 lj1Var;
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
                c8Var.setTextColor(fp2.f(f3, -1, -9194260));
                c8Var.setIconColor(fp2.f(f3, -1, -9194260));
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
                    sl4 sl4Var = ((cd0) md0Var).H;
                    if (sl4Var.a) {
                        sl4Var.a = false;
                        if (((cd0) sl4Var.d).getParent() != null) {
                            ((WindowManager) sl4Var.c).removeView((cd0) sl4Var.d);
                        }
                        cd0 cd0Var = (cd0) sl4Var.d;
                        cd0Var.F = true;
                        jd0 jd0Var = cd0Var.E;
                        if (jd0Var != null) {
                            if (jd0Var.g) {
                                jd0Var.g = false;
                                jd0Var.b.n(jd0Var.a, jd0Var.e);
                            }
                            cd0Var.E = null;
                        }
                        sl4Var.d = null;
                        ((ViewGroup) sl4Var.b).requestDisallowInterceptTouchEvent(false);
                        sl4Var.b = null;
                        sl4Var.c = null;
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
                ps0 ps0Var = (ps0) obj;
                boolean z4 = this.b;
                if (!z4) {
                    f4 = 0.0f;
                }
                ps0Var.x = f4;
                nwc nwcVar = ps0Var.r;
                if (z4) {
                    f = 0.0f;
                } else {
                    f = -42.0f;
                }
                nwcVar.setTranslationY(bm.M(f));
                bs0 bs0Var = ps0Var.n;
                if (z4) {
                    f3 = 42.0f;
                }
                bs0Var.setTranslationY(bm.M(f3));
                return;
            case 7:
                by0 by0Var = (by0) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                by0Var.S0 = f3;
                by0Var.i();
                return;
            case 8:
                b61 b61Var = (b61) obj;
                if (animator == b61Var.g) {
                    b61Var.g = null;
                    if (this.b) {
                        f3 = 1.0f;
                    }
                    b61Var.j = f3;
                    b61Var.b();
                    return;
                }
                return;
            case 9:
                l61 l61Var = (l61) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                l61Var.Q = f3;
                l61Var.invalidate();
                return;
            case 10:
                ad1 ad1Var = (ad1) obj;
                boolean z5 = this.b;
                if (!z5) {
                    ad1Var.r.setVisibility(8);
                    wc1 wc1Var = ad1Var.N;
                    if (wc1Var != null) {
                        wc1Var.setVisibility(8);
                    }
                }
                if (z5) {
                    ad1Var.f.getEditText().setAllowDrawCursor(true);
                }
                ad1Var.c(z5);
                return;
            case 11:
                ImageView imageView = ((bg1) obj).d;
                if (!this.b) {
                    i = 8;
                }
                imageView.setVisibility(i);
                return;
            case 12:
                pj1 pj1Var = (pj1) obj;
                if (pj1Var.n != null && (lj1Var = pj1Var.h) != null) {
                    if (this.b) {
                        lj1Var.setVisibility(4);
                    } else {
                        pj1Var.r.setVisibility(4);
                    }
                    pj1Var.n = null;
                    return;
                }
                return;
            case 13:
                zv1 zv1Var = (zv1) obj;
                AnimatorSet animatorSet3 = zv1Var.X0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        zv1Var.K0.setVisibility(4);
                        return;
                    }
                    if (zv1Var.G0) {
                        view = zv1Var.H0;
                    } else {
                        view = zv1Var.F0;
                    }
                    view.setVisibility(4);
                    return;
                }
                return;
            case 14:
                u22 u22Var = (u22) obj;
                if (u22Var.p2 != null && this.b && u22Var.b2) {
                    i22 i22Var = u22Var.H1;
                    if (i22Var == null || i22Var.X()) {
                        u22Var.B2.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 15:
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
            case 16:
                yb2 yb2Var = (yb2) obj;
                if (!this.b) {
                    mf0 mf0Var = yb2Var.h;
                    yb2Var.h = yb2Var.n;
                    yb2Var.n = mf0Var;
                    mf0Var.setVisibility(8);
                    yb2Var.n.setAlpha(0.0f);
                    yb2Var.h.setVisibility(0);
                    yb2Var.h.setAlpha(1.0f);
                    return;
                }
                return;
            case 17:
                yd2 yd2Var = (yd2) obj;
                fe2 fe2Var = yd2Var.Ab;
                int b2 = fe2Var.b();
                int i2 = yd2Var.Ib;
                if (i2 != b2) {
                    yd2Var.C0(i2, b2, this.b);
                    return;
                }
                yd2Var.Lb = false;
                fe2Var.b2 = i2;
                return;
            case 18:
                boolean z6 = this.b;
                ag2 ag2Var = (ag2) obj;
                if (animator == ag2Var.e) {
                    if (z6) {
                        f3 = 1.0f;
                    }
                    ag2Var.d = f3;
                    ag2Var.setShown(f3);
                    if (!z6) {
                        ag2Var.setVisibility(8);
                    }
                    ag2Var.a(true);
                    return;
                }
                return;
            case 19:
                vg2 vg2Var = (vg2) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                vg2Var.V1 = f3;
                vg2Var.y1.setTranslationY((-bm.M(7.0f)) * vg2Var.V1);
                return;
            case 20:
                on2 on2Var = (on2) obj;
                ex exVar = on2Var.a;
                boolean z7 = this.b;
                if (z7) {
                    f3 = 1.0f;
                }
                on2Var.d = f3;
                exVar.invalidate();
                if (!z7) {
                    i = 8;
                }
                exVar.setVisibility(i);
                return;
            case 21:
                if (!this.b) {
                    ((p) obj).I.setVisibility(8);
                    return;
                }
                return;
            case 22:
                gq2 gq2Var = (gq2) obj;
                if (gq2Var.y != null && (radialProgressView2 = gq2Var.E) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        gq2Var.w.setVisibility(4);
                    }
                    gq2Var.y = null;
                    return;
                }
                return;
            case 23:
                qw2 qw2Var = (qw2) obj;
                if (qw2Var.x != null && (radialProgressView3 = qw2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        qw2Var.w.setVisibility(4);
                    }
                    qw2Var.x = null;
                    return;
                }
                return;
            case 24:
                jz2 jz2Var = (jz2) obj;
                AnimatorSet animatorSet4 = jz2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    jz2Var.T = null;
                    if (!this.b) {
                        jz2Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                if (this.b) {
                    ((r63) obj).d(false, false, true, false);
                    return;
                }
                return;
            case 26:
                u73 u73Var = (u73) obj;
                hf9 hf9Var = u73Var.n;
                u73Var.k();
                u73Var.l();
                boolean z8 = this.b;
                u73Var.a(z8);
                u73Var.m.invalidateOutline();
                if (z8) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                u73Var.j = f2;
                if (z8) {
                    u73Var.k = true;
                    u73Var.a.invalidate();
                }
                hf9Var.setCustomEmojiEnterProgress(Utilities.i(u73Var.j, 1.0f, 0.0f));
                if (!z8) {
                    hf9Var.setImportantForAccessibility(0);
                    hf9Var.setSkipDraw(false);
                    u73Var.f();
                    Runtime.getRuntime().gc();
                    byte b3 = u73Var.z;
                    if (b3 == 4 || b3 == 5) {
                        z = false;
                    }
                    hf9Var.setCustomEmojiReactionsBackground(z);
                }
                u73Var.D = false;
                return;
            case 27:
                kj3 kj3Var = (kj3) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                kj3Var.e0 = f3;
                kj3Var.b();
                return;
            case 28:
                u14 u14Var = (u14) obj;
                x14 x14Var = u14Var.O;
                if (x14Var.U && !u14Var.h) {
                    if (!this.b && !u14Var.n) {
                        u14Var.setBackground(null);
                        return;
                    } else if (u14Var.getBackground() == null) {
                        u14Var.setBackground(p0c.W(x14Var.k(), 8, 8));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                ej4 ej4Var = (ej4) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                ej4Var.s = f3;
                ej4Var.invalidate();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 27:
                super.onAnimationStart(animator);
                try {
                    ((kj3) this.c).performHapticFeedback(3);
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

    public a8(yb2 yb2Var) {
        this.a = (byte) 16;
        this.c = yb2Var;
    }
}
