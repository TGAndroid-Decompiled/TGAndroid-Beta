package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.s;
public final class fa1 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public fa1(g62 g62Var, nn9 nn9Var) {
        this.a = (byte) 29;
        this.b = g62Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 19:
                ((e82) this.b).a.g0 = null;
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((qc1) obj).x = null;
                return;
            case 2:
                ud1 ud1Var = ((od1) obj).k0;
                if (ud1Var.j0 == animator) {
                    ud1Var.j0 = null;
                    ud1Var.f.getEditText().setScrollY(ud1Var.f0);
                    return;
                }
                return;
            case 3:
                ci1 ci1Var = (ci1) ((x) obj).b;
                if (animator.equals(ci1Var.V)) {
                    ci1Var.V = null;
                    return;
                }
                return;
            case 4:
                ci1 ci1Var2 = (ci1) obj;
                if (animator.equals(ci1Var2.V)) {
                    ci1Var2.V = null;
                    return;
                }
                return;
            case 5:
                ((zi1) obj).L.setVisibility(8);
                return;
            case 6:
                ck1 ck1Var = (ck1) obj;
                mj1 mj1Var = ck1Var.q0;
                if (mj1Var != null) {
                    if (mj1Var.getParent() != null) {
                        ((ViewGroup) ck1Var.q0.getParent()).removeView(ck1Var.q0);
                    }
                    ck1Var.q0 = null;
                }
                ck1Var.s0 = null;
                super.onAnimationEnd(animator);
                return;
            case 7:
                ir1 ir1Var = (ir1) obj;
                if (ir1Var.a) {
                    ir1Var.d.setTranslationY(0.0f);
                }
                if (ir1Var.b) {
                    ir1Var.e.setTranslationY(0.0f);
                }
                if (ir1Var.f) {
                    ir1Var.h.setTranslationY(0.0f);
                }
                xf0 xf0Var = ir1Var.c;
                if (xf0Var != null) {
                    xf0Var.setTranslationY(0.0f);
                }
                ir1Var.n.Z2[1] = null;
                return;
            case 8:
                ot1 ot1Var = (ot1) obj;
                ot1Var.setAnimatedTop(0);
                View view = ot1Var.y2;
                if (view != null && view.getVisibility() == 0) {
                    ot1Var.y2.setTranslationY(((1.0f - ot1Var.getTopViewEnterProgress()) * ot1Var.y2.getLayoutParams().height) + ot1Var.L2);
                }
                ot1Var.u9.S9 = null;
                return;
            case 9:
                gv1 gv1Var = (gv1) ((v5) obj).c;
                s sVar = gv1Var.c.U.t3;
                if (sVar != null) {
                    sVar.setIsMessageTransition(false);
                    gv1Var.c.U.t3.v();
                    gv1Var.c.U.t3.setVisibility(4);
                    return;
                }
                return;
            case 10:
                gv1 gv1Var2 = (gv1) obj;
                iv1 iv1Var = gv1Var2.c;
                ArrayList arrayList = iv1Var.U.I6;
                bf2 bf2Var = gv1Var2.b;
                arrayList.remove(bf2Var);
                View view2 = iv1Var.U.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    iv1Var.U.D0.invalidate();
                }
                bf2Var.setAlpha(1.0f);
                bf2Var.getTransitionParams().y0 = false;
                return;
            case 11:
                ez1 ez1Var = (ez1) obj;
                ez1Var.setAlpha(1.0f);
                ez1Var.setScaleX(1.0f);
                ez1Var.setScaleY(1.0f);
                return;
            case 12:
                ((c02) obj).f.f0.setVisibility(8);
                return;
            case 13:
                ((j12) obj).j0 = 1.0f;
                return;
            case 14:
                ((d42) ((b32) obj).d).D0.setVisibility(8);
                return;
            case 15:
                ((e32) obj).d.E0.setVisibility(8);
                return;
            case 16:
                ((x42) obj).W.setVisibility(8);
                return;
            case 17:
                super.onAnimationEnd(animator);
                j62 j62Var = (j62) obj;
                j62Var.O.setVisibility(8);
                j62Var.o();
                j62Var.M = (byte) 0;
                x52 x52Var = j62Var.N;
                x52Var.setAlpha(1.0f);
                x52Var.setScaleX(1.0f);
                x52Var.setScaleY(1.0f);
                x52Var.setTranslationX(0.0f);
                x52Var.invalidate();
                return;
            case 18:
                j62 j62Var2 = ((i62) obj).b0;
                if (j62Var2.W.getTag() == null) {
                    j62Var2.W.setVisibility(4);
                }
                j62Var2.a0 = null;
                return;
            case 19:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((e82) obj).a;
                if (animator.equals(chatAttachAlertPhotoLayout.g0)) {
                    chatAttachAlertPhotoLayout.r0 = true;
                    chatAttachAlertPhotoLayout.g0 = null;
                    return;
                }
                return;
            case 20:
                x82 x82Var = (x82) obj;
                y82 y82Var = x82Var.T;
                y82Var.b0 = null;
                y82Var.c0 = false;
                x82Var.invalidate();
                return;
            case 21:
                v82 v82Var = (v82) obj;
                v82Var.b.R = true;
                v82Var.O.z.invalidate();
                return;
            case 22:
                ta2 ta2Var = (ta2) obj;
                if (ta2Var.f0 == animator) {
                    ta2Var.f0 = null;
                    ta2Var.d0 = false;
                    ta2.c0(ta2Var);
                    return;
                }
                return;
            case 23:
                ((ub2) obj).w.setVisibility(4);
                return;
            case 24:
                og7 og7Var = (og7) obj;
                og7Var.j = false;
                og7Var.i = false;
                return;
            case 25:
                jg2 jg2Var = (jg2) obj;
                jg2Var.P = 0.0f;
                jg2Var.O = 1.0f;
                xs1 xs1Var = jg2Var.e0;
                if (xs1Var != null) {
                    xs1Var.invalidate();
                }
                jg2Var.X.invalidate();
                fq1 fq1Var = jg2Var.c0;
                if (fq1Var != null) {
                    fq1Var.run();
                    jg2Var.c0 = null;
                    return;
                }
                return;
            case 26:
                gh2 gh2Var = (gh2) obj;
                gh2Var.setVisibility(8);
                fh2 fh2Var = gh2Var.b;
                if (fh2Var != null) {
                    gh2Var.removeView(fh2Var);
                    gh2Var.b = null;
                }
                gh2Var.e = null;
                return;
            case 27:
                yh2 yh2Var = (yh2) obj;
                l9c l9cVar = yh2Var.J1;
                if (l9cVar != null) {
                    if (l9cVar.getParent() != null) {
                        ((ViewGroup) yh2Var.J1.getParent()).removeView(yh2Var.J1);
                    }
                    yh2Var.J1 = null;
                }
                yh2Var.L1 = null;
                super.onAnimationEnd(animator);
                return;
            case 28:
                l9c l9cVar2 = (l9c) obj;
                l9cVar2.c = null;
                l9cVar2.a.setShader(null);
                l9cVar2.n = null;
                l9cVar2.r = null;
                l9cVar2.setImageDrawable(null);
                cm.E2(l9cVar2);
                return;
            case 29:
                g62 g62Var = (g62) obj;
                js4 js4Var = g62Var.b;
                js4Var.setAlpha(1.0f);
                nn9.w0(js4Var);
                ((mj2) g62Var.d).c.removeView(js4Var);
                return;
            default:
                super.onAnimationEnd(animator);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                pa1 pa1Var = (pa1) this.b;
                for (int i = 0; i < pa1Var.b.getChildCount(); i++) {
                    int i2 = pa1Var.T;
                    int i3 = pa1Var.U;
                    int i4 = ma1.H;
                    ((ma1) pa1Var.b.getChildAt(i)).c(i2, i3);
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public fa1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
