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
                AnimatorSet[] animatorSetArr = ((wd) obj).G;
                boolean z = this.b;
                AnimatorSet animatorSet = animatorSetArr[z ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z ? 1 : 0] = null;
                    return;
                }
                return;
            case 5:
                wl0 wl0Var = (wl0) obj;
                AnimatorSet animatorSet2 = wl0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    wl0Var.h = null;
                    return;
                }
                return;
            case 13:
                ((nj1) obj).r = null;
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
                ((za2) obj).h = null;
                return;
            case 17:
                this.b = true;
                return;
            case 23:
                ((sp2) obj).y = null;
                return;
            case 24:
                ((dw2) obj).x = null;
                return;
            case 25:
                xy2 xy2Var = (xy2) obj;
                AnimatorSet animatorSet4 = xy2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    xy2Var.T = null;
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
        kj1 kj1Var;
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
                c8Var.setTextColor(qo2.f(f3, -1, -9194260));
                c8Var.setIconColor(qo2.f(f3, -1, -9194260));
                return;
            case 1:
                AnimatorSet[] animatorSetArr = ((wd) obj).G;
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
                oVar.r0.setTranslationY(((1.0f - f3) * ul.M(51.0f)) + oVar.q0);
                if (!z3) {
                    oVar.r0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                ((f30) obj).a[this.b ? 1 : 0].setVisibility(8);
                return;
            case 4:
                gd0 gd0Var = (gd0) obj;
                if (!this.b) {
                    gd0Var.setVisibility(4);
                    dl4 dl4Var = ((wc0) gd0Var).H;
                    if (dl4Var.a) {
                        dl4Var.a = false;
                        if (((wc0) dl4Var.d).getParent() != null) {
                            ((WindowManager) dl4Var.c).removeView((wc0) dl4Var.d);
                        }
                        wc0 wc0Var = (wc0) dl4Var.d;
                        wc0Var.F = true;
                        dd0 dd0Var = wc0Var.E;
                        if (dd0Var != null) {
                            if (dd0Var.g) {
                                dd0Var.g = false;
                                dd0Var.b.n(dd0Var.a, dd0Var.e);
                            }
                            wc0Var.E = null;
                        }
                        dl4Var.d = null;
                        ((ViewGroup) dl4Var.b).requestDisallowInterceptTouchEvent(false);
                        dl4Var.b = null;
                        dl4Var.c = null;
                        return;
                    }
                    return;
                }
                return;
            case 5:
                wl0 wl0Var = (wl0) obj;
                AnimatorSet animatorSet2 = wl0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!this.b) {
                        wl0Var.c.setVisibility(4);
                        return;
                    } else {
                        wl0Var.b.setVisibility(4);
                        return;
                    }
                }
                return;
            case 6:
                ns0 ns0Var = (ns0) obj;
                boolean z4 = this.b;
                if (!z4) {
                    f4 = 0.0f;
                }
                ns0Var.x = f4;
                sqc sqcVar = ns0Var.r;
                if (z4) {
                    f = 0.0f;
                } else {
                    f = -42.0f;
                }
                sqcVar.setTranslationY(ul.M(f));
                xr0 xr0Var = ns0Var.n;
                if (z4) {
                    f3 = 42.0f;
                }
                xr0Var.setTranslationY(ul.M(f3));
                return;
            case 7:
                js0 js0Var = (js0) obj;
                khc khcVar = js0Var.h;
                bs0 bs0Var = js0Var.f;
                es0 es0Var = js0Var.w;
                js0Var.b = false;
                boolean z5 = this.b;
                if (z5) {
                    int i2 = js0Var.e;
                    js0Var.d = i2;
                    js0Var.a0.E = i2;
                    fma.E(i2);
                }
                int b2 = es0Var.b();
                if (z5) {
                    khcVar.x1(js0Var.d);
                    bs0Var.c0();
                    if (es0Var.b() == b2) {
                        ul.X3(bs0Var);
                    } else {
                        es0Var.f();
                    }
                }
                js0Var.r.setVisibility(8);
                int i3 = js0Var.T;
                if (i3 >= 0) {
                    if (z5 && (m = js0Var.s.m(i3)) != null) {
                        js0Var.U = m.getTop();
                    }
                    khcVar.g1(js0Var.T, (-bs0Var.getPaddingTop()) + js0Var.U);
                }
                super.onAnimationEnd(animator);
                return;
            case 8:
                ay0 ay0Var = (ay0) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                ay0Var.S0 = f3;
                ay0Var.i();
                return;
            case 9:
                z51 z51Var = (z51) obj;
                if (animator == z51Var.g) {
                    z51Var.g = null;
                    if (this.b) {
                        f3 = 1.0f;
                    }
                    z51Var.j = f3;
                    z51Var.b();
                    return;
                }
                return;
            case 10:
                g61 g61Var = (g61) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                g61Var.Q = f3;
                g61Var.invalidate();
                return;
            case 11:
                vc1 vc1Var = (vc1) obj;
                boolean z6 = this.b;
                if (!z6) {
                    vc1Var.r.setVisibility(8);
                    rc1 rc1Var = vc1Var.N;
                    if (rc1Var != null) {
                        rc1Var.setVisibility(8);
                    }
                }
                if (z6) {
                    vc1Var.f.getEditText().setAllowDrawCursor(true);
                }
                vc1Var.c(z6);
                return;
            case 12:
                ImageView imageView = ((yf1) obj).d;
                if (!this.b) {
                    i = 8;
                }
                imageView.setVisibility(i);
                return;
            case 13:
                nj1 nj1Var = (nj1) obj;
                if (nj1Var.r != null && (kj1Var = nj1Var.n) != null) {
                    if (this.b) {
                        kj1Var.setVisibility(4);
                    } else {
                        nj1Var.s.setVisibility(4);
                    }
                    nj1Var.r = null;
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
                    if (p22Var == null || p22Var.X()) {
                        b32Var.B2.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 16:
                za2 za2Var = (za2) obj;
                if (za2Var.h != null && (radialProgressView = za2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        za2Var.f.setVisibility(4);
                    }
                    za2Var.h = null;
                    return;
                }
                return;
            case 17:
                sb2 sb2Var = (sb2) obj;
                if (!this.b) {
                    gf0 gf0Var = sb2Var.h;
                    sb2Var.h = sb2Var.n;
                    sb2Var.n = gf0Var;
                    gf0Var.setVisibility(8);
                    sb2Var.n.setAlpha(0.0f);
                    sb2Var.h.setVisibility(0);
                    sb2Var.h.setAlpha(1.0f);
                    return;
                }
                return;
            case 18:
                qd2 qd2Var = (qd2) obj;
                xd2 xd2Var = qd2Var.xb;
                int b3 = xd2Var.b();
                int i4 = qd2Var.Fb;
                if (i4 != b3) {
                    qd2Var.B0(i4, b3, this.b);
                    return;
                }
                qd2Var.Ib = false;
                xd2Var.b2 = i4;
                return;
            case 19:
                boolean z7 = this.b;
                of2 of2Var = (of2) obj;
                if (animator == of2Var.e) {
                    if (z7) {
                        f3 = 1.0f;
                    }
                    of2Var.d = f3;
                    of2Var.setShown(f3);
                    if (!z7) {
                        of2Var.setVisibility(8);
                    }
                    of2Var.a(true);
                    return;
                }
                return;
            case 20:
                jg2 jg2Var = (jg2) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                jg2Var.V1 = f3;
                jg2Var.y1.setTranslationY((-ul.M(7.0f)) * jg2Var.V1);
                return;
            case 21:
                zm2 zm2Var = (zm2) obj;
                zw zwVar = zm2Var.a;
                boolean z8 = this.b;
                if (z8) {
                    f3 = 1.0f;
                }
                zm2Var.d = f3;
                zwVar.invalidate();
                if (!z8) {
                    i = 8;
                }
                zwVar.setVisibility(i);
                return;
            case 22:
                if (!this.b) {
                    ((p) obj).I.setVisibility(8);
                    return;
                }
                return;
            case 23:
                sp2 sp2Var = (sp2) obj;
                if (sp2Var.y != null && (radialProgressView2 = sp2Var.E) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        sp2Var.w.setVisibility(4);
                    }
                    sp2Var.y = null;
                    return;
                }
                return;
            case 24:
                dw2 dw2Var = (dw2) obj;
                if (dw2Var.x != null && (radialProgressView3 = dw2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        dw2Var.w.setVisibility(4);
                    }
                    dw2Var.x = null;
                    return;
                }
                return;
            case 25:
                xy2 xy2Var = (xy2) obj;
                AnimatorSet animatorSet4 = xy2Var.T;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    xy2Var.T = null;
                    if (!this.b) {
                        xy2Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                if (this.b) {
                    ((e63) obj).d(false, false, true, false);
                    return;
                }
                return;
            case 27:
                h73 h73Var = (h73) obj;
                ib9 ib9Var = h73Var.n;
                h73Var.k();
                h73Var.l();
                boolean z9 = this.b;
                h73Var.a(z9);
                h73Var.m.invalidateOutline();
                if (z9) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                h73Var.j = f2;
                if (z9) {
                    h73Var.k = true;
                    h73Var.a.invalidate();
                }
                ib9Var.setCustomEmojiEnterProgress(Utilities.i(h73Var.j, 1.0f, 0.0f));
                if (!z9) {
                    ib9Var.setImportantForAccessibility(0);
                    ib9Var.setSkipDraw(false);
                    h73Var.f();
                    Runtime.getRuntime().gc();
                    byte b4 = h73Var.z;
                    if (b4 == 4 || b4 == 5) {
                        z = false;
                    }
                    ib9Var.setCustomEmojiReactionsBackground(z);
                }
                h73Var.D = false;
                return;
            case 28:
                ti3 ti3Var = (ti3) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                ti3Var.e0 = f3;
                ti3Var.b();
                return;
            default:
                c14 c14Var = (c14) obj;
                f14 f14Var = c14Var.O;
                if (f14Var.U && !c14Var.h) {
                    if (!this.b && !c14Var.n) {
                        c14Var.setBackground(null);
                        return;
                    } else if (c14Var.getBackground() == null) {
                        c14Var.setBackground(svb.Y(f14Var.k(), 8, 8));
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
                    ((ti3) this.c).performHapticFeedback(3);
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

    public a8(sb2 sb2Var) {
        this.a = (byte) 17;
        this.c = sb2Var;
    }
}
