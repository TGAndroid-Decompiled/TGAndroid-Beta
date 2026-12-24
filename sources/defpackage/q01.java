package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.s;
public final class q01 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public q01(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 21:
                ((b92) this.b).a.g0 = null;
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
                v01 v01Var = (v01) obj;
                if (v01Var.J == animator) {
                    v01Var.K = v01Var.L;
                    Iterator it = v01Var.M.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    return;
                }
                return;
            case 1:
                d11 d11Var = (d11) obj;
                v01 v01Var2 = d11Var.a;
                if (v01Var2 != null) {
                    v01Var2.b = true;
                    v01Var2.invalidate();
                }
                if (d11Var.b0) {
                    f = 1.0f;
                }
                d11Var.c0 = f;
                d11Var.invalidate();
                if (!d11Var.b0) {
                    d11Var.V.clear();
                    return;
                }
                return;
            case 2:
            default:
                super.onAnimationEnd(animator);
                return;
            case 3:
                ((pd1) obj).x = null;
                return;
            case 4:
                te1 te1Var = ((ne1) obj).k0;
                if (te1Var.j0 == animator) {
                    te1Var.j0 = null;
                    te1Var.f.getEditText().setScrollY(te1Var.f0);
                    return;
                }
                return;
            case 5:
                aj1 aj1Var = (aj1) ((x) obj).b;
                if (animator.equals(aj1Var.V)) {
                    aj1Var.V = null;
                    return;
                }
                return;
            case 6:
                aj1 aj1Var2 = (aj1) obj;
                if (animator.equals(aj1Var2.V)) {
                    aj1Var2.V = null;
                    return;
                }
                return;
            case 7:
                ((xj1) obj).L.setVisibility(8);
                return;
            case 8:
                al1 al1Var = (al1) obj;
                kk1 kk1Var = al1Var.q0;
                if (kk1Var != null) {
                    if (kk1Var.getParent() != null) {
                        ((ViewGroup) al1Var.q0.getParent()).removeView(al1Var.q0);
                    }
                    al1Var.q0 = null;
                }
                al1Var.s0 = null;
                super.onAnimationEnd(animator);
                return;
            case 9:
                hs1 hs1Var = (hs1) obj;
                if (hs1Var.a) {
                    hs1Var.d.setTranslationY(0.0f);
                }
                if (hs1Var.b) {
                    hs1Var.e.setTranslationY(0.0f);
                }
                if (hs1Var.f) {
                    hs1Var.h.setTranslationY(0.0f);
                }
                yg0 yg0Var = hs1Var.c;
                if (yg0Var != null) {
                    yg0Var.setTranslationY(0.0f);
                }
                hs1Var.n.a3[1] = null;
                return;
            case 10:
                lu1 lu1Var = (lu1) obj;
                lu1Var.setAnimatedTop(0);
                View view = lu1Var.y2;
                if (view != null && view.getVisibility() == 0) {
                    lu1Var.y2.setTranslationY(((1.0f - lu1Var.getTopViewEnterProgress()) * lu1Var.y2.getLayoutParams().height) + lu1Var.L2);
                }
                lu1Var.D9.U9 = null;
                return;
            case 11:
                ew1 ew1Var = (ew1) ((v5) obj).c;
                s sVar = ew1Var.c.U.u3;
                if (sVar != null) {
                    sVar.setIsMessageTransition(false);
                    ew1Var.c.U.u3.v();
                    ew1Var.c.U.u3.setVisibility(4);
                    return;
                }
                return;
            case 12:
                ew1 ew1Var2 = (ew1) obj;
                gw1 gw1Var = ew1Var2.c;
                ArrayList arrayList = gw1Var.U.J6;
                eg2 eg2Var = ew1Var2.b;
                arrayList.remove(eg2Var);
                View view2 = gw1Var.U.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    gw1Var.U.E0.invalidate();
                }
                eg2Var.setAlpha(1.0f);
                eg2Var.getTransitionParams().y0 = false;
                return;
            case 13:
                c02 c02Var = (c02) obj;
                c02Var.setAlpha(1.0f);
                c02Var.setScaleX(1.0f);
                c02Var.setScaleY(1.0f);
                return;
            case 14:
                ((a12) obj).f.f0.setVisibility(8);
                return;
            case 15:
                ((g22) obj).j0 = 1.0f;
                return;
            case 16:
                ((a52) ((y32) obj).d).D0.setVisibility(8);
                return;
            case 17:
                ((b42) obj).d.E0.setVisibility(8);
                return;
            case 18:
                ((u52) obj).W.setVisibility(8);
                return;
            case 19:
                super.onAnimationEnd(animator);
                g72 g72Var = (g72) obj;
                g72Var.O.setVisibility(8);
                g72Var.o();
                g72Var.M = (byte) 0;
                u62 u62Var = g72Var.N;
                u62Var.setAlpha(1.0f);
                u62Var.setScaleX(1.0f);
                u62Var.setScaleY(1.0f);
                u62Var.setTranslationX(0.0f);
                u62Var.invalidate();
                return;
            case 20:
                g72 g72Var2 = ((f72) obj).b0;
                if (g72Var2.W.getTag() == null) {
                    g72Var2.W.setVisibility(4);
                }
                g72Var2.a0 = null;
                return;
            case 21:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((b92) obj).a;
                if (animator.equals(chatAttachAlertPhotoLayout.g0)) {
                    chatAttachAlertPhotoLayout.r0 = true;
                    chatAttachAlertPhotoLayout.g0 = null;
                    return;
                }
                return;
            case 22:
                u92 u92Var = (u92) obj;
                v92 v92Var = u92Var.T;
                v92Var.b0 = null;
                v92Var.c0 = false;
                u92Var.invalidate();
                return;
            case 23:
                s92 s92Var = (s92) obj;
                s92Var.b.R = true;
                s92Var.O.z.invalidate();
                return;
            case 24:
                qb2 qb2Var = (qb2) obj;
                if (qb2Var.f0 == animator) {
                    qb2Var.f0 = null;
                    qb2Var.d0 = false;
                    qb2.c0(qb2Var);
                    return;
                }
                return;
            case 25:
                ((vc2) obj).w.setVisibility(4);
                return;
            case 26:
                zh7 zh7Var = (zh7) obj;
                zh7Var.j = false;
                zh7Var.i = false;
                return;
            case 27:
                nh2 nh2Var = (nh2) obj;
                nh2Var.P = 0.0f;
                nh2Var.O = 1.0f;
                vt1 vt1Var = nh2Var.e0;
                if (vt1Var != null) {
                    vt1Var.invalidate();
                }
                nh2Var.X.invalidate();
                zq1 zq1Var = nh2Var.c0;
                if (zq1Var != null) {
                    zq1Var.run();
                    nh2Var.c0 = null;
                    return;
                }
                return;
            case 28:
                ji2 ji2Var = (ji2) obj;
                ji2Var.setVisibility(8);
                ii2 ii2Var = ji2Var.b;
                if (ii2Var != null) {
                    ji2Var.removeView(ii2Var);
                    ji2Var.b = null;
                }
                ji2Var.e = null;
                return;
            case 29:
                cj2 cj2Var = (cj2) obj;
                nbc nbcVar = cj2Var.J1;
                if (nbcVar != null) {
                    if (nbcVar.getParent() != null) {
                        ((ViewGroup) cj2Var.J1.getParent()).removeView(cj2Var.J1);
                    }
                    cj2Var.J1 = null;
                }
                cj2Var.L1 = null;
                super.onAnimationEnd(animator);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 2:
                ob1 ob1Var = (ob1) this.b;
                for (int i = 0; i < ob1Var.b.getChildCount(); i++) {
                    int i2 = ob1Var.T;
                    int i3 = ob1Var.U;
                    int i4 = lb1.H;
                    ((lb1) ob1Var.b.getChildAt(i)).c(i2, i3);
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
