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
                AnimatorSet[] animatorSetArr = ((df) obj).J;
                boolean z = this.b;
                AnimatorSet animatorSet = animatorSetArr[z ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z ? 1 : 0] = null;
                    return;
                }
                return;
            case 5:
                pn0 pn0Var = (pn0) obj;
                AnimatorSet animatorSet2 = pn0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    pn0Var.h = null;
                    return;
                }
                return;
            case 12:
                ((fl1) obj).n = null;
                return;
            case 13:
                rx1 rx1Var = (rx1) obj;
                AnimatorSet animatorSet3 = rx1Var.a1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    rx1Var.a1 = null;
                    return;
                }
                return;
            case 14:
                ((t42) obj).s2 = null;
                return;
            case 15:
                ((cd2) obj).h = null;
                return;
            case 16:
                this.b = true;
                return;
            case 22:
                ((is2) obj).y = null;
                return;
            case 23:
                ((ty2) obj).x = null;
                return;
            case 24:
                l13 l13Var = (l13) obj;
                AnimatorSet animatorSet4 = l13Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    l13Var.W = null;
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
        bl1 bl1Var;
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
                c8Var.setTextColor(gr2.f(f3, -1, -9194260));
                c8Var.setIconColor(gr2.f(f3, -1, -9194260));
                return;
            case 1:
                AnimatorSet[] animatorSetArr = ((df) obj).J;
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
                oVar.u0.setTranslationY(((1.0f - f3) * an.M(51.0f)) + oVar.t0);
                if (!z3) {
                    oVar.u0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                ((s40) obj).a[this.b ? 1 : 0].setVisibility(8);
                return;
            case 4:
                ve0 ve0Var = (ve0) obj;
                if (!this.b) {
                    ve0Var.setVisibility(4);
                    mq4 mq4Var = ((le0) ve0Var).K;
                    if (mq4Var.a) {
                        mq4Var.a = false;
                        if (((le0) mq4Var.d).getParent() != null) {
                            ((WindowManager) mq4Var.c).removeView((le0) mq4Var.d);
                        }
                        le0 le0Var = (le0) mq4Var.d;
                        le0Var.I = true;
                        se0 se0Var = le0Var.H;
                        if (se0Var != null) {
                            if (se0Var.g) {
                                se0Var.g = false;
                                se0Var.b.n(se0Var.a, se0Var.e);
                            }
                            le0Var.H = null;
                        }
                        mq4Var.d = null;
                        ((ViewGroup) mq4Var.b).requestDisallowInterceptTouchEvent(false);
                        mq4Var.b = null;
                        mq4Var.c = null;
                        return;
                    }
                    return;
                }
                return;
            case 5:
                pn0 pn0Var = (pn0) obj;
                AnimatorSet animatorSet2 = pn0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!this.b) {
                        pn0Var.c.setVisibility(4);
                        return;
                    } else {
                        pn0Var.b.setVisibility(4);
                        return;
                    }
                }
                return;
            case 6:
                cu0 cu0Var = (cu0) obj;
                boolean z4 = this.b;
                if (!z4) {
                    f4 = 0.0f;
                }
                cu0Var.x = f4;
                epe epeVar = cu0Var.r;
                if (z4) {
                    f = 0.0f;
                } else {
                    f = -42.0f;
                }
                epeVar.setTranslationY(an.M(f));
                ot0 ot0Var = cu0Var.n;
                if (z4) {
                    f3 = 42.0f;
                }
                ot0Var.setTranslationY(an.M(f3));
                return;
            case 7:
                nz0 nz0Var = (nz0) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                nz0Var.V0 = f3;
                nz0Var.h();
                return;
            case 8:
                p71 p71Var = (p71) obj;
                if (animator == p71Var.g) {
                    p71Var.g = null;
                    if (this.b) {
                        f3 = 1.0f;
                    }
                    p71Var.j = f3;
                    p71Var.b();
                    return;
                }
                return;
            case 9:
                z71 z71Var = (z71) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                z71Var.T = f3;
                z71Var.invalidate();
                return;
            case 10:
                ne1 ne1Var = (ne1) obj;
                boolean z5 = this.b;
                if (!z5) {
                    ne1Var.r.setVisibility(8);
                    je1 je1Var = ne1Var.Q;
                    if (je1Var != null) {
                        je1Var.setVisibility(8);
                    }
                }
                if (z5) {
                    ne1Var.f.getEditText().setAllowDrawCursor(true);
                }
                ne1Var.c(z5);
                return;
            case 11:
                ImageView imageView = ((qh1) obj).d;
                if (!this.b) {
                    i = 8;
                }
                imageView.setVisibility(i);
                return;
            case 12:
                fl1 fl1Var = (fl1) obj;
                if (fl1Var.n != null && (bl1Var = fl1Var.h) != null) {
                    if (this.b) {
                        bl1Var.setVisibility(4);
                    } else {
                        fl1Var.r.setVisibility(4);
                    }
                    fl1Var.n = null;
                    return;
                }
                return;
            case 13:
                rx1 rx1Var = (rx1) obj;
                AnimatorSet animatorSet3 = rx1Var.a1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        rx1Var.N0.setVisibility(4);
                        return;
                    }
                    if (rx1Var.J0) {
                        view = rx1Var.K0;
                    } else {
                        view = rx1Var.I0;
                    }
                    view.setVisibility(4);
                    return;
                }
                return;
            case 14:
                t42 t42Var = (t42) obj;
                if (t42Var.s2 != null && this.b && t42Var.e2) {
                    h42 h42Var = t42Var.K1;
                    if (h42Var == null || h42Var.X()) {
                        t42Var.E2.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                cd2 cd2Var = (cd2) obj;
                if (cd2Var.h != null && (radialProgressView = cd2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        cd2Var.f.setVisibility(4);
                    }
                    cd2Var.h = null;
                    return;
                }
                return;
            case 16:
                vd2 vd2Var = (vd2) obj;
                if (!this.b) {
                    vg0 vg0Var = vd2Var.h;
                    vd2Var.h = vd2Var.n;
                    vd2Var.n = vg0Var;
                    vg0Var.setVisibility(8);
                    vd2Var.n.setAlpha(0.0f);
                    vd2Var.h.setVisibility(0);
                    vd2Var.h.setAlpha(1.0f);
                    return;
                }
                return;
            case 17:
                wf2 wf2Var = (wf2) obj;
                dg2 dg2Var = wf2Var.Hb;
                int b2 = dg2Var.b();
                int i2 = wf2Var.Pb;
                if (i2 != b2) {
                    wf2Var.C0(i2, b2, this.b);
                    return;
                }
                wf2Var.Sb = false;
                dg2Var.d2 = i2;
                return;
            case 18:
                boolean z6 = this.b;
                xh2 xh2Var = (xh2) obj;
                if (animator == xh2Var.e) {
                    if (z6) {
                        f3 = 1.0f;
                    }
                    xh2Var.d = f3;
                    xh2Var.setShown(f3);
                    if (!z6) {
                        xh2Var.setVisibility(8);
                    }
                    xh2Var.a(true);
                    return;
                }
                return;
            case 19:
                ti2 ti2Var = (ti2) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                ti2Var.Y1 = f3;
                ti2Var.B1.setTranslationY((-an.M(7.0f)) * ti2Var.Y1);
                return;
            case 20:
                np2 np2Var = (np2) obj;
                fy fyVar = np2Var.a;
                boolean z7 = this.b;
                if (z7) {
                    f3 = 1.0f;
                }
                np2Var.d = f3;
                fyVar.invalidate();
                if (!z7) {
                    i = 8;
                }
                fyVar.setVisibility(i);
                return;
            case 21:
                if (!this.b) {
                    ((q) obj).L.setVisibility(8);
                    return;
                }
                return;
            case 22:
                is2 is2Var = (is2) obj;
                if (is2Var.y != null && (radialProgressView2 = is2Var.H) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        is2Var.w.setVisibility(4);
                    }
                    is2Var.y = null;
                    return;
                }
                return;
            case 23:
                ty2 ty2Var = (ty2) obj;
                if (ty2Var.x != null && (radialProgressView3 = ty2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        ty2Var.w.setVisibility(4);
                    }
                    ty2Var.x = null;
                    return;
                }
                return;
            case 24:
                l13 l13Var = (l13) obj;
                AnimatorSet animatorSet4 = l13Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    l13Var.W = null;
                    if (!this.b) {
                        l13Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                if (this.b) {
                    ((u83) obj).d(false, false, true, false);
                    return;
                }
                return;
            case 26:
                x93 x93Var = (x93) obj;
                vl9 vl9Var = x93Var.n;
                x93Var.k();
                x93Var.l();
                boolean z8 = this.b;
                x93Var.a(z8);
                x93Var.m.invalidateOutline();
                if (z8) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                x93Var.j = f2;
                if (z8) {
                    x93Var.k = true;
                    x93Var.a.invalidate();
                }
                vl9Var.setCustomEmojiEnterProgress(Utilities.i(x93Var.j, 1.0f, 0.0f));
                if (!z8) {
                    vl9Var.setImportantForAccessibility(0);
                    vl9Var.setSkipDraw(false);
                    x93Var.f();
                    Runtime.getRuntime().gc();
                    byte b3 = x93Var.z;
                    if (b3 == 4 || b3 == 5) {
                        z = false;
                    }
                    vl9Var.setCustomEmojiReactionsBackground(z);
                }
                x93Var.D = false;
                return;
            case 27:
                xm3 xm3Var = (xm3) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                xm3Var.h0 = f3;
                xm3Var.b();
                return;
            case 28:
                r54 r54Var = (r54) obj;
                u54 u54Var = r54Var.R;
                if (u54Var.a0 && !r54Var.h) {
                    if (!this.b && !r54Var.n) {
                        r54Var.setBackground(null);
                        return;
                    } else if (r54Var.getBackground() == null) {
                        r54Var.setBackground(ord.W(u54Var.k(), 8, 8));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                tn4 tn4Var = (tn4) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                tn4Var.s = f3;
                tn4Var.invalidate();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 27:
                super.onAnimationStart(animator);
                try {
                    ((xm3) this.c).performHapticFeedback(3);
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

    public a8(vd2 vd2Var) {
        this.a = (byte) 16;
        this.c = vd2Var;
    }
}
