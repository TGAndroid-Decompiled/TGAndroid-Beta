package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.s;
public final class hz0 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public hz0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 20:
                ((r52) this.b).a.g0 = null;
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
                mz0 mz0Var = (mz0) obj;
                dz0 dz0Var = mz0Var.a;
                if (dz0Var != null) {
                    dz0Var.b = true;
                    dz0Var.invalidate();
                }
                if (mz0Var.b0) {
                    f = 1.0f;
                }
                mz0Var.c0 = f;
                mz0Var.invalidate();
                if (!mz0Var.b0) {
                    mz0Var.V.clear();
                    return;
                }
                return;
            case 1:
            default:
                super.onAnimationEnd(animator);
                return;
            case 2:
                ((nb1) obj).x = null;
                return;
            case 3:
                qc1 qc1Var = ((lc1) obj).k0;
                if (qc1Var.j0 == animator) {
                    qc1Var.j0 = null;
                    qc1Var.f.getEditText().setScrollY(qc1Var.f0);
                    return;
                }
                return;
            case 4:
                vg1 vg1Var = (vg1) ((x) obj).b;
                if (animator.equals(vg1Var.V)) {
                    vg1Var.V = null;
                    return;
                }
                return;
            case 5:
                vg1 vg1Var2 = (vg1) obj;
                if (animator.equals(vg1Var2.V)) {
                    vg1Var2.V = null;
                    return;
                }
                return;
            case 6:
                ((sh1) obj).L.setVisibility(8);
                return;
            case 7:
                ti1 ti1Var = (ti1) obj;
                ei1 ei1Var = ti1Var.q0;
                if (ei1Var != null) {
                    if (ei1Var.getParent() != null) {
                        ((ViewGroup) ti1Var.q0.getParent()).removeView(ti1Var.q0);
                    }
                    ti1Var.q0 = null;
                }
                ti1Var.s0 = null;
                super.onAnimationEnd(animator);
                return;
            case 8:
                zp1 zp1Var = (zp1) obj;
                if (zp1Var.a) {
                    zp1Var.d.setTranslationY(0.0f);
                }
                if (zp1Var.b) {
                    zp1Var.e.setTranslationY(0.0f);
                }
                if (zp1Var.f) {
                    zp1Var.h.setTranslationY(0.0f);
                }
                wf0 wf0Var = zp1Var.c;
                if (wf0Var != null) {
                    wf0Var.setTranslationY(0.0f);
                }
                zp1Var.n.a3[1] = null;
                return;
            case 9:
                xr1 xr1Var = (xr1) obj;
                xr1Var.setAnimatedTop(0);
                View view = xr1Var.y2;
                if (view != null && view.getVisibility() == 0) {
                    xr1Var.y2.setTranslationY(((1.0f - xr1Var.getTopViewEnterProgress()) * xr1Var.y2.getLayoutParams().height) + xr1Var.L2);
                }
                xr1Var.D9.V9 = null;
                return;
            case 10:
                lt1 lt1Var = (lt1) ((w5) obj).c;
                s sVar = lt1Var.c.U.u3;
                if (sVar != null) {
                    sVar.setIsMessageTransition(false);
                    lt1Var.c.U.u3.v();
                    lt1Var.c.U.u3.setVisibility(4);
                    return;
                }
                return;
            case 11:
                lt1 lt1Var2 = (lt1) obj;
                nt1 nt1Var = lt1Var2.c;
                ArrayList arrayList = nt1Var.U.K6;
                hc2 hc2Var = lt1Var2.b;
                arrayList.remove(hc2Var);
                View view2 = nt1Var.U.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    nt1Var.U.E0.invalidate();
                }
                hc2Var.setAlpha(1.0f);
                hc2Var.getTransitionParams().y0 = false;
                return;
            case 12:
                ax1 ax1Var = (ax1) obj;
                ax1Var.setAlpha(1.0f);
                ax1Var.setScaleX(1.0f);
                ax1Var.setScaleY(1.0f);
                return;
            case 13:
                ((yx1) obj).f.f0.setVisibility(8);
                return;
            case 14:
                ((bz1) obj).j0 = 1.0f;
                return;
            case 15:
                ((s12) ((t02) obj).d).D0.setVisibility(8);
                return;
            case 16:
                ((v02) obj).d.E0.setVisibility(8);
                return;
            case 17:
                ((m22) obj).W.setVisibility(8);
                return;
            case 18:
                super.onAnimationEnd(animator);
                y32 y32Var = (y32) obj;
                y32Var.O.setVisibility(8);
                y32Var.o();
                y32Var.M = (byte) 0;
                m32 m32Var = y32Var.N;
                m32Var.setAlpha(1.0f);
                m32Var.setScaleX(1.0f);
                m32Var.setScaleY(1.0f);
                m32Var.setTranslationX(0.0f);
                m32Var.invalidate();
                return;
            case 19:
                y32 y32Var2 = ((x32) obj).b0;
                if (y32Var2.W.getTag() == null) {
                    y32Var2.W.setVisibility(4);
                }
                y32Var2.a0 = null;
                return;
            case 20:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((r52) obj).a;
                if (animator.equals(chatAttachAlertPhotoLayout.g0)) {
                    chatAttachAlertPhotoLayout.r0 = true;
                    chatAttachAlertPhotoLayout.g0 = null;
                    return;
                }
                return;
            case 21:
                j62 j62Var = (j62) obj;
                k62 k62Var = j62Var.T;
                k62Var.b0 = null;
                k62Var.c0 = false;
                j62Var.invalidate();
                return;
            case 22:
                h62 h62Var = (h62) obj;
                h62Var.b.R = true;
                h62Var.O.z.invalidate();
                return;
            case 23:
                b82 b82Var = (b82) obj;
                if (b82Var.f0 == animator) {
                    b82Var.f0 = null;
                    b82Var.d0 = false;
                    b82.c0(b82Var);
                    return;
                }
                return;
            case 24:
                ((f92) obj).w.setVisibility(4);
                return;
            case 25:
                t77 t77Var = (t77) obj;
                t77Var.j = false;
                t77Var.i = false;
                return;
            case 26:
                md2 md2Var = (md2) obj;
                md2Var.P = 0.0f;
                md2Var.O = 1.0f;
                jr1 jr1Var = md2Var.e0;
                if (jr1Var != null) {
                    jr1Var.invalidate();
                }
                md2Var.X.invalidate();
                ro1 ro1Var = md2Var.c0;
                if (ro1Var != null) {
                    ro1Var.run();
                    md2Var.c0 = null;
                    return;
                }
                return;
            case 27:
                ie2 ie2Var = (ie2) obj;
                ie2Var.setVisibility(8);
                he2 he2Var = ie2Var.b;
                if (he2Var != null) {
                    ie2Var.removeView(he2Var);
                    ie2Var.b = null;
                }
                ie2Var.e = null;
                return;
            case 28:
                we2 we2Var = (we2) obj;
                qxe qxeVar = we2Var.J1;
                if (qxeVar != null) {
                    if (qxeVar.getParent() != null) {
                        ((ViewGroup) we2Var.J1.getParent()).removeView(we2Var.J1);
                    }
                    we2Var.J1 = null;
                }
                we2Var.L1 = null;
                super.onAnimationEnd(animator);
                return;
            case 29:
                qxe qxeVar2 = (qxe) obj;
                qxeVar2.c = null;
                qxeVar2.a.setShader(null);
                qxeVar2.n = null;
                qxeVar2.r = null;
                qxeVar2.setImageDrawable(null);
                pm.F2(qxeVar2);
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                q91 q91Var = (q91) this.b;
                for (int i = 0; i < q91Var.b.getChildCount(); i++) {
                    int i2 = q91Var.T;
                    int i3 = q91Var.U;
                    int i4 = n91.H;
                    ((n91) q91Var.b.getChildAt(i)).c(i2, i3);
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
