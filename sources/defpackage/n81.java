package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.Components.r;
public final class n81 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public n81(m42 m42Var, gc9 gc9Var) {
        this.a = (byte) 28;
        this.b = m42Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 18:
                ((j62) this.b).a.d0 = null;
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
                ((za1) obj).x = null;
                return;
            case 2:
                dc1 dc1Var = ((xb1) obj).h0;
                if (dc1Var.g0 == animator) {
                    dc1Var.g0 = null;
                    dc1Var.f.getEditText().setScrollY(dc1Var.c0);
                    return;
                }
                return;
            case 3:
                kg1 kg1Var = (kg1) ((y) obj).b;
                if (animator.equals(kg1Var.S)) {
                    kg1Var.S = null;
                    return;
                }
                return;
            case 4:
                kg1 kg1Var2 = (kg1) obj;
                if (animator.equals(kg1Var2.S)) {
                    kg1Var2.S = null;
                    return;
                }
                return;
            case 5:
                ((hh1) obj).I.setVisibility(8);
                return;
            case 6:
                ki1 ki1Var = (ki1) obj;
                uh1 uh1Var = ki1Var.n0;
                if (uh1Var != null) {
                    if (uh1Var.getParent() != null) {
                        ((ViewGroup) ki1Var.n0.getParent()).removeView(ki1Var.n0);
                    }
                    ki1Var.n0 = null;
                }
                ki1Var.p0 = null;
                super.onAnimationEnd(animator);
                return;
            case 7:
                rp1 rp1Var = (rp1) obj;
                if (rp1Var.a) {
                    rp1Var.d.setTranslationY(0.0f);
                }
                if (rp1Var.b) {
                    rp1Var.e.setTranslationY(0.0f);
                }
                if (rp1Var.f) {
                    rp1Var.h.setTranslationY(0.0f);
                }
                ne0 ne0Var = rp1Var.c;
                if (ne0Var != null) {
                    ne0Var.setTranslationY(0.0f);
                }
                rp1Var.n.W2[1] = null;
                return;
            case 8:
                as1 as1Var = (as1) obj;
                as1Var.setAnimatedTop(0);
                View view = as1Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    as1Var.v2.setTranslationY(((1.0f - as1Var.getTopViewEnterProgress()) * as1Var.v2.getLayoutParams().height) + as1Var.I2);
                }
                as1Var.b8.O9 = null;
                return;
            case 9:
                vt1 vt1Var = (vt1) ((v5) obj).c;
                r rVar = vt1Var.c.R.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(false);
                    vt1Var.c.R.q3.m();
                    vt1Var.c.R.q3.setVisibility(4);
                    return;
                }
                return;
            case 10:
                vt1 vt1Var2 = (vt1) obj;
                xt1 xt1Var = vt1Var2.c;
                ArrayList arrayList = xt1Var.R.F6;
                yc2 yc2Var = vt1Var2.b;
                arrayList.remove(yc2Var);
                View view2 = xt1Var.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    xt1Var.R.A0.invalidate();
                }
                yc2Var.setAlpha(1.0f);
                yc2Var.getTransitionParams().y0 = false;
                return;
            case 11:
                ((my1) obj).f.c0.setVisibility(8);
                return;
            case 12:
                ((pz1) obj).g0 = 1.0f;
                return;
            case 13:
                ((j22) ((h12) obj).d).A0.setVisibility(8);
                return;
            case 14:
                ((k12) obj).d.B0.setVisibility(8);
                return;
            case 15:
                ((e32) obj).T.setVisibility(8);
                return;
            case 16:
                super.onAnimationEnd(animator);
                p42 p42Var = (p42) obj;
                p42Var.L.setVisibility(8);
                p42Var.d.e.g();
                p42Var.J = (byte) 0;
                d42 d42Var = p42Var.K;
                d42Var.setAlpha(1.0f);
                d42Var.setScaleX(1.0f);
                d42Var.setScaleY(1.0f);
                d42Var.setTranslationX(0.0f);
                d42Var.invalidate();
                return;
            case 17:
                p42 p42Var2 = ((o42) obj).Y;
                if (p42Var2.T.getTag() == null) {
                    p42Var2.T.setVisibility(4);
                }
                p42Var2.U = null;
                return;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((j62) obj).a;
                if (animator.equals(chatAttachAlertPhotoLayout.d0)) {
                    chatAttachAlertPhotoLayout.o0 = true;
                    chatAttachAlertPhotoLayout.d0 = null;
                    return;
                }
                return;
            case 19:
                b72 b72Var = (b72) obj;
                c72 c72Var = b72Var.Q;
                c72Var.V = null;
                c72Var.W = false;
                b72Var.invalidate();
                return;
            case 20:
                z62 z62Var = (z62) obj;
                z62Var.b.R = true;
                z62Var.O.z.invalidate();
                return;
            case 21:
                w82 w82Var = (w82) obj;
                if (w82Var.c0 == animator) {
                    w82Var.c0 = null;
                    w82Var.a0 = false;
                    w82.c0(w82Var);
                    return;
                }
                return;
            case 22:
                ((u92) obj).w.setVisibility(4);
                return;
            case 23:
                t77 t77Var = (t77) obj;
                t77Var.j = false;
                t77Var.i = false;
                return;
            case 24:
                de2 de2Var = (de2) obj;
                de2Var.M = 0.0f;
                de2Var.L = 1.0f;
                jr1 jr1Var = de2Var.b0;
                if (jr1Var != null) {
                    jr1Var.invalidate();
                }
                de2Var.U.invalidate();
                no1 no1Var = de2Var.Z;
                if (no1Var != null) {
                    no1Var.run();
                    de2Var.Z = null;
                    return;
                }
                return;
            case 25:
                ze2 ze2Var = (ze2) obj;
                ze2Var.setVisibility(8);
                ye2 ye2Var = ze2Var.b;
                if (ye2Var != null) {
                    ze2Var.removeView(ye2Var);
                    ze2Var.b = null;
                }
                ze2Var.e = null;
                return;
            case 26:
                rf2 rf2Var = (rf2) obj;
                tvb tvbVar = rf2Var.G1;
                if (tvbVar != null) {
                    if (tvbVar.getParent() != null) {
                        ((ViewGroup) rf2Var.G1.getParent()).removeView(rf2Var.G1);
                    }
                    rf2Var.G1 = null;
                }
                rf2Var.I1 = null;
                super.onAnimationEnd(animator);
                return;
            case 27:
                tvb tvbVar2 = (tvb) obj;
                tvbVar2.c = null;
                tvbVar2.a.setShader(null);
                tvbVar2.n = null;
                tvbVar2.r = null;
                tvbVar2.setImageDrawable(null);
                gl.C2(tvbVar2);
                return;
            case 28:
                m42 m42Var = (m42) obj;
                rm4 rm4Var = m42Var.b;
                rm4Var.setAlpha(1.0f);
                gc9.w0(rm4Var);
                ((eh2) m42Var.d).c.removeView(rm4Var);
                return;
            case 29:
                CheckBox checkBox = (CheckBox) obj;
                if (animator.equals(checkBox.s)) {
                    checkBox.s = null;
                }
                if (!checkBox.y) {
                    checkBox.H = null;
                    return;
                }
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
                x81 x81Var = (x81) this.b;
                for (int i = 0; i < x81Var.b.getChildCount(); i++) {
                    int i2 = x81Var.Q;
                    int i3 = x81Var.R;
                    int i4 = u81.E;
                    ((u81) x81Var.b.getChildAt(i)).c(i2, i3);
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public n81(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
