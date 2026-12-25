package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.s;
public final class p01 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public p01(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 21:
                ((z82) this.b).a.g0 = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = 0.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                u01 u01Var = (u01) obj;
                if (u01Var.J == animator) {
                    u01Var.K = u01Var.L;
                    Iterator it = u01Var.M.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    return;
                }
                return;
            case 1:
                c11 c11Var = (c11) obj;
                u01 u01Var2 = c11Var.a;
                if (u01Var2 != null) {
                    u01Var2.b = true;
                    u01Var2.invalidate();
                }
                if (c11Var.b0) {
                    f = 1.0f;
                }
                c11Var.c0 = f;
                c11Var.invalidate();
                if (!c11Var.b0) {
                    c11Var.V.clear();
                    return;
                }
                return;
            case 2:
            default:
                super.onAnimationEnd(animator);
                return;
            case 3:
                ((nd1) obj).x = null;
                return;
            case 4:
                re1 re1Var = ((le1) obj).k0;
                if (re1Var.j0 == animator) {
                    re1Var.j0 = null;
                    re1Var.f.getEditText().setScrollY(re1Var.f0);
                    return;
                }
                return;
            case 5:
                yi1 yi1Var = (yi1) ((x) obj).b;
                if (animator.equals(yi1Var.V)) {
                    yi1Var.V = null;
                    return;
                }
                return;
            case 6:
                yi1 yi1Var2 = (yi1) obj;
                if (animator.equals(yi1Var2.V)) {
                    yi1Var2.V = null;
                    return;
                }
                return;
            case 7:
                ((vj1) obj).L.setVisibility(8);
                return;
            case 8:
                yk1 yk1Var = (yk1) obj;
                ik1 ik1Var = yk1Var.q0;
                if (ik1Var != null) {
                    if (ik1Var.getParent() != null) {
                        ((ViewGroup) yk1Var.q0.getParent()).removeView(yk1Var.q0);
                    }
                    yk1Var.q0 = null;
                }
                yk1Var.s0 = null;
                super.onAnimationEnd(animator);
                return;
            case 9:
                fs1 fs1Var = (fs1) obj;
                if (fs1Var.a) {
                    fs1Var.d.setTranslationY(0.0f);
                }
                if (fs1Var.b) {
                    fs1Var.e.setTranslationY(0.0f);
                }
                if (fs1Var.f) {
                    fs1Var.h.setTranslationY(0.0f);
                }
                yg0 yg0Var = fs1Var.c;
                if (yg0Var != null) {
                    yg0Var.setTranslationY(0.0f);
                }
                fs1Var.n.a3[1] = null;
                return;
            case 10:
                ju1 ju1Var = (ju1) obj;
                ju1Var.setAnimatedTop(0);
                View view = ju1Var.y2;
                if (view != null && view.getVisibility() == 0) {
                    ju1Var.y2.setTranslationY(((1.0f - ju1Var.getTopViewEnterProgress()) * ju1Var.y2.getLayoutParams().height) + ju1Var.L2);
                }
                ju1Var.D9.U9 = null;
                return;
            case 11:
                cw1 cw1Var = (cw1) ((v5) obj).c;
                s sVar = cw1Var.c.U.u3;
                if (sVar != null) {
                    sVar.setIsMessageTransition(false);
                    cw1Var.c.U.u3.v();
                    cw1Var.c.U.u3.setVisibility(4);
                    return;
                }
                return;
            case 12:
                cw1 cw1Var2 = (cw1) obj;
                ew1 ew1Var = cw1Var2.c;
                ArrayList arrayList = ew1Var.U.J6;
                dg2 dg2Var = cw1Var2.b;
                arrayList.remove(dg2Var);
                View view2 = ew1Var.U.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    ew1Var.U.E0.invalidate();
                }
                dg2Var.setAlpha(1.0f);
                dg2Var.getTransitionParams().y0 = false;
                return;
            case 13:
                a02 a02Var = (a02) obj;
                a02Var.setAlpha(1.0f);
                a02Var.setScaleX(1.0f);
                a02Var.setScaleY(1.0f);
                return;
            case 14:
                ((y02) obj).f.f0.setVisibility(8);
                return;
            case 15:
                ((e22) obj).j0 = 1.0f;
                return;
            case 16:
                ((y42) ((w32) obj).d).D0.setVisibility(8);
                return;
            case 17:
                ((z32) obj).d.E0.setVisibility(8);
                return;
            case 18:
                ((s52) obj).W.setVisibility(8);
                return;
            case 19:
                super.onAnimationEnd(animator);
                e72 e72Var = (e72) obj;
                e72Var.O.setVisibility(8);
                e72Var.o();
                e72Var.M = (byte) 0;
                s62 s62Var = e72Var.N;
                s62Var.setAlpha(1.0f);
                s62Var.setScaleX(1.0f);
                s62Var.setScaleY(1.0f);
                s62Var.setTranslationX(0.0f);
                s62Var.invalidate();
                return;
            case 20:
                e72 e72Var2 = ((d72) obj).b0;
                if (e72Var2.W.getTag() == null) {
                    e72Var2.W.setVisibility(4);
                }
                e72Var2.a0 = null;
                return;
            case 21:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((z82) obj).a;
                if (animator.equals(chatAttachAlertPhotoLayout.g0)) {
                    chatAttachAlertPhotoLayout.r0 = true;
                    chatAttachAlertPhotoLayout.g0 = null;
                    return;
                }
                return;
            case 22:
                s92 s92Var = (s92) obj;
                t92 t92Var = s92Var.T;
                t92Var.b0 = null;
                t92Var.c0 = false;
                s92Var.invalidate();
                return;
            case 23:
                q92 q92Var = (q92) obj;
                q92Var.b.R = true;
                q92Var.O.z.invalidate();
                return;
            case 24:
                ob2 ob2Var = (ob2) obj;
                if (ob2Var.f0 == animator) {
                    ob2Var.f0 = null;
                    ob2Var.d0 = false;
                    ob2.c0(ob2Var);
                    return;
                }
                return;
            case 25:
                ((tc2) obj).w.setVisibility(4);
                return;
            case 26:
                kh7 kh7Var = (kh7) obj;
                kh7Var.j = false;
                kh7Var.i = false;
                return;
            case 27:
                lh2 lh2Var = (lh2) obj;
                lh2Var.P = 0.0f;
                lh2Var.O = 1.0f;
                tt1 tt1Var = lh2Var.e0;
                if (tt1Var != null) {
                    tt1Var.invalidate();
                }
                lh2Var.X.invalidate();
                xq1 xq1Var = lh2Var.c0;
                if (xq1Var != null) {
                    xq1Var.run();
                    lh2Var.c0 = null;
                    return;
                }
                return;
            case 28:
                hi2 hi2Var = (hi2) obj;
                hi2Var.setVisibility(8);
                gi2 gi2Var = hi2Var.b;
                if (gi2Var != null) {
                    hi2Var.removeView(gi2Var);
                    hi2Var.b = null;
                }
                hi2Var.e = null;
                return;
            case 29:
                aj2 aj2Var = (aj2) obj;
                eac eacVar = aj2Var.J1;
                if (eacVar != null) {
                    if (eacVar.getParent() != null) {
                        ((ViewGroup) aj2Var.J1.getParent()).removeView(aj2Var.J1);
                    }
                    aj2Var.J1 = null;
                }
                aj2Var.L1 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 2:
                mb1 mb1Var = (mb1) this.b;
                for (int i = 0; i < mb1Var.b.getChildCount(); i++) {
                    int i2 = mb1Var.T;
                    int i3 = mb1Var.U;
                    int i4 = jb1.H;
                    ((jb1) mb1Var.b.getChildAt(i)).c(i2, i3);
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
