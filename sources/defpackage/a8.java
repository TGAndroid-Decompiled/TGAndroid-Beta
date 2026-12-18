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
                AnimatorSet[] animatorSetArr = ((ee) obj).J;
                boolean z = this.b;
                AnimatorSet animatorSet = animatorSetArr[z ? 1 : 0];
                if (animatorSet != null && animatorSet.equals(animator)) {
                    animatorSetArr[z ? 1 : 0] = null;
                    return;
                }
                return;
            case 5:
                sm0 sm0Var = (sm0) obj;
                AnimatorSet animatorSet2 = sm0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    sm0Var.h = null;
                    return;
                }
                return;
            case 12:
                ((mk1) obj).n = null;
                return;
            case 13:
                zw1 zw1Var = (zw1) obj;
                AnimatorSet animatorSet3 = zw1Var.Z0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    zw1Var.Z0 = null;
                    return;
                }
                return;
            case 14:
                ((d42) obj).s2 = null;
                return;
            case 15:
                ((ic2) obj).h = null;
                return;
            case 16:
                this.b = true;
                return;
            case 22:
                ((nr2) obj).y = null;
                return;
            case 23:
                ((yx2) obj).x = null;
                return;
            case 24:
                r03 r03Var = (r03) obj;
                AnimatorSet animatorSet4 = r03Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    r03Var.W = null;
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
        ik1 ik1Var;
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
                c8Var.setTextColor(lq2.f(f3, -1, -9194260));
                c8Var.setIconColor(lq2.f(f3, -1, -9194260));
                return;
            case 1:
                AnimatorSet[] animatorSetArr = ((ee) obj).J;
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
                oVar.u0.setTranslationY(((1.0f - f3) * cm.M(51.0f)) + oVar.t0);
                if (!z3) {
                    oVar.u0.setVisibility(8);
                    return;
                }
                return;
            case 3:
                ((t30) obj).a[this.b ? 1 : 0].setVisibility(8);
                return;
            case 4:
                xd0 xd0Var = (xd0) obj;
                if (!this.b) {
                    xd0Var.setVisibility(4);
                    pp4 pp4Var = ((nd0) xd0Var).K;
                    if (pp4Var.a) {
                        pp4Var.a = false;
                        if (((nd0) pp4Var.d).getParent() != null) {
                            ((WindowManager) pp4Var.c).removeView((nd0) pp4Var.d);
                        }
                        nd0 nd0Var = (nd0) pp4Var.d;
                        nd0Var.I = true;
                        ud0 ud0Var = nd0Var.H;
                        if (ud0Var != null) {
                            if (ud0Var.g) {
                                ud0Var.g = false;
                                ud0Var.b.n(ud0Var.a, ud0Var.e);
                            }
                            nd0Var.H = null;
                        }
                        pp4Var.d = null;
                        ((ViewGroup) pp4Var.b).requestDisallowInterceptTouchEvent(false);
                        pp4Var.b = null;
                        pp4Var.c = null;
                        return;
                    }
                    return;
                }
                return;
            case 5:
                sm0 sm0Var = (sm0) obj;
                AnimatorSet animatorSet2 = sm0Var.h;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!this.b) {
                        sm0Var.c.setVisibility(4);
                        return;
                    } else {
                        sm0Var.b.setVisibility(4);
                        return;
                    }
                }
                return;
            case 6:
                ht0 ht0Var = (ht0) obj;
                boolean z4 = this.b;
                if (!z4) {
                    f4 = 0.0f;
                }
                ht0Var.x = f4;
                o3d o3dVar = ht0Var.r;
                if (z4) {
                    f = 0.0f;
                } else {
                    f = -42.0f;
                }
                o3dVar.setTranslationY(cm.M(f));
                ts0 ts0Var = ht0Var.n;
                if (z4) {
                    f3 = 42.0f;
                }
                ts0Var.setTranslationY(cm.M(f3));
                return;
            case 7:
                ty0 ty0Var = (ty0) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                ty0Var.V0 = f3;
                ty0Var.h();
                return;
            case 8:
                v61 v61Var = (v61) obj;
                if (animator == v61Var.g) {
                    v61Var.g = null;
                    if (this.b) {
                        f3 = 1.0f;
                    }
                    v61Var.j = f3;
                    v61Var.b();
                    return;
                }
                return;
            case 9:
                f71 f71Var = (f71) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                f71Var.T = f3;
                f71Var.invalidate();
                return;
            case 10:
                ud1 ud1Var = (ud1) obj;
                boolean z5 = this.b;
                if (!z5) {
                    ud1Var.r.setVisibility(8);
                    qd1 qd1Var = ud1Var.Q;
                    if (qd1Var != null) {
                        qd1Var.setVisibility(8);
                    }
                }
                if (z5) {
                    ud1Var.f.getEditText().setAllowDrawCursor(true);
                }
                ud1Var.c(z5);
                return;
            case 11:
                ImageView imageView = ((yg1) obj).d;
                if (!this.b) {
                    i = 8;
                }
                imageView.setVisibility(i);
                return;
            case 12:
                mk1 mk1Var = (mk1) obj;
                if (mk1Var.n != null && (ik1Var = mk1Var.h) != null) {
                    if (this.b) {
                        ik1Var.setVisibility(4);
                    } else {
                        mk1Var.r.setVisibility(4);
                    }
                    mk1Var.n = null;
                    return;
                }
                return;
            case 13:
                zw1 zw1Var = (zw1) obj;
                AnimatorSet animatorSet3 = zw1Var.Z0;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!this.b) {
                        zw1Var.M0.setVisibility(4);
                        return;
                    }
                    if (zw1Var.I0) {
                        view = zw1Var.J0;
                    } else {
                        view = zw1Var.H0;
                    }
                    view.setVisibility(4);
                    return;
                }
                return;
            case 14:
                d42 d42Var = (d42) obj;
                if (d42Var.s2 != null && this.b && d42Var.e2) {
                    r32 r32Var = d42Var.K1;
                    if (r32Var == null || r32Var.X()) {
                        d42Var.E2.setVisibility(4);
                        return;
                    }
                    return;
                }
                return;
            case 15:
                ic2 ic2Var = (ic2) obj;
                if (ic2Var.h != null && (radialProgressView = ic2Var.n) != null) {
                    if (!this.b) {
                        radialProgressView.setVisibility(4);
                        ic2Var.f.setVisibility(4);
                    }
                    ic2Var.h = null;
                    return;
                }
                return;
            case 16:
                cd2 cd2Var = (cd2) obj;
                if (!this.b) {
                    xf0 xf0Var = cd2Var.h;
                    cd2Var.h = cd2Var.n;
                    cd2Var.n = xf0Var;
                    xf0Var.setVisibility(8);
                    cd2Var.n.setAlpha(0.0f);
                    cd2Var.h.setVisibility(0);
                    cd2Var.h.setAlpha(1.0f);
                    return;
                }
                return;
            case 17:
                bf2 bf2Var = (bf2) obj;
                if2 if2Var = bf2Var.Hb;
                int b2 = if2Var.b();
                int i2 = bf2Var.Pb;
                if (i2 != b2) {
                    bf2Var.B0(i2, b2, this.b);
                    return;
                }
                bf2Var.Sb = false;
                if2Var.b2 = i2;
                return;
            case 18:
                boolean z6 = this.b;
                dh2 dh2Var = (dh2) obj;
                if (animator == dh2Var.e) {
                    if (z6) {
                        f3 = 1.0f;
                    }
                    dh2Var.d = f3;
                    dh2Var.setShown(f3);
                    if (!z6) {
                        dh2Var.setVisibility(8);
                    }
                    dh2Var.a(true);
                    return;
                }
                return;
            case 19:
                yh2 yh2Var = (yh2) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                yh2Var.Y1 = f3;
                yh2Var.B1.setTranslationY((-cm.M(7.0f)) * yh2Var.Y1);
                return;
            case 20:
                to2 to2Var = (to2) obj;
                gx gxVar = to2Var.a;
                boolean z7 = this.b;
                if (z7) {
                    f3 = 1.0f;
                }
                to2Var.d = f3;
                gxVar.invalidate();
                if (!z7) {
                    i = 8;
                }
                gxVar.setVisibility(i);
                return;
            case 21:
                if (!this.b) {
                    ((q) obj).L.setVisibility(8);
                    return;
                }
                return;
            case 22:
                nr2 nr2Var = (nr2) obj;
                if (nr2Var.y != null && (radialProgressView2 = nr2Var.H) != null) {
                    if (!this.b) {
                        radialProgressView2.setVisibility(4);
                        nr2Var.w.setVisibility(4);
                    }
                    nr2Var.y = null;
                    return;
                }
                return;
            case 23:
                yx2 yx2Var = (yx2) obj;
                if (yx2Var.x != null && (radialProgressView3 = yx2Var.s) != null) {
                    if (!this.b) {
                        radialProgressView3.setVisibility(4);
                        yx2Var.w.setVisibility(4);
                    }
                    yx2Var.x = null;
                    return;
                }
                return;
            case 24:
                r03 r03Var = (r03) obj;
                AnimatorSet animatorSet4 = r03Var.W;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    r03Var.W = null;
                    if (!this.b) {
                        r03Var.setBackgroundColor(0);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                if (this.b) {
                    ((z73) obj).d(false, false, true, false);
                    return;
                }
                return;
            case 26:
                c93 c93Var = (c93) obj;
                hk9 hk9Var = c93Var.n;
                c93Var.k();
                c93Var.l();
                boolean z8 = this.b;
                c93Var.a(z8);
                c93Var.m.invalidateOutline();
                if (z8) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                c93Var.j = f2;
                if (z8) {
                    c93Var.k = true;
                    c93Var.a.invalidate();
                }
                hk9Var.setCustomEmojiEnterProgress(Utilities.i(c93Var.j, 1.0f, 0.0f));
                if (!z8) {
                    hk9Var.setImportantForAccessibility(0);
                    hk9Var.setSkipDraw(false);
                    c93Var.f();
                    Runtime.getRuntime().gc();
                    byte b3 = c93Var.z;
                    if (b3 == 4 || b3 == 5) {
                        z = false;
                    }
                    hk9Var.setCustomEmojiReactionsBackground(z);
                }
                c93Var.D = false;
                return;
            case 27:
                zl3 zl3Var = (zl3) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                zl3Var.h0 = f3;
                zl3Var.b();
                return;
            case 28:
                q44 q44Var = (q44) obj;
                t44 t44Var = q44Var.R;
                if (t44Var.a0 && !q44Var.h) {
                    if (!this.b && !q44Var.n) {
                        q44Var.setBackground(null);
                        return;
                    } else if (q44Var.getBackground() == null) {
                        q44Var.setBackground(j6c.V(t44Var.k(), 8, 8));
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                vm4 vm4Var = (vm4) obj;
                if (this.b) {
                    f3 = 1.0f;
                }
                vm4Var.s = f3;
                vm4Var.invalidate();
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 27:
                super.onAnimationStart(animator);
                try {
                    ((zl3) this.c).performHapticFeedback(3);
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

    public a8(cd2 cd2Var) {
        this.a = (byte) 16;
        this.c = cd2Var;
    }
}
