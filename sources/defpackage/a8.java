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
                sn0 sn0Var = (sn0) obj;
                AnimatorSet animatorSet2 = sn0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    sn0Var.h = null;
                    return;
                }
                return;
            case 12:
                ((jl1) obj).n = null;
                return;
            case 13:
                wx1 wx1Var = (wx1) obj;
                AnimatorSet animatorSet3 = wx1Var.a1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    wx1Var.a1 = null;
                    return;
                }
                return;
            case 14:
                ((y42) obj).s2 = null;
                return;
            case 15:
                ((id2) obj).h = null;
                return;
            case 16:
                this.b = true;
                return;
            case 22:
                ((os2) obj).y = null;
                return;
            case 23:
                ((zy2) obj).x = null;
                return;
            case 24:
                r13 r13Var = (r13) obj;
                AnimatorSet animatorSet4 = r13Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    r13Var.W = null;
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
        fl1 fl1Var;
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
                c8Var.setTextColor(mr2.f(f3, -1, -9194260));
                c8Var.setIconColor(mr2.f(f3, -1, -9194260));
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
                    tq4 tq4Var = ((ne0) xe0Var).K;
                    if (tq4Var.a) {
                        tq4Var.a = false;
                        if (((ne0) tq4Var.d).getParent() != null) {
                            ((WindowManager) tq4Var.c).removeView((ne0) tq4Var.d);
                        }
                        ne0 ne0Var = (ne0) tq4Var.d;
                        ne0Var.I = true;
                        ue0 ue0Var = ne0Var.H;
                        if (ue0Var != null) {
                            if (ue0Var.g) {
                                ue0Var.g = false;
                                ue0Var.b.n(ue0Var.a, ue0Var.e);
                            }
                            ne0Var.H = null;
                        }
                        tq4Var.d = null;
                        ((ViewGroup) tq4Var.b).requestDisallowInterceptTouchEvent(false);
                        tq4Var.b = null;
                        tq4Var.c = null;
                        return;
                    }
                    return;
                }
                return;
            case 5:
                sn0 sn0Var = (sn0) obj;
                AnimatorSet animatorSet2 = sn0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!this.b) {
                        sn0Var.c.setVisibility(4);
                        return;
                    } else {
                        sn0Var.b.setVisibility(4);
                        return;
                    }
                }
                return;
            case 6:
                gu0 gu0Var = (gu0) obj;
                boolean z4 = this.b;
                if (!z4) {
                    f4 = 0.0f;
                }
                gu0Var.x = f4;
                n4d n4dVar = gu0Var.r;
                if (z4) {
                    f = 0.0f;
                } else {
                    f = -42.0f;
                }
                n4dVar.setTranslationY(cn.M(f));
                st0 st0Var = gu0Var.n;
                if (z4) {
                    f3 = 42.0f;
                }
                st0Var.setTranslationY(cn.M(f3));
                return;
            case 7:
                rz0 rz0Var = (rz0) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                rz0Var.V0 = f3;
                rz0Var.h();
                return;
            case 8:
                t71 t71Var = (t71) obj;
                if (animator == t71Var.g) {
                    t71Var.g = null;
                    if (this.b) {
                        f3 = 1.0f;
                    }
                    t71Var.j = f3;
                    t71Var.b();
                    return;
                }
                return;
            case 9:
                d81 d81Var = (d81) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                d81Var.T = f3;
                d81Var.invalidate();
                return;
            case 10:
                re1 re1Var = (re1) obj;
                boolean z5 = this.b;
                if (!z5) {
                    re1Var.r.setVisibility(8);
                    ne1 ne1Var = re1Var.Q;
                    if (ne1Var != null) {
                        ne1Var.setVisibility(8);
                    }
                }
                if (z5) {
                    re1Var.f.getEditText().setAllowDrawCursor(true);
                }
                re1Var.c(z5);
                return;
            case 11:
                ImageView imageView = ((uh1) obj).d;
                if (!this.b) {
                    i = 8;
                }
                imageView.setVisibility(i);
                return;
            case 12:
                jl1 jl1Var = (jl1) obj;
                if (jl1Var.n != null && (fl1Var = jl1Var.h) != null) {
                    if (this.b) {
                        fl1Var.setVisibility(4);
                    } else {
                        jl1Var.r.setVisibility(4);
                    }
                    jl1Var.n = null;
                    return;
                }
                return;
            case 13:
                wx1 wx1Var = (wx1) obj;
                AnimatorSet animatorSet3 = wx1Var.a1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        wx1Var.N0.setVisibility(4);
                        return;
                    }
                    if (wx1Var.J0) {
                        view = wx1Var.K0;
                    } else {
                        view = wx1Var.I0;
                    }
                    view.setVisibility(4);
                    return;
                }
                return;
            case 14:
                y42 y42Var = (y42) obj;
                if (y42Var.s2 != null && this.b && y42Var.e2) {
                    m42 m42Var = y42Var.K1;
                    if (m42Var == null || m42Var.X()) {
                        y42Var.E2.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                id2 id2Var = (id2) obj;
                if (id2Var.h != null && (radialProgressView = id2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        id2Var.f.setVisibility(4);
                    }
                    id2Var.h = null;
                    return;
                }
                return;
            case 16:
                ce2 ce2Var = (ce2) obj;
                if (!this.b) {
                    yg0 yg0Var = ce2Var.h;
                    ce2Var.h = ce2Var.n;
                    ce2Var.n = yg0Var;
                    yg0Var.setVisibility(8);
                    ce2Var.n.setAlpha(0.0f);
                    ce2Var.h.setVisibility(0);
                    ce2Var.h.setAlpha(1.0f);
                    return;
                }
                return;
            case 17:
                dg2 dg2Var = (dg2) obj;
                kg2 kg2Var = dg2Var.Hb;
                int b2 = kg2Var.b();
                int i2 = dg2Var.Pb;
                if (i2 != b2) {
                    dg2Var.C0(i2, b2, this.b);
                    return;
                }
                dg2Var.Sb = false;
                kg2Var.d2 = i2;
                return;
            case 18:
                boolean z6 = this.b;
                ei2 ei2Var = (ei2) obj;
                if (animator == ei2Var.e) {
                    if (z6) {
                        f3 = 1.0f;
                    }
                    ei2Var.d = f3;
                    ei2Var.setShown(f3);
                    if (!z6) {
                        ei2Var.setVisibility(8);
                    }
                    ei2Var.a(true);
                    return;
                }
                return;
            case 19:
                aj2 aj2Var = (aj2) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                aj2Var.Y1 = f3;
                aj2Var.B1.setTranslationY((-cn.M(7.0f)) * aj2Var.Y1);
                return;
            case 20:
                tp2 tp2Var = (tp2) obj;
                hy hyVar = tp2Var.a;
                boolean z7 = this.b;
                if (z7) {
                    f3 = 1.0f;
                }
                tp2Var.d = f3;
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
                os2 os2Var = (os2) obj;
                if (os2Var.y != null && (radialProgressView2 = os2Var.H) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        os2Var.w.setVisibility(4);
                    }
                    os2Var.y = null;
                    return;
                }
                return;
            case 23:
                zy2 zy2Var = (zy2) obj;
                if (zy2Var.x != null && (radialProgressView3 = zy2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        zy2Var.w.setVisibility(4);
                    }
                    zy2Var.x = null;
                    return;
                }
                return;
            case 24:
                r13 r13Var = (r13) obj;
                AnimatorSet animatorSet4 = r13Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    r13Var.W = null;
                    if (!this.b) {
                        r13Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                if (this.b) {
                    ((b93) obj).d(false, false, true, false);
                    return;
                }
                return;
            case 26:
                ea3 ea3Var = (ea3) obj;
                bl9 bl9Var = ea3Var.n;
                ea3Var.k();
                ea3Var.l();
                boolean z8 = this.b;
                ea3Var.a(z8);
                ea3Var.m.invalidateOutline();
                if (z8) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                ea3Var.j = f2;
                if (z8) {
                    ea3Var.k = true;
                    ea3Var.a.invalidate();
                }
                bl9Var.setCustomEmojiEnterProgress(Utilities.i(ea3Var.j, 1.0f, 0.0f));
                if (!z8) {
                    bl9Var.setImportantForAccessibility(0);
                    bl9Var.setSkipDraw(false);
                    ea3Var.f();
                    Runtime.getRuntime().gc();
                    byte b3 = ea3Var.z;
                    if (b3 == 4 || b3 == 5) {
                        z = false;
                    }
                    bl9Var.setCustomEmojiReactionsBackground(z);
                }
                ea3Var.D = false;
                return;
            case 27:
                cn3 cn3Var = (cn3) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                cn3Var.h0 = f3;
                cn3Var.b();
                return;
            case 28:
                v54 v54Var = (v54) obj;
                y54 y54Var = v54Var.R;
                if (y54Var.a0 && !v54Var.h) {
                    if (!this.b && !v54Var.n) {
                        v54Var.setBackground(null);
                        return;
                    } else if (v54Var.getBackground() == null) {
                        v54Var.setBackground(d7c.W(y54Var.k(), 8, 8));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                yn4 yn4Var = (yn4) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                yn4Var.s = f3;
                yn4Var.invalidate();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 27:
                super.onAnimationStart(animator);
                try {
                    ((cn3) this.c).performHapticFeedback(3);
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

    public a8(ce2 ce2Var) {
        this.a = (byte) 16;
        this.c = ce2Var;
    }
}
