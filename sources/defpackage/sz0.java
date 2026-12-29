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
                ((v62) this.b).a.g0 = null;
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
                ((cc1) obj).x = null;
                return;
            case 3:
                fd1 fd1Var = ((ad1) obj).k0;
                if (fd1Var.j0 == animator) {
                    fd1Var.j0 = null;
                    fd1Var.f.getEditText().setScrollY(fd1Var.f0);
                    return;
                }
                return;
            case 4:
                kh1 kh1Var = (kh1) ((x) obj).b;
                if (animator.equals(kh1Var.V)) {
                    kh1Var.V = null;
                    return;
                }
                return;
            case 5:
                kh1 kh1Var2 = (kh1) obj;
                if (animator.equals(kh1Var2.V)) {
                    kh1Var2.V = null;
                    return;
                }
                return;
            case 6:
                ((hi1) obj).L.setVisibility(8);
                return;
            case 7:
                kj1 kj1Var = (kj1) obj;
                ui1 ui1Var = kj1Var.q0;
                if (ui1Var != null) {
                    if (ui1Var.getParent() != null) {
                        ((ViewGroup) kj1Var.q0.getParent()).removeView(kj1Var.q0);
                    }
                    kj1Var.q0 = null;
                }
                kj1Var.s0 = null;
                super.onAnimationEnd(animator);
                return;
            case 8:
                sq1 sq1Var = (sq1) obj;
                if (sq1Var.a) {
                    sq1Var.d.setTranslationY(0.0f);
                }
                if (sq1Var.b) {
                    sq1Var.e.setTranslationY(0.0f);
                }
                if (sq1Var.f) {
                    sq1Var.h.setTranslationY(0.0f);
                }
                cg0 cg0Var = sq1Var.c;
                if (cg0Var != null) {
                    cg0Var.setTranslationY(0.0f);
                }
                sq1Var.n.a3[1] = null;
                return;
            case 9:
                ts1 ts1Var = (ts1) obj;
                ts1Var.setAnimatedTop(0);
                View view = ts1Var.y2;
                if (view != null && view.getVisibility() == 0) {
                    ts1Var.y2.setTranslationY(((1.0f - ts1Var.getTopViewEnterProgress()) * ts1Var.y2.getLayoutParams().height) + ts1Var.L2);
                }
                ts1Var.D9.V9 = null;
                return;
            case 10:
                ju1 ju1Var = (ju1) ((u5) obj).c;
                s sVar = ju1Var.c.U.u3;
                if (sVar != null) {
                    sVar.setIsMessageTransition(false);
                    ju1Var.c.U.u3.v();
                    ju1Var.c.U.u3.setVisibility(4);
                    return;
                }
                return;
            case 11:
                ju1 ju1Var2 = (ju1) obj;
                lu1 lu1Var = ju1Var2.c;
                ArrayList arrayList = lu1Var.U.K6;
                pd2 pd2Var = ju1Var2.b;
                arrayList.remove(pd2Var);
                View view2 = lu1Var.U.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    lu1Var.U.E0.invalidate();
                }
                pd2Var.setAlpha(1.0f);
                pd2Var.getTransitionParams().y0 = false;
                return;
            case 12:
                by1 by1Var = (by1) obj;
                by1Var.setAlpha(1.0f);
                by1Var.setScaleX(1.0f);
                by1Var.setScaleY(1.0f);
                return;
            case 13:
                ((zy1) obj).f.f0.setVisibility(8);
                return;
            case 14:
                ((f02) obj).j0 = 1.0f;
                return;
            case 15:
                ((w22) ((x12) obj).d).D0.setVisibility(8);
                return;
            case 16:
                ((z12) obj).d.E0.setVisibility(8);
                return;
            case 17:
                ((q32) obj).W.setVisibility(8);
                return;
            case 18:
                super.onAnimationEnd(animator);
                c52 c52Var = (c52) obj;
                c52Var.O.setVisibility(8);
                c52Var.o();
                c52Var.M = (byte) 0;
                q42 q42Var = c52Var.N;
                q42Var.setAlpha(1.0f);
                q42Var.setScaleX(1.0f);
                q42Var.setScaleY(1.0f);
                q42Var.setTranslationX(0.0f);
                q42Var.invalidate();
                return;
            case 19:
                c52 c52Var2 = ((b52) obj).b0;
                if (c52Var2.W.getTag() == null) {
                    c52Var2.W.setVisibility(4);
                }
                c52Var2.a0 = null;
                return;
            case 20:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((v62) obj).a;
                if (animator.equals(chatAttachAlertPhotoLayout.g0)) {
                    chatAttachAlertPhotoLayout.r0 = true;
                    chatAttachAlertPhotoLayout.g0 = null;
                    return;
                }
                return;
            case 21:
                o72 o72Var = (o72) obj;
                p72 p72Var = o72Var.T;
                p72Var.b0 = null;
                p72Var.c0 = false;
                o72Var.invalidate();
                return;
            case 22:
                m72 m72Var = (m72) obj;
                m72Var.b.R = true;
                m72Var.O.z.invalidate();
                return;
            case 23:
                i92 i92Var = (i92) obj;
                if (i92Var.f0 == animator) {
                    i92Var.f0 = null;
                    i92Var.d0 = false;
                    i92.d0(i92Var);
                    return;
                }
                return;
            case 24:
                ((ma2) obj).w.setVisibility(4);
                return;
            case 25:
                wb7 wb7Var = (wb7) obj;
                wb7Var.j = false;
                wb7Var.i = false;
                return;
            case 26:
                we2 we2Var = (we2) obj;
                we2Var.P = 0.0f;
                we2Var.O = 1.0f;
                es1 es1Var = we2Var.e0;
                if (es1Var != null) {
                    es1Var.invalidate();
                }
                we2Var.X.invalidate();
                jp1 jp1Var = we2Var.c0;
                if (jp1Var != null) {
                    jp1Var.run();
                    we2Var.c0 = null;
                    return;
                }
                return;
            case 27:
                sf2 sf2Var = (sf2) obj;
                sf2Var.setVisibility(8);
                rf2 rf2Var = sf2Var.b;
                if (rf2Var != null) {
                    sf2Var.removeView(rf2Var);
                    sf2Var.b = null;
                }
                sf2Var.e = null;
                return;
            case 28:
                ig2 ig2Var = (ig2) obj;
                uoe uoeVar = ig2Var.J1;
                if (uoeVar != null) {
                    if (uoeVar.getParent() != null) {
                        ((ViewGroup) ig2Var.J1.getParent()).removeView(ig2Var.J1);
                    }
                    ig2Var.J1 = null;
                }
                ig2Var.L1 = null;
                super.onAnimationEnd(animator);
                return;
            case 29:
                uoe uoeVar2 = (uoe) obj;
                uoeVar2.c = null;
                uoeVar2.a.setShader(null);
                uoeVar2.n = null;
                uoeVar2.r = null;
                uoeVar2.setImageDrawable(null);
                nm.F2(uoeVar2);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                ea1 ea1Var = (ea1) this.b;
                for (int i = 0; i < ea1Var.b.getChildCount(); i++) {
                    int i2 = ea1Var.T;
                    int i3 = ea1Var.U;
                    int i4 = ba1.H;
                    ((ba1) ea1Var.b.getChildAt(i)).c(i2, i3);
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
