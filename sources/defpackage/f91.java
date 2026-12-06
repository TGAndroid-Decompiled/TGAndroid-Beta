package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.Components.r;
public final class f91 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public f91(e52 e52Var, pe9 pe9Var) {
        this.a = (byte) 28;
        this.b = e52Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 18:
                ((b72) this.b).a.d0 = null;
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
                ((rb1) obj).x = null;
                return;
            case 2:
                vc1 vc1Var = ((pc1) obj).h0;
                if (vc1Var.g0 == animator) {
                    vc1Var.g0 = null;
                    vc1Var.f.getEditText().setScrollY(vc1Var.c0);
                    return;
                }
                return;
            case 3:
                dh1 dh1Var = (dh1) ((y) obj).b;
                if (animator.equals(dh1Var.S)) {
                    dh1Var.S = null;
                    return;
                }
                return;
            case 4:
                dh1 dh1Var2 = (dh1) obj;
                if (animator.equals(dh1Var2.S)) {
                    dh1Var2.S = null;
                    return;
                }
                return;
            case 5:
                ((ai1) obj).I.setVisibility(8);
                return;
            case 6:
                dj1 dj1Var = (dj1) obj;
                ni1 ni1Var = dj1Var.n0;
                if (ni1Var != null) {
                    if (ni1Var.getParent() != null) {
                        ((ViewGroup) dj1Var.n0.getParent()).removeView(dj1Var.n0);
                    }
                    dj1Var.n0 = null;
                }
                dj1Var.p0 = null;
                super.onAnimationEnd(animator);
                return;
            case 7:
                kq1 kq1Var = (kq1) obj;
                if (kq1Var.a) {
                    kq1Var.d.setTranslationY(0.0f);
                }
                if (kq1Var.b) {
                    kq1Var.e.setTranslationY(0.0f);
                }
                if (kq1Var.f) {
                    kq1Var.h.setTranslationY(0.0f);
                }
                gf0 gf0Var = kq1Var.c;
                if (gf0Var != null) {
                    gf0Var.setTranslationY(0.0f);
                }
                kq1Var.n.W2[1] = null;
                return;
            case 8:
                ts1 ts1Var = (ts1) obj;
                ts1Var.setAnimatedTop(0);
                View view = ts1Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    ts1Var.v2.setTranslationY(((1.0f - ts1Var.getTopViewEnterProgress()) * ts1Var.v2.getLayoutParams().height) + ts1Var.I2);
                }
                ts1Var.a8.O9 = null;
                return;
            case 9:
                nu1 nu1Var = (nu1) ((v5) obj).c;
                r rVar = nu1Var.c.R.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(false);
                    nu1Var.c.R.q3.m();
                    nu1Var.c.R.q3.setVisibility(4);
                    return;
                }
                return;
            case 10:
                nu1 nu1Var2 = (nu1) obj;
                pu1 pu1Var = nu1Var2.c;
                ArrayList arrayList = pu1Var.R.F6;
                qd2 qd2Var = nu1Var2.b;
                arrayList.remove(qd2Var);
                View view2 = pu1Var.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    pu1Var.R.A0.invalidate();
                }
                qd2Var.setAlpha(1.0f);
                qd2Var.getTransitionParams().y0 = false;
                return;
            case 11:
                ((ez1) obj).f.c0.setVisibility(8);
                return;
            case 12:
                ((h02) obj).g0 = 1.0f;
                return;
            case 13:
                ((b32) ((z12) obj).d).A0.setVisibility(8);
                return;
            case 14:
                ((c22) obj).d.B0.setVisibility(8);
                return;
            case 15:
                ((w32) obj).T.setVisibility(8);
                return;
            case 16:
                super.onAnimationEnd(animator);
                h52 h52Var = (h52) obj;
                h52Var.L.setVisibility(8);
                h52Var.d.e.g();
                h52Var.J = (byte) 0;
                v42 v42Var = h52Var.K;
                v42Var.setAlpha(1.0f);
                v42Var.setScaleX(1.0f);
                v42Var.setScaleY(1.0f);
                v42Var.setTranslationX(0.0f);
                v42Var.invalidate();
                return;
            case 17:
                h52 h52Var2 = ((g52) obj).Y;
                if (h52Var2.T.getTag() == null) {
                    h52Var2.T.setVisibility(4);
                }
                h52Var2.U = null;
                return;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((b72) obj).a;
                if (animator.equals(chatAttachAlertPhotoLayout.d0)) {
                    chatAttachAlertPhotoLayout.o0 = true;
                    chatAttachAlertPhotoLayout.d0 = null;
                    return;
                }
                return;
            case 19:
                t72 t72Var = (t72) obj;
                u72 u72Var = t72Var.Q;
                u72Var.V = null;
                u72Var.W = false;
                t72Var.invalidate();
                return;
            case 20:
                r72 r72Var = (r72) obj;
                r72Var.b.R = true;
                r72Var.O.z.invalidate();
                return;
            case 21:
                o92 o92Var = (o92) obj;
                if (o92Var.c0 == animator) {
                    o92Var.c0 = null;
                    o92Var.a0 = false;
                    o92.c0(o92Var);
                    return;
                }
                return;
            case 22:
                ((ma2) obj).w.setVisibility(4);
                return;
            case 23:
                e97 e97Var = (e97) obj;
                e97Var.j = false;
                e97Var.i = false;
                return;
            case 24:
                ve2 ve2Var = (ve2) obj;
                ve2Var.M = 0.0f;
                ve2Var.L = 1.0f;
                cs1 cs1Var = ve2Var.b0;
                if (cs1Var != null) {
                    cs1Var.invalidate();
                }
                ve2Var.U.invalidate();
                hp1 hp1Var = ve2Var.Z;
                if (hp1Var != null) {
                    hp1Var.run();
                    ve2Var.Z = null;
                    return;
                }
                return;
            case 25:
                rf2 rf2Var = (rf2) obj;
                rf2Var.setVisibility(8);
                qf2 qf2Var = rf2Var.b;
                if (qf2Var != null) {
                    rf2Var.removeView(qf2Var);
                    rf2Var.b = null;
                }
                rf2Var.e = null;
                return;
            case 26:
                jg2 jg2Var = (jg2) obj;
                nyb nybVar = jg2Var.G1;
                if (nybVar != null) {
                    if (nybVar.getParent() != null) {
                        ((ViewGroup) jg2Var.G1.getParent()).removeView(jg2Var.G1);
                    }
                    jg2Var.G1 = null;
                }
                jg2Var.I1 = null;
                super.onAnimationEnd(animator);
                return;
            case 27:
                nyb nybVar2 = (nyb) obj;
                nybVar2.c = null;
                nybVar2.a.setShader(null);
                nybVar2.n = null;
                nybVar2.r = null;
                nybVar2.setImageDrawable(null);
                ul.D2(nybVar2);
                return;
            case 28:
                e52 e52Var = (e52) obj;
                wn4 wn4Var = e52Var.b;
                wn4Var.setAlpha(1.0f);
                pe9.w0(wn4Var);
                ((wh2) e52Var.d).c.removeView(wn4Var);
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
                p91 p91Var = (p91) this.b;
                for (int i = 0; i < p91Var.b.getChildCount(); i++) {
                    int i2 = p91Var.Q;
                    int i3 = p91Var.R;
                    int i4 = m91.E;
                    ((m91) p91Var.b.getChildAt(i)).c(i2, i3);
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public f91(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
