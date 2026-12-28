package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.s;
public final class sz0 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public sz0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 20:
                ((u62) this.b).a.g0 = null;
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
                xz0 xz0Var = (xz0) obj;
                oz0 oz0Var = xz0Var.a;
                if (oz0Var != null) {
                    oz0Var.b = true;
                    oz0Var.invalidate();
                }
                if (xz0Var.b0) {
                    f = 1.0f;
                }
                xz0Var.c0 = f;
                xz0Var.invalidate();
                if (!xz0Var.b0) {
                    xz0Var.V.clear();
                    return;
                }
                return;
            case 1:
            default:
                super.onAnimationEnd(animator);
                return;
            case 2:
                ((bc1) obj).x = null;
                return;
            case 3:
                ed1 ed1Var = ((zc1) obj).k0;
                if (ed1Var.j0 == animator) {
                    ed1Var.j0 = null;
                    ed1Var.f.getEditText().setScrollY(ed1Var.f0);
                    return;
                }
                return;
            case 4:
                jh1 jh1Var = (jh1) ((x) obj).b;
                if (animator.equals(jh1Var.V)) {
                    jh1Var.V = null;
                    return;
                }
                return;
            case 5:
                jh1 jh1Var2 = (jh1) obj;
                if (animator.equals(jh1Var2.V)) {
                    jh1Var2.V = null;
                    return;
                }
                return;
            case 6:
                ((gi1) obj).L.setVisibility(8);
                return;
            case 7:
                jj1 jj1Var = (jj1) obj;
                ti1 ti1Var = jj1Var.q0;
                if (ti1Var != null) {
                    if (ti1Var.getParent() != null) {
                        ((ViewGroup) jj1Var.q0.getParent()).removeView(jj1Var.q0);
                    }
                    jj1Var.q0 = null;
                }
                jj1Var.s0 = null;
                super.onAnimationEnd(animator);
                return;
            case 8:
                qq1 qq1Var = (qq1) obj;
                if (qq1Var.a) {
                    qq1Var.d.setTranslationY(0.0f);
                }
                if (qq1Var.b) {
                    qq1Var.e.setTranslationY(0.0f);
                }
                if (qq1Var.f) {
                    qq1Var.h.setTranslationY(0.0f);
                }
                cg0 cg0Var = qq1Var.c;
                if (cg0Var != null) {
                    cg0Var.setTranslationY(0.0f);
                }
                qq1Var.n.a3[1] = null;
                return;
            case 9:
                rs1 rs1Var = (rs1) obj;
                rs1Var.setAnimatedTop(0);
                View view = rs1Var.y2;
                if (view != null && view.getVisibility() == 0) {
                    rs1Var.y2.setTranslationY(((1.0f - rs1Var.getTopViewEnterProgress()) * rs1Var.y2.getLayoutParams().height) + rs1Var.L2);
                }
                rs1Var.D9.V9 = null;
                return;
            case 10:
                iu1 iu1Var = (iu1) ((u5) obj).c;
                s sVar = iu1Var.c.U.u3;
                if (sVar != null) {
                    sVar.setIsMessageTransition(false);
                    iu1Var.c.U.u3.v();
                    iu1Var.c.U.u3.setVisibility(4);
                    return;
                }
                return;
            case 11:
                iu1 iu1Var2 = (iu1) obj;
                ku1 ku1Var = iu1Var2.c;
                ArrayList arrayList = ku1Var.U.K6;
                od2 od2Var = iu1Var2.b;
                arrayList.remove(od2Var);
                View view2 = ku1Var.U.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    ku1Var.U.E0.invalidate();
                }
                od2Var.setAlpha(1.0f);
                od2Var.getTransitionParams().y0 = false;
                return;
            case 12:
                ay1 ay1Var = (ay1) obj;
                ay1Var.setAlpha(1.0f);
                ay1Var.setScaleX(1.0f);
                ay1Var.setScaleY(1.0f);
                return;
            case 13:
                ((yy1) obj).f.f0.setVisibility(8);
                return;
            case 14:
                ((e02) obj).j0 = 1.0f;
                return;
            case 15:
                ((v22) ((w12) obj).d).D0.setVisibility(8);
                return;
            case 16:
                ((y12) obj).d.E0.setVisibility(8);
                return;
            case 17:
                ((p32) obj).W.setVisibility(8);
                return;
            case 18:
                super.onAnimationEnd(animator);
                b52 b52Var = (b52) obj;
                b52Var.O.setVisibility(8);
                b52Var.o();
                b52Var.M = (byte) 0;
                p42 p42Var = b52Var.N;
                p42Var.setAlpha(1.0f);
                p42Var.setScaleX(1.0f);
                p42Var.setScaleY(1.0f);
                p42Var.setTranslationX(0.0f);
                p42Var.invalidate();
                return;
            case 19:
                b52 b52Var2 = ((a52) obj).b0;
                if (b52Var2.W.getTag() == null) {
                    b52Var2.W.setVisibility(4);
                }
                b52Var2.a0 = null;
                return;
            case 20:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((u62) obj).a;
                if (animator.equals(chatAttachAlertPhotoLayout.g0)) {
                    chatAttachAlertPhotoLayout.r0 = true;
                    chatAttachAlertPhotoLayout.g0 = null;
                    return;
                }
                return;
            case 21:
                n72 n72Var = (n72) obj;
                o72 o72Var = n72Var.T;
                o72Var.b0 = null;
                o72Var.c0 = false;
                n72Var.invalidate();
                return;
            case 22:
                l72 l72Var = (l72) obj;
                l72Var.b.R = true;
                l72Var.O.z.invalidate();
                return;
            case 23:
                h92 h92Var = (h92) obj;
                if (h92Var.f0 == animator) {
                    h92Var.f0 = null;
                    h92Var.d0 = false;
                    h92.d0(h92Var);
                    return;
                }
                return;
            case 24:
                ((la2) obj).w.setVisibility(4);
                return;
            case 25:
                qa7 qa7Var = (qa7) obj;
                qa7Var.j = false;
                qa7Var.i = false;
                return;
            case 26:
                ve2 ve2Var = (ve2) obj;
                ve2Var.P = 0.0f;
                ve2Var.O = 1.0f;
                cs1 cs1Var = ve2Var.e0;
                if (cs1Var != null) {
                    cs1Var.invalidate();
                }
                ve2Var.X.invalidate();
                ep1 ep1Var = ve2Var.c0;
                if (ep1Var != null) {
                    ep1Var.run();
                    ve2Var.c0 = null;
                    return;
                }
                return;
            case 27:
                rf2 rf2Var = (rf2) obj;
                rf2Var.setVisibility(8);
                qf2 qf2Var = rf2Var.b;
                if (qf2Var != null) {
                    rf2Var.removeView(qf2Var);
                    rf2Var.b = null;
                }
                rf2Var.e = null;
                return;
            case 28:
                hg2 hg2Var = (hg2) obj;
                vle vleVar = hg2Var.J1;
                if (vleVar != null) {
                    if (vleVar.getParent() != null) {
                        ((ViewGroup) hg2Var.J1.getParent()).removeView(hg2Var.J1);
                    }
                    hg2Var.J1 = null;
                }
                hg2Var.L1 = null;
                super.onAnimationEnd(animator);
                return;
            case 29:
                vle vleVar2 = (vle) obj;
                vleVar2.c = null;
                vleVar2.a.setShader(null);
                vleVar2.n = null;
                vleVar2.r = null;
                vleVar2.setImageDrawable(null);
                nm.F2(vleVar2);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                da1 da1Var = (da1) this.b;
                for (int i = 0; i < da1Var.b.getChildCount(); i++) {
                    int i2 = da1Var.T;
                    int i3 = da1Var.U;
                    int i4 = aa1.H;
                    ((aa1) da1Var.b.getChildAt(i)).c(i2, i3);
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
