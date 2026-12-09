package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.Components.r;
public final class l91 extends AnimatorListenerAdapter {
    public final byte a;
    public final Object b;

    public l91(i52 i52Var, tf9 tf9Var) {
        this.a = (byte) 28;
        this.b = i52Var;
    }

    @Override
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 18:
                ((f72) this.b).a.d0 = null;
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
                ((wb1) obj).x = null;
                return;
            case 2:
                ad1 ad1Var = ((uc1) obj).h0;
                if (ad1Var.g0 == animator) {
                    ad1Var.g0 = null;
                    ad1Var.f.getEditText().setScrollY(ad1Var.c0);
                    return;
                }
                return;
            case 3:
                hh1 hh1Var = (hh1) ((y) obj).b;
                if (animator.equals(hh1Var.S)) {
                    hh1Var.S = null;
                    return;
                }
                return;
            case 4:
                hh1 hh1Var2 = (hh1) obj;
                if (animator.equals(hh1Var2.S)) {
                    hh1Var2.S = null;
                    return;
                }
                return;
            case 5:
                ((ei1) obj).I.setVisibility(8);
                return;
            case 6:
                hj1 hj1Var = (hj1) obj;
                ri1 ri1Var = hj1Var.n0;
                if (ri1Var != null) {
                    if (ri1Var.getParent() != null) {
                        ((ViewGroup) hj1Var.n0.getParent()).removeView(hj1Var.n0);
                    }
                    hj1Var.n0 = null;
                }
                hj1Var.p0 = null;
                super.onAnimationEnd(animator);
                return;
            case 7:
                pq1 pq1Var = (pq1) obj;
                if (pq1Var.a) {
                    pq1Var.d.setTranslationY(0.0f);
                }
                if (pq1Var.b) {
                    pq1Var.e.setTranslationY(0.0f);
                }
                if (pq1Var.f) {
                    pq1Var.h.setTranslationY(0.0f);
                }
                lf0 lf0Var = pq1Var.c;
                if (lf0Var != null) {
                    lf0Var.setTranslationY(0.0f);
                }
                pq1Var.n.W2[1] = null;
                return;
            case 8:
                ys1 ys1Var = (ys1) obj;
                ys1Var.setAnimatedTop(0);
                View view = ys1Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    ys1Var.v2.setTranslationY(((1.0f - ys1Var.getTopViewEnterProgress()) * ys1Var.v2.getLayoutParams().height) + ys1Var.I2);
                }
                ys1Var.a8.O9 = null;
                return;
            case 9:
                ru1 ru1Var = (ru1) ((v5) obj).c;
                r rVar = ru1Var.c.R.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(false);
                    ru1Var.c.R.q3.m();
                    ru1Var.c.R.q3.setVisibility(4);
                    return;
                }
                return;
            case 10:
                ru1 ru1Var2 = (ru1) obj;
                tu1 tu1Var = ru1Var2.c;
                ArrayList arrayList = tu1Var.R.F6;
                vd2 vd2Var = ru1Var2.b;
                arrayList.remove(vd2Var);
                View view2 = tu1Var.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    tu1Var.R.A0.invalidate();
                }
                vd2Var.setAlpha(1.0f);
                vd2Var.getTransitionParams().y0 = false;
                return;
            case 11:
                ((iz1) obj).f.c0.setVisibility(8);
                return;
            case 12:
                ((l02) obj).g0 = 1.0f;
                return;
            case 13:
                ((f32) ((d22) obj).d).A0.setVisibility(8);
                return;
            case 14:
                ((g22) obj).d.B0.setVisibility(8);
                return;
            case 15:
                ((a42) obj).T.setVisibility(8);
                return;
            case 16:
                super.onAnimationEnd(animator);
                l52 l52Var = (l52) obj;
                l52Var.L.setVisibility(8);
                l52Var.d.e.g();
                l52Var.J = (byte) 0;
                z42 z42Var = l52Var.K;
                z42Var.setAlpha(1.0f);
                z42Var.setScaleX(1.0f);
                z42Var.setScaleY(1.0f);
                z42Var.setTranslationX(0.0f);
                z42Var.invalidate();
                return;
            case 17:
                l52 l52Var2 = ((k52) obj).Y;
                if (l52Var2.T.getTag() == null) {
                    l52Var2.T.setVisibility(4);
                }
                l52Var2.U = null;
                return;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((f72) obj).a;
                if (animator.equals(chatAttachAlertPhotoLayout.d0)) {
                    chatAttachAlertPhotoLayout.o0 = true;
                    chatAttachAlertPhotoLayout.d0 = null;
                    return;
                }
                return;
            case 19:
                x72 x72Var = (x72) obj;
                y72 y72Var = x72Var.Q;
                y72Var.V = null;
                y72Var.W = false;
                x72Var.invalidate();
                return;
            case 20:
                v72 v72Var = (v72) obj;
                v72Var.b.R = true;
                v72Var.O.z.invalidate();
                return;
            case 21:
                s92 s92Var = (s92) obj;
                if (s92Var.c0 == animator) {
                    s92Var.c0 = null;
                    s92Var.a0 = false;
                    s92.c0(s92Var);
                    return;
                }
                return;
            case 22:
                ((qa2) obj).w.setVisibility(4);
                return;
            case 23:
                ja7 ja7Var = (ja7) obj;
                ja7Var.j = false;
                ja7Var.i = false;
                return;
            case 24:
                ze2 ze2Var = (ze2) obj;
                ze2Var.M = 0.0f;
                ze2Var.L = 1.0f;
                hs1 hs1Var = ze2Var.b0;
                if (hs1Var != null) {
                    hs1Var.invalidate();
                }
                ze2Var.U.invalidate();
                wj1 wj1Var = ze2Var.Z;
                if (wj1Var != null) {
                    wj1Var.run();
                    ze2Var.Z = null;
                    return;
                }
                return;
            case 25:
                vf2 vf2Var = (vf2) obj;
                vf2Var.setVisibility(8);
                uf2 uf2Var = vf2Var.b;
                if (uf2Var != null) {
                    vf2Var.removeView(uf2Var);
                    vf2Var.b = null;
                }
                vf2Var.e = null;
                return;
            case 26:
                ng2 ng2Var = (ng2) obj;
                hzb hzbVar = ng2Var.G1;
                if (hzbVar != null) {
                    if (hzbVar.getParent() != null) {
                        ((ViewGroup) ng2Var.G1.getParent()).removeView(ng2Var.G1);
                    }
                    ng2Var.G1 = null;
                }
                ng2Var.I1 = null;
                super.onAnimationEnd(animator);
                return;
            case 27:
                hzb hzbVar2 = (hzb) obj;
                hzbVar2.c = null;
                hzbVar2.a.setShader(null);
                hzbVar2.n = null;
                hzbVar2.r = null;
                hzbVar2.setImageDrawable(null);
                bm.E2(hzbVar2);
                return;
            case 28:
                i52 i52Var = (i52) obj;
                bo4 bo4Var = i52Var.b;
                bo4Var.setAlpha(1.0f);
                tf9.w0(bo4Var);
                ((ai2) i52Var.d).c.removeView(bo4Var);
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
                v91 v91Var = (v91) this.b;
                for (int i = 0; i < v91Var.b.getChildCount(); i++) {
                    int i2 = v91Var.Q;
                    int i3 = v91Var.R;
                    int i4 = s91.E;
                    ((s91) v91Var.b.getChildAt(i)).c(i2, i3);
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    public l91(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
